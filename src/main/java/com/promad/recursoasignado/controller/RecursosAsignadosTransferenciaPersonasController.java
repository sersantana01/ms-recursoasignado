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

import com.promad.recursoasignado.form.FormInsertReasignarLesionadoDetenido;
import com.promad.recursoasignado.form.FormInsertTransferenciaLesionadoDetenido;
import com.promad.recursoasignado.form.MapValidarFormReasignaPersonasTransferencia;
import com.promad.recursoasignado.service.RecursosAsignadosTransferenciaPersonasService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

@Api(value = "RecursosAsignadosTransferenciaPersonas", description = "Permite operaciones para la funcionalidad de transferencias de personas entre recursos y derivados")
@RestController(value = "recursosAsignadosTransferenciaPersonas")
@RequestMapping("api/recursosAsignadosTransferenciaPersonas")
public class RecursosAsignadosTransferenciaPersonasController {

	@Autowired
	private RecursosAsignadosTransferenciaPersonasService recursosAsignadosTransferenciaPersonasService;

	@Autowired
	MapValidarFormReasignaPersonasTransferencia validarFormReasignaPersonasTransferencia;

	@ApiOperation(value = "Guarda una nueva reasignacion de detenidos/lesionados de acuerdo a un recurso y una cantidad ")
	@PostMapping("/reasignaDetenidosLesionados")
	@RequestMapping(value = "/reasignaDetenidosLesionados", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> reasignaDetenidosLesionados(
			@ApiParam(value = "Json de parametros para guardar una nueva reasignacion de detenidos/lesionados", required = true) @Valid @RequestBody FormInsertReasignarLesionadoDetenido parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormReasignaPersonasTransferencia.validarReasignacionPersonas(parametros);
		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosTransferenciaPersonasService.reasignarPersonas(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Cierra la transferencia de detenidos/lesionados")
	@PostMapping("/transfiereDetenidosLesionados")
	@RequestMapping(value = "/transfiereDetenidosLesionados", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> transfiereDetenidosLesionados(
			@ApiParam(value = "Json de parametros para guardar confirmar la transferencia de detenidos/lesionados", required = true) @Valid @RequestBody FormInsertTransferenciaLesionadoDetenido parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormReasignaPersonasTransferencia.validarMovimientoTransferencia(parametros);
		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosTransferenciaPersonasService.transfiereDetenidosLesionados(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

}
