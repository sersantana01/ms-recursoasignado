package com.promad.recursoasignado.controller;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.SalidaRecursoPuntoFijoDTO;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.multitasks.MovimientoEnInstitucionInterop;
import com.promad.recursoasignado.multitasks.MovimientoEnInstitucionMessage;
import com.promad.recursoasignado.multitasks.liberarRecursoAntesMessage;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.ISalidaRecursoPuntoFijoService;
import com.promad.recursoasignado.service.impl.SalidaRecursoPuntoFijoServiceImpl;
import com.promad.recursoasignado.utils.CodigosRespuesta;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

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
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Api()
@RestController(value = "/api/liberarRecursoPF")
@RequestMapping("/api/liberarRecursoPF")
public class SalidaRecursoPuntoFijoController {

	private Logger logger = LoggerFactory.getLogger(SalidaRecursoPuntoFijoController.class);

	@Autowired
	ISalidaRecursoPuntoFijoService recurso;

	@Autowired
	private CodigosRespuesta cr;

	@Autowired
	IInterOperabilidadService iInterOperabilidadService;

	@Autowired
	private SalidaRecursoPuntoFijoServiceImpl salidaRecursoPuntoFijoServiceImpl;

	@Autowired
	ClienteWeb clienteWeb;

	@Value("${nombre.paquete.despacho}")
	private String despacho;

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;

	protected static final String FAILED = "FAILED";
	protected static final String UUID = "El atributo uuid es invalido";

	@ApiOperation(value = "Metodo para Liberar Recurso en Punto Fijo", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/liberarRecursoPuntoFijo")
	public Mono<ResponseEntity<String>> insertarPersonaInvolucrada(@RequestBody SalidaRecursoPuntoFijoDTO dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			if(dto.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+dto.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			Mono<String> response = this.recurso.liberarRecursoPuntoFijo(dto);
			ResponseMovimientosRecursoDto res = new Gson().fromJson(response.block(),
					ResponseMovimientosRecursoDto.class);
			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {
				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(null, null, null, dto.getUuid(),
						dto.getUuidOrigen(), null, null, res.getID_RECURSO_ASG());
				json.setObservacion(dto.getObservaciones());
				
				this.iInterOperabilidadService.notificarSigaEstusUnidad(dto.getUuid(), dto.getIdRecurso()+"" , dto.getIdEvento()+""  );
				
				this.iInterOperabilidadService.notificarInteroperavilidadSalidaPuntoFijo(json);
				return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
			} else {
				final HttpStatus estatus;
				estatus = cr.obtenerCodigoRespuesta(res.getERROR());
				res.setERROR_FRONT(cr.obtenerMsgRespuesta(res.getERROR()));
				Mono<String> toFront = Mono.just(new Gson().toJson(res));
				return toFront.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, estatus))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
			}
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Movimiento de recurso en institucion", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/movimientoEnInstitucion")
	public Mono<ResponseEntity<String>> movimientoEnInstitucion(@RequestBody SalidaRecursoPuntoFijoDTO dto) {

		Mono<String> response = null;
		ResponseMovimientosRecursoDto res = null;
		try {
			if(dto.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+dto.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			response = this.recurso.movimientoEnInstitucion(dto);
			res = new Gson().fromJson(response.block(), ResponseMovimientosRecursoDto.class);

		} catch (Exception e) {
			System.out.println("!!!ENTRANDO A CATH CONTROLLER  ");
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

		MovimientoEnInstitucionMessage movEnInstMessage = new MovimientoEnInstitucionMessage(logger, res, dto,
				clienteWeb, despacho, nombreMS, detalle_recurso_evento, salidaRecursoPuntoFijoServiceImpl);
		movEnInstMessage.start();

		MovimientoEnInstitucionInterop movEnInstIterop = new MovimientoEnInstitucionInterop(dto,
				iInterOperabilidadService, res);
		movEnInstIterop.start();

		return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
				.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
	}
}
