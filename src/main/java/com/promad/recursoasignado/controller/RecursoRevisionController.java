package com.promad.recursoasignado.controller;

import com.google.gson.Gson;
import com.promad.recursoasignado.dto.RecursoRevisionDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.form.FormGetRecursoInfo;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.IRecursoRevisionService;
import com.promad.recursoasignado.utils.CodigosRespuesta;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import javax.validation.Valid;

@Api()
@RestController(value = "recursoRevision")
@RequestMapping("api/recursoRevision")
public class RecursoRevisionController {

	@Autowired
	private IRecursoRevisionService iRecursoRevisionService;

	@Autowired
	private CodigosRespuesta cr;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;

	@ApiOperation(value = "Guarda un registro de Revision asociado a un recurso", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/revisionRecurso-insertar")
	@RequestMapping(value = "/revisionRecurso-insertar", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> insertarRevisionRecurso(
			@ApiParam(value = "Json de parametros para guardar una revision para un recurso", required = true) @Valid @RequestBody RecursoRevisionDTO parametros,
			BindingResult result) {
		try {
			Mono<String> response = this.iRecursoRevisionService.insertarRecursoRevision(parametros);
			ResponseMovimientosRecursoDto res = new Gson().fromJson(response.block(),
					ResponseMovimientosRecursoDto.class);
			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {
				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(
						parametros.getIdRecurso().toString(), null, null, parametros.getUuid().toString(),
						parametros.getUuidOrigen(), null, null, res.getID_RECURSO_ASG());
				this.iInterOperabilidadService.notificarInteroperavilidadRevisionRecurso(json);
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

	@ApiOperation(value = "Guarda un registro de Revision asociado a un recurso", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/asociarRevisionRecurso-insertar")
	@RequestMapping(value = "/asociarRevisionRecurso-insertar", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> asociarRevisionRecurso(
			@ApiParam(value = "Json de parametros para guardar una revision para un recurso", required = true) @Valid @RequestBody RecursoRevisionDTO parametros,
			BindingResult result) {

		try {
			return this.iRecursoRevisionService.asociarRecursoRevision(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "obtiene info de un recurso por su clave recurso", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/getInfoRecurso")
	@RequestMapping(value = "/getInfoRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getInfoRecurso(
			@ApiParam(value = "Json de parametros para obtener la info de un recurso", required = true) @Valid @RequestBody FormGetRecursoInfo parametros,
			BindingResult result) {

		try {
			return this.iRecursoRevisionService.getInfoRecurso(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

}
