package com.promad.recursoasignado.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.form.FormRegresoZPRecurso;
import com.promad.recursoasignado.form.MapValidarFormRegresoZp;
import com.promad.recursoasignado.service.RecursosAsignadosRegresoZpService;
import com.promad.recursoasignado.utils.CodigosRespuesta;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import reactor.core.publisher.Mono;

@Api()
@RestController(value = "recursosAsignadosRegresoZp")
@RequestMapping("api/recursosAsignadosRegresoZp")
public class RecursosAsignadosRegresoZpController {

	@Autowired
	private RecursosAsignadosRegresoZpService recursosAsignadosRegresoZpService;

	@Autowired
	MapValidarFormRegresoZp validarRegresoZp;

	@Autowired
	private CodigosRespuesta cr;

	protected static final String FAILED = "FAILED";
	protected static final String UUID = "El atributo uuid es invalido";

	@ApiOperation(value = "Metodo para etrada Regreso Recurso a ZP", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/entradaRecursoRegresaZp")
	public Mono<ResponseEntity<String>> entradaRegresoZp(@RequestBody FormRegresoZPRecurso dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			Mono<String> response = this.recursosAsignadosRegresoZpService.entradaEnRegresoZp(dto);

			ResponseMovimientosRecursoDto res = new Gson().fromJson(response.block(),
					ResponseMovimientosRecursoDto.class);

			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {

				return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));

			} else {
				final HttpStatus estatus;
				estatus = cr.obtenerCodigoRespuesta(res.getERROR());
				res.setERROR_FRONT(cr.obtenerMsgRespuesta(res.getERROR()));
				Mono<String> toFront = Mono.just(new Gson().toJson(res));
				return toFront.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, estatus))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
			}

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Metodo para salida Regreso Recurso a ZP", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/salidaRecusroRegresaZp")
	public Mono<ResponseEntity<String>> salidaRegresoZp(@RequestBody FormRegresoZPRecurso dto) {

		Mono<String> errorUuid = Mono.just("Uuid no puede ser nulo");
		if (dto.getUuid() == null) {
			return errorUuid.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			Mono<String> response = this.recursosAsignadosRegresoZpService.salidaEnRegresoZp(dto);

			ResponseMovimientosRecursoDto res = new Gson().fromJson(response.block(),
					ResponseMovimientosRecursoDto.class);

			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {

				return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
			} else {

				final HttpStatus estatus;
				estatus = cr.obtenerCodigoRespuesta(res.getERROR());
				res.setERROR_FRONT(cr.obtenerMsgRespuesta(res.getERROR()));

				Mono<String> toFront = Mono.just(new Gson().toJson(res));

				return toFront.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, estatus))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
			}

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}
}
