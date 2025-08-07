package com.promad.recursoasignado.controller;

import java.util.concurrent.TimeUnit;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.EventoLlamadaRondaControllerDTO;
import com.promad.recursoasignado.dto.FormClaveOperativaDTO;
import com.promad.recursoasignado.dto.FormColoniasDTO;
import com.promad.recursoasignado.dto.FormInstitucionesDTO;
import com.promad.recursoasignado.dto.FormMunicipiosDTO;
import com.promad.recursoasignado.dto.FormSaveEvento;
import com.promad.recursoasignado.dto.FormUuidDTO;
import com.promad.recursoasignado.dto.MapValidarFormLlamadaRondaService;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.RespuestaLlamadaDeRondaDTO;
import com.promad.recursoasignado.form.FormUpdateLlegadaRecAsignado;
import com.promad.recursoasignado.multitasks.LlamadaDeRondaMessage;
import com.promad.recursoasignado.multitasks.LlegaRecursoEventoInterop;
import com.promad.recursoasignado.multitasks.MovimientoRecursoEventoInterop;
import com.promad.recursoasignado.multitasks.SaveEventoMessage;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.ILlamadaRondaService;
import com.promad.recursoasignado.service.LlamadaRondaServiceImpl;
import com.promad.recursoasignado.service.RecursosAsignadosAccionesServiceImpl;
import com.promad.recursoasignado.service.RecursosAsignadosServiceImpl;
import com.promad.recursoasignado.utils.CodigosRespuesta;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

@Api()
@RestController(value = "/api/llamadaronda")
@RequestMapping("/api/llamadaronda")
public class LlamadaRondaController {

	private Logger logger = LoggerFactory.getLogger(LlamadaRondaController.class);

	@Autowired
	ILlamadaRondaService llamadaRondaService;

	@Autowired
	RecursosAsignadosAccionesServiceImpl recursosAsignadosAccionesServiceImpl;
	
	@Autowired
	private RecursosAsignadosServiceImpl recursosAsignadosServiceImpl;

	@Autowired
	LlamadaRondaServiceImpl llamadaRondaServiceImpl;

	@Autowired
	MapValidarFormLlamadaRondaService validarllamadaRondaService;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;

	@Autowired
	private CodigosRespuesta cr;

	@Autowired
	ClienteWeb clienteWeb;

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.paquete.despacho}")
	private String despacho;

	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;

	@Value("${nombre.paquete.telefonista}")
	private String telefonista;

	@Value("${nombre.store.procedure.ultima_sesion}")
	private String ultima_sesion;

	@Value("${url.cad.estatusunidad}")
	private String cadEstatusUnidadUrl;

	@Value("${nombre.store.procedure.evento_zp}")
	private String evento_zp;

	
	@ApiOperation(value = "Obtener catalogo de motivos de llamada de ronda", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerCatalogoMotivosRonda")
	public Mono<ResponseEntity<String>> obtenerCatalogoMotivosRonda(
			@ApiParam(value = "Json de parametros para obtener catalogo de Tipos de movimientos", required = true) @Valid @RequestBody FormUuidDTO parametros,
			BindingResult result) {

		logger.info(
				"\" ================================== Entra a Obtener Catalogo Motivos Ronda Controller ============================== \"");
		logger.info(new Gson().toJson(parametros));
		try {
			return this.llamadaRondaService.obtenerCatalogoMotivosRonda(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtener catalogo de estados", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerCatalogoEstados")
	public Mono<ResponseEntity<String>> obtenerCatalogoEstados(
			@ApiParam(value = "Json de parametros para obtener catalogo de estados", required = true) @Valid @RequestBody FormUuidDTO parametros,
			BindingResult result) {

		logger.info(
				"\" ================================== Entra a Obtener Catalogo Estados Controller ============================== \"");
		logger.info(new Gson().toJson(parametros));

		try {
			return this.llamadaRondaService.obtenerCatalogoEstados(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtener catalogo de municipios", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerCatalogoMunicipios")
	public Mono<ResponseEntity<String>> obtenerCatalogoMunicipios(
			@ApiParam(value = "Json de parametros para obtener catalogo de municipios", required = true) @Valid @RequestBody FormMunicipiosDTO parametros,
			BindingResult result) {

		logger.info(
				"\" ================================== Entra a Obtener Catalogo Municipios Controller ============================== \"");
		logger.info(new Gson().toJson(parametros));

		try {
			return this.llamadaRondaService.obtenerCatalogoMunicipios(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtener catalogo de colonias", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerCatalogoColonias")
	public Mono<ResponseEntity<String>> obtenerCatalogoColonias(
			@ApiParam(value = "Json de parametros para obtener catalogo de colonias", required = true) @Valid @RequestBody FormColoniasDTO parametros,
			BindingResult result) {

		logger.info(
				"\" ================================== Entra a Obtener Catalogo Colonias Controller ============================== \"");
		logger.info(new Gson().toJson(parametros));

		try {
			return this.llamadaRondaService.obtenerCatalogoColonias(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtener catalogo de instituciones", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerCatalogoInstituciones")
	public Mono<ResponseEntity<String>> obtenerCatalogoInstituciones(
			@ApiParam(value = "Json de parametros para obtener catalogo de colonias", required = true) @Valid @RequestBody FormInstitucionesDTO parametros,
			BindingResult result) {

		logger.info(
				"\" ================================== Entra a Obtener Catalogo Instituciones Controller ============================== \"");
		logger.info(new Gson().toJson(parametros));

		try {
			return this.llamadaRondaService.obtenerCatalogoInstituciones(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtener clave operativa")
	@PostMapping("/obtenerClaveOperativa")
	public Mono<ResponseEntity<String>> obtenerClaveOperativa(
			@ApiParam(value = "Json de parametros para obtener clave operativa", required = true) @Valid @RequestBody FormClaveOperativaDTO parametros,
			BindingResult result) {

		logger.info(
				"\" ================================== Entra a Obtener Clave Operativa Controller ============================== \"");
		logger.info(new Gson().toJson(parametros));

		try {
			return this.llamadaRondaService.obtenerClaveOperativa(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Registrar llamada de ronda", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/saveLlamadaRonda")
	public Mono<ResponseEntity<String>> saveLlamadaRonda(
			@ApiParam(value = "Json de parametros para guardar llamada de ronda", required = true) @Valid @RequestBody FormSaveEvento parametros,
			BindingResult result) {

		logger.info(
				"\" ================================== Entra a Guarda LLamada de Ronda Controller ============================== \"");
		logger.info(new Gson().toJson(parametros));

		try {
			return this.llamadaRondaService.saveLlamadaRonda(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Metodo para Insertar una llamada de Ronda", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/llamadaDeRonda-insertar")
	public Mono<ResponseEntity<String>> insertarLlamadaRonda(@RequestBody EventoLlamadaRondaControllerDTO dto) throws InterruptedException {

		logger.info(
				"\" ================================== Entra a LLamada de Ronda Insertar Controller ============================== \"");
		logger.info(new Gson().toJson(dto));
		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		Mono<String> resultado = null;
		RespuestaLlamadaDeRondaDTO resp = null;

		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {

			resultado = this.llamadaRondaService.insertarLlamadaRonda(dto);
			resp = new Gson().fromJson(resultado.block(), RespuestaLlamadaDeRondaDTO.class);

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
		
		if (resp.getV_folio() != null && resp.getV_id_evento() != null) {
			logger.info("**** SE CREA EL EVENTO CORRECTAMENTE EN LLAMADA REAL *****");
			
			if (resp.getMensaje().equals("OK") && resp.getMensaje() != null) {
				
				logger.info("**** MESSAGE OK LLAMADA REAL *****");

//				SaveEventoMessage saveEventoMessage = new SaveEventoMessage(logger, resp, dto, clienteWeb, telefonista,
//						nombreMS, ultima_sesion, evento_zp, llamadaRondaService);
//				saveEventoMessage.start();
//				
				if(dto.getIdRecurso()!= null) {
					
					logger.info("**** SE ASOCIA LA LLAMADA REAL DESDE UN RECURSO ****");
					
					dto = this.llamadaRondaService.createMovRecursoEvento(dto, resp.getV_id_evento(), resp.getV_folio(), resp.getV_institucion_asignada());
					logger.info("=== > Request to /movAtendidoEvento-insertar < === "+new Gson().toJson(dto));
				    this.insertarMovAtendidoEvento(dto);
					
				}
			}
		}

		return resultado.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
				.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
	}

	@ApiOperation(value = "Metodo para Insertar MovAtendido Evento", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/movAtendidoEvento-insertar")
	public Mono<ResponseEntity<String>> insertarMovAtendidoEvento(@RequestBody EventoLlamadaRondaControllerDTO dto) throws InterruptedException {

		logger.info(
				"\" ================================== Entra a Movimiento Atendido Evento Controller ============================== \"");
		logger.info(new Gson().toJson(dto));

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		ResponseMovimientosRecursoDto res = null;
		ResponseEntity<String> response = null;
		try {

			response = this.llamadaRondaService.insertarMovAtendidoEvento(dto);
			
			String responseStr = response.getBody();
			int begin = responseStr.indexOf("{");
			int end = responseStr.lastIndexOf("}") + 1;

			responseStr = responseStr.substring(begin, end);
			
			
			res = new Gson().fromJson(responseStr, ResponseMovimientosRecursoDto.class);

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
		
		 
		 Boolean banderaResp=  Boolean.parseBoolean(res.getINTEROPERA_RECURSO());
		
		////////// SI EL ESTATUS DIO OK SE PROCEDE A LOS MENSAJES DE WS E ITOP
		if(response.getStatusCodeValue()==200) {  
		
			 	//res.setINSERTADO("1");  //////////////TEST
				if(banderaResp) {

					logger.info("NECESITA ESPERAR CONFIRMACION MOV");					
					
					LlamadaDeRondaMessage llegaRecursoEventMessage = new LlamadaDeRondaMessage(logger, clienteWeb, nombreMS,
							despacho, res, dto, recursosAsignadosAccionesServiceImpl, llamadaRondaServiceImpl,
							detalle_recurso_evento, telefonista, ultima_sesion, cadEstatusUnidadUrl );
//				llegaRecursoEventMessage.start();
//					llegaRecursoEventMessage.join();

					/* itop del recurso */
					FormUpdateLlegadaRecAsignado parametros = new FormUpdateLlegadaRecAsignado();
					parametros.setIdRecurso(dto.getIdRecurso());
					parametros.setIdEvento(dto.getIdEvento());
					parametros.setIdInstAsignada(dto.getIdInstitucionAsignada());
					parametros.setUuid(dto.getUuid());
					parametros.setUuidOrigen(null);
					parametros.setDeleteIncidente(Boolean.parseBoolean(dto.getDeleteIncidente()));
					
					logger.info("ITOP movAtendidoEvento FormUpdateLlegadaRecAsignado " + new Gson().toJson(parametros));

					LlegaRecursoEventoInterop llegaRecursoEventInterop = new LlegaRecursoEventoInterop(res, 
							iInterOperabilidadService, parametros
							,   llegaRecursoEventMessage.getMensajeWs1(),    llegaRecursoEventMessage.getMensajeWs2(),   clienteWeb,  banderaResp,  recursosAsignadosAccionesServiceImpl, true,recursosAsignadosServiceImpl);
							
					llegaRecursoEventInterop.start();
		
				}else {					

					logger.info("NO NECESITA ESPERAR CONFIRMACION MOV");
					FormUpdateLlegadaRecAsignado parametros = new FormUpdateLlegadaRecAsignado();
					parametros.setIdRecurso(dto.getIdRecurso());
					parametros.setIdEvento(dto.getIdEvento());
					parametros.setIdInstAsignada(dto.getIdInstitucionAsignada());
					parametros.setUuid(dto.getUuid());
					parametros.setUuidOrigen(null);
					parametros.setDeleteIncidente(Boolean.parseBoolean(dto.getDeleteIncidente()));
					
					LlamadaDeRondaMessage llegaRecursoEventMessage = new LlamadaDeRondaMessage(logger, clienteWeb, nombreMS,
							despacho, res, dto, recursosAsignadosAccionesServiceImpl, llamadaRondaServiceImpl,
							detalle_recurso_evento, telefonista, ultima_sesion, cadEstatusUnidadUrl);
			//		llegaRecursoEventMessage.start();

					logger.info("ITOP movAtendidoEvento FormUpdateLlegadaRecAsignado " + new Gson().toJson(parametros));

					LlegaRecursoEventoInterop llegaRecursoEventInterop = new LlegaRecursoEventoInterop(res, 
							iInterOperabilidadService, parametros
							,   llegaRecursoEventMessage.getMensajeWs1(),    llegaRecursoEventMessage.getMensajeWs2(),   clienteWeb,  banderaResp,  recursosAsignadosAccionesServiceImpl, true,recursosAsignadosServiceImpl);
							
					llegaRecursoEventInterop.start();
					
				}
		}
		
		
		return  Mono.just(response);
 
	}

	@ApiOperation(value = "Metodo para obtener Recursos por id de usuario y id Institucion", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerRecursos")
	public Mono<ResponseEntity<String>> obtenerRecursos(@RequestBody EventoLlamadaRondaControllerDTO dto) {

		logger.info(
				"\" ================================== Entra a Obtener Recursos Controller ============================== \"");
		logger.info(new Gson().toJson(dto));

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.llamadaRondaService.obtenerRecurso(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo para obtener Recursos por id de usuario y id Institucion", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerRecursosDisponiblesInstitucion")
	public Mono<ResponseEntity<String>> obtenerRecursosDisponiblesInstitucion(
			@RequestBody EventoLlamadaRondaControllerDTO dto) {

		logger.info(
				"\" ================================== Entra a Obtener Recursos Disponibles Institucion Controller ============================== \"");
		logger.info(new Gson().toJson(dto));

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.llamadaRondaService.obtenerRecursosDisponibles(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

}
