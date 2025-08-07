package com.promad.recursoasignado.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.promad.recursoasignado.dto.recurso.PedirUnRecursoPrestadoDTO;
import com.promad.recursoasignado.service.IPedirUnRecursoPrestadoService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import reactor.core.publisher.Mono;

@Api()
@RestController(value = "/api/recursoPrestado")
@RequestMapping("/api/recursoPrestado")

public class PedirUnRecursoPrestadoController {
	@Autowired
	private IPedirUnRecursoPrestadoService iPrestadoService;

	@ApiOperation(value = "Metodo que Obtiene obtener pedir un recurso prestado", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/pedirUnRecursoPrestado-obtener")
	public Mono<ResponseEntity<String>> obtenerRecursoPrestado(@RequestBody PedirUnRecursoPrestadoDTO dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iPrestadoService.obtenerRecursoPrestado(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo que Obtiene obtener pedir un recurso prestado", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/pedirUnRecursoPrestado-insertar")
	public Mono<ResponseEntity<String>> insertarRecursoPrestado(@RequestBody PedirUnRecursoPrestadoDTO dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iPrestadoService.insertarRecursoPrestado(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo que Obtiene obtener pedir un recurso prestado", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/pedirUnRecursoPrestado-eliminar")
	public Mono<ResponseEntity<String>> eliminarRecursoPrestado(@RequestBody PedirUnRecursoPrestadoDTO dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.iPrestadoService.eliminarRecursoPrestado(dto)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

}
