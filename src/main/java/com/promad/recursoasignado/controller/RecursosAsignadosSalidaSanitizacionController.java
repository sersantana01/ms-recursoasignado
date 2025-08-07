package com.promad.recursoasignado.controller;

import com.google.gson.Gson;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.form.FormInsertRazonamientoInstitucion;
import com.promad.recursoasignado.form.FormSalidaSanitizacion;
import com.promad.recursoasignado.form.MapValidarFormRazonamientoInstitucion;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.RecursosAsignadosRetiroInstitucionService;
import com.promad.recursoasignado.service.RecursosAsignadosSalidaSanitizacionService;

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


@Api(value = "RecursosAsignadosSalidaSanitizacion", description = "Permite operaciones con Recursos Asignados")
@RestController(value = "salidaSanitizacion")
@RequestMapping("api/salidaSanitizacion")
public class RecursosAsignadosSalidaSanitizacionController {

	@Autowired
	private RecursosAsignadosSalidaSanitizacionService recursosAsignadosSalidaSanitizacionService;

	@Autowired
	MapValidarFormRazonamientoInstitucion validarFormRazonamientoInstitucion;


	@ApiOperation(value = "Libera recurso en sanitizacion ")
	@PostMapping("/recursoSalidaSanitizacion")
	@RequestMapping(value = "/recursoSalidaSanitizacion", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> insertRazonamientoInstitucion(
			@ApiParam(value = "Json de parametros para liberar una unidad en sanitizacion", required = true) @Valid
			@RequestBody FormSalidaSanitizacion parametros,
			BindingResult result) {

		/*Mono<String> errorMap = validarFormRazonamientoInstitucion.validarRazonamientoInstitucion(parametros);
		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}*/
		try {
 
			Mono<String> response = this.recursosAsignadosSalidaSanitizacionService
					.salidaSanitizacion (parametros);

			return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}
 

}
