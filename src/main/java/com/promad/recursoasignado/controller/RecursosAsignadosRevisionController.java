package com.promad.recursoasignado.controller;

import com.google.gson.Gson;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.form.*;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.RecursosAsignadosRevisionService;
import com.promad.recursoasignado.utils.CodigosRespuesta;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.slf4j.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import javax.validation.Valid;
import java.time.LocalDateTime;

@Api(value = "RecursosAsignadosRevision", description = "Permite ejecutar la operacion de EN REVISION de un recurso")
@RestController(value = "recursosAsignadosRevision")
@RequestMapping("api/recursosAsignadosRevision")
public class RecursosAsignadosRevisionController {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosRevisionController.class);

	@Autowired
	private RecursosAsignadosRevisionService recursosAsignadosRevisionService;

	@Autowired
	MapValidarFormEnRevisionRecurso validarFormRevisionService;

	@Autowired
	private CodigosRespuesta cr;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;

	@ApiOperation(value = "Obtiene catalogo motivo revisiones")
	@PostMapping("/getMotivosRevision")
	@RequestMapping(value = "/getMotivosRevision", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getMotivosRevision(
			@ApiParam(value = "Json de parametros para obtener catalogo de Motivos de revision", required = true) @Valid @RequestBody FormGetCatMotivosRevision parametros,
			BindingResult result) {

		try {
			return this.recursosAsignadosRevisionService.getMotivosRevision(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Guarda un registro de Revision asociado a un recurso")
	@PostMapping("/saveRevisionRecurso")
	@RequestMapping(value = "/saveRevisionRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> saveRevisionRecurso(
			@ApiParam(value = "Json de parametros para guardar una revision para un recurso", required = true) @Valid @RequestBody FormInsertRevisionRecurso parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRevisionService.validarRevisionRecurso(parametros);
		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			if(parametros.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+parametros.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			Mono<String> response = this.recursosAsignadosRevisionService.insertRevisionRecurso(parametros);

			ResponseMovimientosRecursoDto res = new Gson().fromJson(response.block(),
					ResponseMovimientosRecursoDto.class);

			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {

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

	@ApiOperation(value = "Obtiene un registro de Revision asociado a un recurso")
	@PostMapping("/getRevisionRecurso")
	@RequestMapping(value = "/getRevisionRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getRevisionRecurso(
			@ApiParam(value = "Json de parametros para obtener una revision de un recurso", required = true) @Valid @RequestBody FormGetRevisionRecurso parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRevisionService.validarGetRevisionRecurso(parametros);
		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.recursosAsignadosRevisionService.getRevisionRecurso(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtiene un registro de Revision asociado a un recurso")
	@PostMapping("/cerrarRevisionRecurso")
	@RequestMapping(value = "/cerrarRevisionRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> cerrarRevisionRecurso(
			@ApiParam(value = "Json de parametros para cerrar una revision para un recurso", required = true) @Valid @RequestBody FormUpdateRevisionRecurso parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRevisionService.validarUpdateRevisionRecurso(parametros);
		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			if(parametros.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+parametros.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			Mono<String> response = this.recursosAsignadosRevisionService.updateRevisionRecurso(parametros);
			ResponseMovimientosRecursoDto res = new Gson().fromJson(response.block(),
					ResponseMovimientosRecursoDto.class);
			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {
				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(parametros.getIdRecurso(), null,
						null, parametros.getUuid(), parametros.getUuidOrigen(), null, null, res.getID_RECURSO_ASG());
				json.setObservacion(parametros.getObservaciones());
				this.iInterOperabilidadService.notificarInteroperavilidadCerrarRevisionRecurso(json);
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
}
