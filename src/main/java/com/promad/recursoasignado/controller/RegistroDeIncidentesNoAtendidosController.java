package com.promad.recursoasignado.controller;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.JsonResponseIncidenteNoAtendidoDTO;
import com.promad.recursoasignado.dto.RecursoIncidenteNoAtendidoDTO;
import com.promad.recursoasignado.dto.ResponseErroresControladosBDDTO;
import com.promad.recursoasignado.dto.RespuestaSaveEventoZpsDTO;
import com.promad.recursoasignado.multitasks.CancelaEventoInterop;
import com.promad.recursoasignado.multitasks.CancelarEventoMessage;
import com.promad.recursoasignado.service.IRegistroDeIncidenteNoAtendidosService;
import com.promad.recursoasignado.service.InterOperabilidadService;
import com.promad.recursoasignado.service.impl.RecursoIncidenteNoAsigandoServiceImpl;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import reactor.core.publisher.Mono;

@Api()
@RestController(value = "registroDeIncidenteNoAtendido")
@RequestMapping("api/incidenteNoAtendidos")

public class RegistroDeIncidentesNoAtendidosController {

	private Logger logger = LoggerFactory.getLogger(RegistroDeIncidentesNoAtendidosController.class);

	@Value("${url.micro.mensajeria}")
	private String mensajeriaUrl;

	@Value("${url.micro.mensajeria.cancelasiga}")
	private String cancelaSiga;

	@Autowired
	private IRegistroDeIncidenteNoAtendidosService iAtendidosService;

	@Autowired
	private InterOperabilidadService interOperabilidadService;

	@Autowired
	private RecursoIncidenteNoAsigandoServiceImpl recursoIncidenteNoAsigandoServiceImpl;

	@Autowired
	ClienteWeb clienteWeb;

	@ApiOperation(value = "Metodo que Obtiene todos los boletines mediante filtros", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/incidenteNoAtendido-actualizar")
	public Mono<ResponseEntity<String>> actualizarRecursoIncidenteNoAtendido(
			@RequestBody RecursoIncidenteNoAtendidoDTO dto) {

		Gson gs = new Gson();
		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		JsonResponseIncidenteNoAtendidoDTO responseBD = null;
		Mono<String> response = null;
		Mono<String> zpsInstlist = null;
		try {
			
			zpsInstlist = this.iAtendidosService.obtenerZpsInst(dto.getUuid(), dto.getIdEvento());

			response = this.iAtendidosService.actualizarRecursoIncidenteNoAtendido(dto);

			responseBD = gs.fromJson(response.block(), JsonResponseIncidenteNoAtendidoDTO.class);

			ResponseErroresControladosBDDTO respErrores = gs.fromJson(response.block(),
					ResponseErroresControladosBDDTO.class);

			if (respErrores.getCodigoORDS() != null) {
				HttpStatus estatus = HttpStatus.valueOf(Integer.parseInt(respErrores.getCodigoORDS()));
				return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, estatus))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
			}
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

		if (responseBD.getCANCELADO() != null && responseBD.getCANCELADO().equals("1")) {
			
			
			logger.info("ZPS::"+ zpsInstlist);
			
			RespuestaSaveEventoZpsDTO respuestaSaveEventoZpsDTO = new Gson().fromJson(zpsInstlist.block(),
					RespuestaSaveEventoZpsDTO.class);
			
			logger.info("ZPS RESPUESTA::"+ new Gson().toJson(respuestaSaveEventoZpsDTO));
			
			List<Integer> listaInstitucion = new ArrayList<Integer>();
			List<Integer> listaZp = new ArrayList<Integer>();

			// obtenemos las instituciones y Zps
			for (int i = 0; i < respuestaSaveEventoZpsDTO.getItems().size(); i++) {
				listaInstitucion.add(respuestaSaveEventoZpsDTO.getItems().get(i).getId_institucion());
				listaZp.add(respuestaSaveEventoZpsDTO.getItems().get(i).getId_zona_patrullaje());
			}

			CancelarEventoMessage cancelarEventoMessage = new CancelarEventoMessage(logger, dto, responseBD,
					recursoIncidenteNoAsigandoServiceImpl,listaInstitucion,listaZp);
			cancelarEventoMessage.start();
			
			CancelaEventoInterop cancelaEventoInterop = new CancelaEventoInterop(logger, dto, interOperabilidadService,
					clienteWeb, mensajeriaUrl, cancelaSiga);
			cancelaEventoInterop.start();

		}
		return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
				.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
	}

	@ApiOperation(value = "Metodo que Obtiene todos los boletines mediante filtros", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/incidenteNoAtendido-obtener")
	public Mono<ResponseEntity<String>> obtenerIncidente(@RequestBody RecursoIncidenteNoAtendidoDTO dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iAtendidosService.obtenerIncidente(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo que Obtiene todos motivos cancelacion", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/motivoCancelacion-obtener")
	public Mono<ResponseEntity<String>> obtenerMotivoCancelacion(@RequestBody RecursoIncidenteNoAtendidoDTO dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iAtendidosService.obtenerMotivoCancelacion(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo que Obtiene todos los boletines mediante filtros", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/contadorEventoActivos-obtener")
	public Mono<ResponseEntity<String>> obtenerContadoresActivos(@RequestBody RecursoIncidenteNoAtendidoDTO dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iAtendidosService.obtenerContadoresActivos(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo que Obtiene todos los boletines mediante filtros", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/contadorEventoEstatus-obtener")
	public Mono<ResponseEntity<String>> obtenerContadoresEstatus(@RequestBody RecursoIncidenteNoAtendidoDTO dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iAtendidosService.obtenerContadoresEstatus(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo que Obtiene todos los contadores de eventos para despacho", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/getContadoresEventos")
	public Mono<ResponseEntity<String>> obtenerContadores(@RequestBody RecursoIncidenteNoAtendidoDTO dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iAtendidosService.obtenerContadores(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

}