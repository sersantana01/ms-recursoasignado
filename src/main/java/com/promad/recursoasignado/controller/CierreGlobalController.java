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

import com.promad.recursoasignado.dto.ActualizaCierreGlobalDTO;
import com.promad.recursoasignado.dto.ObtenerCierreGlobalDTO;
import com.promad.recursoasignado.service.CierreGlobalService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

@Api(value = "RecursosAsignados", description = "Permite operaciones con Recursos Asignados")
@RestController(value = "cierreGlobal")
@RequestMapping("api/cierreGlobal")
public class CierreGlobalController {

	@Autowired
	private CierreGlobalService cierreGlobalService;

	@ApiOperation(value = "Obtiene Informacion de cierre global")
	@PostMapping("/getCierreGlobal")
	@RequestMapping(value = "/getCierreGlobal", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getInfoCierreGlobal(
			@ApiParam(value = "Json de parametros para obtener Informacion de Cierre Global", required = true) @Valid @RequestBody ObtenerCierreGlobalDTO parametros,
			BindingResult result) {

		try {
			return this.cierreGlobalService.getInfoCierreGlobal(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Actualiza la informacion de cierre global")
	@PostMapping("/updateCierreGlobal")
	@RequestMapping(value = "/updateCierreGlobal", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> updateInfoCierreGlobal(
			@ApiParam(value = "Json de parametros para actualizar Informaci�n de Cierre Global", required = true) @Valid @RequestBody ActualizaCierreGlobalDTO parametros,
			BindingResult result) {

		try {
			return this.cierreGlobalService.updateInfoCierreGlobal(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

}
