package com.promad.recursoasignado.controller;

import com.google.gson.Gson;
import com.promad.recursoasignado.dto.ActivarDesactivarRecurso;
import com.promad.recursoasignado.dto.MensajeDTO;
import com.promad.recursoasignado.service.IActivarDesactivarRecursoImpl;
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
@RestController(value = "Activar o Desactivar Recursos")
@RequestMapping("api/activarDesactivarRecurso")
public class ActivarDesactivarRecursoController {

	@Autowired
	private IActivarDesactivarRecursoImpl iActivarDesactivarRecurso;

	@ApiOperation(value = "Obtiene catalogo de grupo recurso params (uuid, idInstitucion)", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerGrupoRecurso")
	@RequestMapping(value = "/obtenerGrupoRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getTiposMovimiento(
			@ApiParam(value = "Json de parametros para obtener catalogo de grupo recurso", required = true) @Valid @RequestBody ActivarDesactivarRecurso activarDesactivarRecurso,
			BindingResult result) {
		if (activarDesactivarRecurso.getIdInstitucion() == 0 || activarDesactivarRecurso.getUuid() == 0) {
			Mono<String> errorMap = Mono.just("Parametros invalidos");
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(
					new Gson().toJson(new MensajeDTO("Datos Invalidos", "BAD_REQUEST")), HttpStatus.BAD_REQUEST));
		}

		try {
			return this.iActivarDesactivarRecurso.obtenerGrupoRecurso(activarDesactivarRecurso)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Metodo para obtener instituciones", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerInstituciones")
	public Mono<ResponseEntity<String>> obtenerInstituciones(@RequestBody ActivarDesactivarRecurso dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == 0) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iActivarDesactivarRecurso.obtenerInstituciones(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo para obtener Recursos inactivos", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerRecursosInactivos")
	public Mono<ResponseEntity<String>> obtenerRecursosnactivos(@RequestBody ActivarDesactivarRecurso dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == 0) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iActivarDesactivarRecurso.obtenerRecursosInactivos(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo para obtener lista de ZPs", notes = "Requiere UUID", response = ResponseEntity.class, responseReference = "Estatus:200 - Ok, 400 - Error")
	@PostMapping("/obtenerZps")
	public Mono<ResponseEntity<String>> obtenerZps(@RequestBody ActivarDesactivarRecurso dto) {
		if (dto.getUuid() == 0 || dto.getIdInstitucion() == 0) {
			Mono<String> errorUuid = Mono.just("Parametros invalidos");
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iActivarDesactivarRecurso.obtenerZps(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception ex) {
			Mono<String> error = Mono.just(ex.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo para obtener los recurso activos", notes = "Requiere UUID", response = ResponseEntity.class, responseReference = "Estatus:200 - Ok, 400 - Error")
	@PostMapping("/obtenerRecursosActivos")
	public Mono<ResponseEntity<String>> obtenerRecursosActivos(@RequestBody ActivarDesactivarRecurso dto) {
		if (dto.getUuid() == 0 || dto.getIdInstitucion() == 0) {
			Mono<String> errorUuid = Mono.just("Parametros invalidos");
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iActivarDesactivarRecurso.obtenerRecursosActivos(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception ex) {
			Mono<String> error = Mono.just(ex.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo para obtener ZPs por recurso", notes = "Requiere UUID", response = ResponseEntity.class, responseReference = "Estatus:200 - Ok, 400 - Error")
	@PostMapping("/obtenerZpRecurso")
	public Mono<ResponseEntity<String>> obtenerZpRecurso(@RequestBody ActivarDesactivarRecurso dto) {
		if (dto.getUuid() == 0 || dto.getIdInstitucion() == 0) {
			Mono<String> errorUuid = Mono.just("Parametros invalidos");
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));

		}
		try {
			return this.iActivarDesactivarRecurso.obtenerZpRecurso(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception ex) {
			Mono<String> error = Mono.just(ex.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo para desactivar recurso", notes = "Requiere UUID", response = ResponseEntity.class, responseReference = "Estatus: 200 - Ok, 400 - Error")
	@PostMapping("/desactivarRecurso")
	public Mono<ResponseEntity<String>> desactivarRecurso(@RequestBody ActivarDesactivarRecurso dto) {
		if (dto.getUuid() == 0 || dto.getIdRecurso() == null) {
			Mono<String> errorUuid = Mono.just("Parametros invalidos");
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iActivarDesactivarRecurso.desactivarRecurso(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception ex) {
			Mono<String> error = Mono.just(ex.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo para activar recurso", notes = "Requiere UUID", response = ResponseEntity.class, responseReference = "Estatus: 200 - Ok, 400 - Error")
	@PostMapping("/activarRecurso")
	public Mono<ResponseEntity<String>> activarRecurso(@RequestBody ActivarDesactivarRecurso dto) {
		if (dto.getUuid() == 0 || dto.getIdRecurso() == null) {
			Mono<String> errorUuid = Mono.just("Parametros invalidos");
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iActivarDesactivarRecurso.activarRecurso(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception ex) {
			Mono<String> error = Mono.just(ex.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo para obtener los alementos asignados al recurso", notes = "Requiere UUID", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/obtenerElementosAsignados")
	public Mono<ResponseEntity<String>> obtenerElementosAsignados(@RequestBody ActivarDesactivarRecurso dto) {
		if (dto.getUuid() == 0 || dto.getIdRecurso() == null) {
			Mono<String> errorUuid = Mono.just("Parametros Invalidos");
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iActivarDesactivarRecurso.obtenerElementosAsignados(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception ex) {
			Mono<String> error = Mono.just(ex.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo de eliminar para desasignar tripulante", notes = "Requiere UUID", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/tripulante-eliminar")
	public Mono<ResponseEntity<String>> eliminarTripulante(@RequestBody ActivarDesactivarRecurso dto) {
		if (dto.getUuid() == 0) {
			Mono<String> errorUuid = Mono.just("Parametros Invalidos");
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iActivarDesactivarRecurso.eliminarTripulante(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception ex) {
			Mono<String> error = Mono.just(ex.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo de eliminar para desasignar tripulante", notes = "Requiere UUID", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/tripulante-insertar")
	public Mono<ResponseEntity<String>> insertarTripulante(@RequestBody ActivarDesactivarRecurso dto) {
		if (dto.getUuid() == 0 || dto.getIdRecurso() == null) {
			Mono<String> errorUuid = Mono.just("Parametros Invalidos");
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iActivarDesactivarRecurso.insertarTripulante(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception ex) {
			Mono<String> error = Mono.just(ex.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

}
