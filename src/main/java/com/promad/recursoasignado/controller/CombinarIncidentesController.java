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

import com.google.gson.Gson;
import com.promad.recursoasignado.dto.CombinarIncidentesDTO;
import com.promad.recursoasignado.dto.ResponseCombinarEventosDto;
import com.promad.recursoasignado.form.MapValidarFormCombinarIncidentes;
import com.promad.recursoasignado.service.ICombinarIncidentesService;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.utils.CodigosRespuesta;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

@Api(value = "CombinarIncidente", description = "Permite combinar varios incidentes")
@RestController(value = "combinarIncidente")
@RequestMapping("api/combinarIncidente")
public class CombinarIncidentesController {

	@Autowired
	private ICombinarIncidentesService iCombinarIncidentesService;

	@Autowired
	MapValidarFormCombinarIncidentes mapValidarFormCombinarIncidentes;

	@Autowired
	private CodigosRespuesta cr;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;

	@ApiOperation(value = "Combina servicios")
	@PostMapping("/combinarIncidente-insertar")
	@RequestMapping(value = "/combinarIncidente-insertar", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> compartirIncidente(
			@ApiParam(value = "Json de parametros para combinar incidentes ", required = true) @Valid @RequestBody CombinarIncidentesDTO parametros,
			BindingResult result) {

		Mono<String> errorMap = mapValidarFormCombinarIncidentes.validarSetCombinarIncidentes(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		Mono<String> validaciones = mapValidarFormCombinarIncidentes.validaciones(parametros);
		if (validaciones != null) {

			return validaciones
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {

			Mono<String> response = this.iCombinarIncidentesService.combinarIncidente(parametros);

			ResponseCombinarEventosDto res = new Gson().fromJson(response.block(), ResponseCombinarEventosDto.class);

			if (res.getEstatus() != null && res.getEstatus().equals("1")) {
				if (parametros.getUuidOrigen().equals("null") || parametros.getUuidOrigen().equals("0")) {
					this.iInterOperabilidadService.notificarInteroperavilidadAsociados(parametros);
				}
				return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));

			} else {

				final HttpStatus estatus;
				estatus = cr.obtenerCodigoRespuesta(res.getCodigo_error());
				res.setErrorFront(res.getMensaje());
				Mono<String> toFront = Mono.just(new Gson().toJson(res));

				return toFront.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, estatus))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));

			}

			/*
			 * 
			 * return this.iCombinarIncidentesService.combinarIncidente(parametros)
			 * .map(saveInformcion -> new ResponseEntity<String>(saveInformcion,
			 * HttpStatus.OK)) .defaultIfEmpty(new
			 * ResponseEntity<String>(HttpStatus.NOT_FOUND));
			 */

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}
}
