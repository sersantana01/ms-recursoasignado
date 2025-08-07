package com.promad.recursoasignado.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.promad.recursoasignado.form.FormResumenRecurso;
import com.promad.recursoasignado.form.MapValidarFormResumenRecurso;
import com.promad.recursoasignado.service.RecursosAsignadosResumenRecursoService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

@Api()
@RestController(value = "recursosAsignadosResumen")
@RequestMapping("api/recursosAsignadosResumen")
public class RecursosAsignadosResumenRecursoController {

	@Autowired
	private RecursosAsignadosResumenRecursoService recursosAsignadosResumenRecursoService;
	@Autowired
	MapValidarFormResumenRecurso validarFormResumenService;

	@ApiOperation(value = "Obtiene lista Estatus de un Recurso", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerBitacoraRecurso")
	@RequestMapping(value = "/obtenerBitacoraRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getAllEstatus(
			@ApiParam(value = "Json de parametros para obtener una lista de estatus de un recurso", required = true) @Valid @RequestBody FormResumenRecurso parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormResumenService.validarGetResumen(parametros);
		if (errorMap != null) {
			return errorMap
					.map(errorInformacion -> new ResponseEntity<String>(errorInformacion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.recursosAsignadosResumenRecursoService.getBitacoraRecurso(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtiene lista de movimientos del evento dentro de la bitacora de recurso", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerDetalleMovimiento")
	@RequestMapping(value = "/obtenerDetalleMovimiento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> obtenerDetalleMovimiento(
			@ApiParam(value = "Json de parametros para obtener una lista de movimientos del evento dentro de la bitacora de recurso", required = true) @Valid @RequestBody FormResumenRecurso parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormResumenService.validarGetDetalleMovimiento(parametros);
		if (errorMap != null) {
			return errorMap
					.map(errorInformacion -> new ResponseEntity<String>(errorInformacion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosResumenRecursoService.getDetalleMovimiento(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

}
