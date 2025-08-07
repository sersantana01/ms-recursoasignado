package com.promad.recursoasignado.controller;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.google.gson.Gson;
import com.promad.recursoasignado.form.FormInsertReporteRecurso;
import com.promad.recursoasignado.form.MapValidarFormReporteRecurso;
import com.promad.recursoasignado.service.RecursosAsignadosReporteService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

@Api(value = "RecursosAsignadosReporte", description = "Permite operaciones de Reportes con Recursos Asignados")
@RestController(value = "recursosAsignadosReporte")
@RequestMapping("api/recursosAsignadosReporte")
public class RecursosAsignadosRegistroReporteController {
	
	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosRegistroReporteController.class);

	@Autowired
	private RecursosAsignadosReporteService recursosAsignadosReporteService;

	@Autowired
	MapValidarFormReporteRecurso validarFormReporteService;

	@ApiOperation(value = "Registra un nuevo reporte para un recurso")
	@PostMapping("/saveReporteRecurso")
	@RequestMapping(value = "/saveReporteRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> saveReporteRecursos(
			@ApiParam(value = "Json de parametros para registrar un reporte de un recurso", required = true) @Valid @RequestBody FormInsertReporteRecurso parametros,
			BindingResult result) {
		
		logger.info("Lo que ingresa a save reporte recurso::"+ new Gson().toJson(parametros));

		Mono<String> errorMap = validarFormReporteService.validarInsertReporte(parametros);
		if (errorMap != null) {
			return errorMap
					.map(errorInformacion -> new ResponseEntity<String>(errorInformacion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosReporteService.insertReporteRecurso(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

}
