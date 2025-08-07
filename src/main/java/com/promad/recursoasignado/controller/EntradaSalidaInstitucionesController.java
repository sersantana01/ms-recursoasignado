package com.promad.recursoasignado.controller;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.EntradaSalidaInstitucionesDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.recurso.RespuestaSalidaInst;
import com.promad.recursoasignado.multitasks.EntradaSalidaInstInterop;
import com.promad.recursoasignado.multitasks.RecursoEstatusTrasladosItop;
import com.promad.recursoasignado.multitasks.RecursoEstatusTrasladosMessage;
import com.promad.recursoasignado.service.IEntradaSalidaInstitucionesService;
import com.promad.recursoasignado.service.IInterOperabilidadService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Api(value = "EntradaSalidaInstituciones", description = "Permite operaciones con Recursos Asignados")
@RestController(value = "entradaSalidaInstituciones")
@RequestMapping("api/entradaSalidaInstituciones")
public class EntradaSalidaInstitucionesController {

	private Logger logger = LoggerFactory.getLogger(EntradaSalidaInstitucionesController.class);

	@Value("${spring.application.name}")
	private String nombreMS;

	@Autowired
	private IEntradaSalidaInstitucionesService iEntradaSalidaInstitucionesService;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;
	
	@Autowired
	ClienteWeb clienteWeb;

	@ApiOperation(value = "Obtiene las entradas y salida de instituciones de personas asociadas a un evento ")
	@PostMapping("/entradaSalidaInstituciones-obtener")
	@RequestMapping(value = "/entradaSalidaInstituciones-obtener", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> obtenerEntradaSalidaInstituciones(
			@ApiParam(value = "Json de parametros para obtener las entradas y salidas de instituciones", required = true) @Valid @RequestBody EntradaSalidaInstitucionesDTO parametros,
			BindingResult result) {

		try {
			if (parametros.getUuidOrigen() != null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : " + parametros.getIdRecurso() + "::"
						+ LocalDateTime.now().toString());

			return this.iEntradaSalidaInstitucionesService.obtenerEntradaSalidaInstituciones(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "actualizar un registro de entrada o salida de una institucion")
	@PostMapping("/entradaSalidaInstituciones-actualizar")
	@RequestMapping(value = "/entradaSalidaInstituciones-actualizar", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> actualizarEntradaSalidaInstituciones(
			@ApiParam(value = "Json de parametros para actualizar un registro de entrada o salida de una institucion", required = true) @Valid @RequestBody EntradaSalidaInstitucionesDTO parametros,
			BindingResult result) {

		logger.info("... ### REQ /entradaSalidaInstituciones-actualizar ..### ...");
		logger.info(new Gson().toJson(parametros));

		RespuestaSalidaInst respBD = null;
		Mono<String> resp = null;
		try {
			if (parametros.getUuidOrigen() != null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : " + parametros.getIdRecurso() + "::"
						+ LocalDateTime.now().toString());
			resp = iEntradaSalidaInstitucionesService.actualizarEntradaSalidaInstituciones(parametros);

		} catch (Exception e) {
			e.printStackTrace();
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

		respBD = new Gson().fromJson(resp.block(), RespuestaSalidaInst.class);

		if (respBD.getACTUALIZADO() != null && respBD.getACTUALIZADO().equals("1")) {

			EntradaSalidaInstInterop entradaSalidaInstInterop = new EntradaSalidaInstInterop(logger, parametros,
					iInterOperabilidadService);
			entradaSalidaInstInterop.start();

			return resp.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));

		} else {

			return resp
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));

		}

	}

	@ApiOperation(value = "actualizar un registro de entrada o salida de una institucion")
	@PostMapping("/actualizarRecursoEstatusTraslado")
	@RequestMapping(value = "/actualizarRecursoEstatusTraslados", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> actualizarRecursoEstatusTraslado(
			@ApiParam(value = "Json de parametros para actualizar un registro de entrada o salida de una institucion", required = true) @Valid @RequestBody EntradaSalidaInstitucionesDTO parametros,
			BindingResult result) {

		logger.info("... ### REQ /actualizarRecursoEstatusTraslados ..### ...");
		logger.info(new Gson().toJson(parametros));

		Gson gs = new Gson();
		Mono<String> json = null;
		try {

			logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : " + parametros.getIdRecurso() + "::"
					+ LocalDateTime.now().toString());

			json = iEntradaSalidaInstitucionesService.actualizarRecursoEstatusTraslados(parametros);

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

		ResponseMovimientosRecursoDto respBD = gs.fromJson(json.block(), ResponseMovimientosRecursoDto.class);

		if (respBD.getINSERTADO() != null && respBD.getINSERTADO().equals("1")) {
			
			if (parametros.getUuidOrigen() == null
					|| parametros.getUuid().equals(parametros.getUuidOrigen().toString())) {

			RecursoEstatusTrasladosItop recursoEstatusTrasladosItop = new RecursoEstatusTrasladosItop(parametros,
					iInterOperabilidadService, respBD);
			recursoEstatusTrasladosItop.start();
			}

			RecursoEstatusTrasladosMessage recursoEstatusTrasladosMessage = new RecursoEstatusTrasladosMessage(logger,
					parametros, respBD, clienteWeb, nombreMS, iEntradaSalidaInstitucionesService);
			recursoEstatusTrasladosMessage.start();

			return json.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));

		} else {

			return json
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));

		}

	}


}
