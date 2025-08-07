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

import com.promad.recursoasignado.dto.MonitoreoAsignacionIncidenteDTO;
import com.promad.recursoasignado.service.IMonitoreoAsignacionIncidenteService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

@Api()
@RestController(value = "monitoreoAsignacionIncidente")
@RequestMapping("api/monitoreoAsignacionIncidente")
public class MonitoreoAsignacionIncidenteController {

	@Autowired
	private IMonitoreoAsignacionIncidenteService iMonitoreoAsignacionIncidenteService;

	@ApiOperation(value = "Monitoreo de Asignacion de Incidentes", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/monitoreoAsignacionIncidente-obtener")
	@RequestMapping(value = "/monitoreoAsignacionIncidente-obtener", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> obtenerUsuariosConectadosZp(
			@ApiParam(value = "Json de parametros para obtener el Monitoreo de Asignacion de Incidentes", required = true) @Valid @RequestBody MonitoreoAsignacionIncidenteDTO parametros,
			BindingResult result) {

		try {
			return this.iMonitoreoAsignacionIncidenteService.obtenerUsuariosConectadosZp(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

}
