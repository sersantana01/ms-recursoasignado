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

import com.promad.recursoasignado.dto.CompartirIncidenteDTO;
import com.promad.recursoasignado.service.ICompartirIncidenteService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

@Api(value = "CompartirIncidente", description = "Permite compartir un Incidente")
@RestController(value = "compartirIncidente")
@RequestMapping("api/compartirIncidente")
public class CompartirIncidenteController {

	@Autowired
	private ICompartirIncidenteService iCompartirIncidenteService;

	@ApiOperation(value = "Obtiene todos los usuarios conectados por zp")
	@PostMapping("/compartirIncidente-obtener")
	@RequestMapping(value = "/compartirIncidente-obtener", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> obtenerUsuariosConectadosZp(
			@ApiParam(value = "Json de parametros para obtener los usuarios conectados por zp", required = true) @Valid @RequestBody CompartirIncidenteDTO parametros,
			BindingResult result) {

		try {
			return this.iCompartirIncidenteService.obtenerUsuariosConectadosZp(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Comparte un recurso a una un recurso")
	@PostMapping("/compartirIncidente-insertar")
	@RequestMapping(value = "/compartirIncidente-insertar", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> compartirIncidente(
			@ApiParam(value = "Json de parametros para compartir un recurso a una institucion", required = true) @Valid @RequestBody CompartirIncidenteDTO parametros,
			BindingResult result) {

//		Mono<String> errorMap = validarFormRevisionService.validarRevisionRecurso(parametros);
//		if (errorMap != null) {
//			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
//		} 		 
		try {
			return this.iCompartirIncidenteService.compartirIncidente(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

}
