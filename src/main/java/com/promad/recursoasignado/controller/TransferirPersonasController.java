package com.promad.recursoasignado.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.promad.recursoasignado.form.FormInsertPersonToRecursoAsignadoDTO;
import com.promad.recursoasignado.form.FormRecursoTransferirDTO;
import com.promad.recursoasignado.form.MapValidarFormTransferirRecursoPersonas;
import com.promad.recursoasignado.form.RecursosDisponiblesDTO;
import com.promad.recursoasignado.service.TransferirPersonasService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import reactor.core.publisher.Mono;

@Api(value = "TransferirPersonas", description = "Controller que contiene los métodos para la transferencia de personas.")
@RestController(value = "transferirPersonas")
@RequestMapping("api/transferirPersonas")
public class TransferirPersonasController {

	@Autowired
	private TransferirPersonasService transferirPersonasService;

	@Autowired
	MapValidarFormTransferirRecursoPersonas validarRecursoTransferir;

	@ApiOperation(value = "Obtiene los datos del recurso origen")
	@PostMapping("/getInfoRecurso")
	@RequestMapping(value = "/getInfoRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getInfoRecurso(@RequestBody FormRecursoTransferirDTO datosRecurso) {

		Mono<String> errorMap = validarRecursoTransferir.validarObtenerDatosDelRecursoPorTransferir(datosRecurso);
		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.transferirPersonasService.obtenerDatosDelRecursoPorTransferir(datosRecurso)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtiene los recursos disponibles para transferir a las personas.")
	@PostMapping("/getRecursosDisponibles")
	@RequestMapping(value = "/getRecursosDisponibles", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getRecursosDisponibles(
			@RequestBody RecursosDisponiblesDTO recursosDisponibles) {
		
		try {
			return this.transferirPersonasService
					.obtenerRecursosDisponibles(recursosDisponibles)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Guarda las personas transferidas a los diferentes recursos asignados.")
	@PostMapping("/insertPersonasARecursosAsignados")
	@RequestMapping(value = "/insertPersonasARecursosAsignados", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> insertPersonasARecursosAsignados(
			@RequestBody FormInsertPersonToRecursoAsignadoDTO recursosTransferidos) {
		try {
			return this.transferirPersonasService.insertarRecursosTransferidos(recursosTransferidos)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}
}
