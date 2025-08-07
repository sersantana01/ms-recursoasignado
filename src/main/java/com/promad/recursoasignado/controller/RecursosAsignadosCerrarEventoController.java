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

import com.promad.recursoasignado.form.FormCerrarEvento;
import com.promad.recursoasignado.form.MapValidarFormCerrarEvento;
import com.promad.recursoasignado.service.RecursosAsignadosCerrarEventoService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

@Api(value = "RecursosAsignadosCierraEvento", description = "Permite ejecutar la operacion de CERRAR EVENTO")
@RestController(value = "recursosAsignadosCierraEvento")
@RequestMapping("api/recursosAsignadosCierraEvento")
public class RecursosAsignadosCerrarEventoController {

	@Autowired
	private RecursosAsignadosCerrarEventoService recursosAsignadosCerrarEventoService;

	@Autowired
	MapValidarFormCerrarEvento validarFormCerrarEvento;

	@ApiOperation(value = "Cierra evento")
	@PostMapping("/cerrarEvento")
	@RequestMapping(value = "/cerrarEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> cerrarEvento(
			@ApiParam(value = "Json de parametros para liberar recurso antes de llegar", required = true) @Valid @RequestBody FormCerrarEvento parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormCerrarEvento.validarCerrarEvento(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosCerrarEventoService.cerrarEvento(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

}
