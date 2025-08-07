package com.promad.recursoasignado.controller;

import com.google.gson.Gson;
import com.promad.recursoasignado.dto.InactivoTemporalmenteDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.form.FormInactivoRecurso;
import com.promad.recursoasignado.form.MapValidarFormInactivoRecurso;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.RecursosAsignadosInactivoService;
import com.promad.recursoasignado.utils.CodigosRespuesta;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import javax.validation.Valid;
import java.time.LocalDateTime;

@Api()
@RestController(value = "recursosAsignadosInactivo")
@RequestMapping("api/recursosAsignadosInactivo")
public class RecursosAsignadosInactivoController {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosInactivoController.class);

	@Autowired
	private RecursosAsignadosInactivoService recursosAsignadosInactivoService;

	@Autowired
	MapValidarFormInactivoRecurso validarInactivoRecurso;

	@Autowired
	private CodigosRespuesta cr;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;

	@ApiOperation(value = "Pone inactivo recurso", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/setInactivoRecurso")
	@RequestMapping(value = "/setInactivoRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> ponerInactivoRecurso(
			@ApiParam(value = "Json de parametros para poner recurso en inactivo", required = true) @Valid @RequestBody FormInactivoRecurso parametros,
			BindingResult result) {

		Mono<String> errorMap = validarInactivoRecurso.validarSetInactivo(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			if(parametros.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+parametros.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			Mono<String> response = this.recursosAsignadosInactivoService.ponerInactivoRecurso(parametros);
			ResponseMovimientosRecursoDto res = new Gson().fromJson(response.block(),
					ResponseMovimientosRecursoDto.class);
			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {
				String idEvento = null;
				if (parametros.getIdEvento() != null && parametros.getIdEvento() > 0) {
					idEvento = parametros.getIdEvento().toString();
				}
				
				 this.recursosAsignadosInactivoService.notificarSigaEstusUnidad(parametros.getUuid(), parametros.getIdRecurso().toString() ,  parametros.getIdEvento().toString()  ); 
				
				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(
						parametros.getIdRecurso().toString(), idEvento, null, parametros.getUuid(),
						parametros.getUuidOrigen(), null, null, res.getID_RECURSO_ASG());
				this.iInterOperabilidadService.notificarInteroperavilidadInactivoTemporamente(json);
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

	@ApiOperation(value = "Catalogo tipo actividad", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/catActividadInactivo")
	@RequestMapping(value = "/catActividadInactivo", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> obtenerCatActividadInactivo(
			@ApiParam(value = "Json de parametros para obtener catalogo inactivo", required = true) @Valid @RequestBody FormInactivoRecurso parametros,
			BindingResult result) {
		try {
			return this.recursosAsignadosInactivoService.obtieneCatActividadInactivo(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Inactivo temporalmemte actualizar", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/inactivoTemporamente-actualizar")
	@RequestMapping(value = "/inactivoTemporamente-actualizar", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> actualizarInactivoTemporalmente(
			@ApiParam(value = "Json de parametros para obtener catalogo inactivo", required = true) @Valid @RequestBody InactivoTemporalmenteDTO dto,
			BindingResult result) {

		try {
			if(dto.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+dto.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			Mono<String> response = this.recursosAsignadosInactivoService.actualizarInactivoTemporalmente(dto);
			ResponseMovimientosRecursoDto res = new Gson().fromJson(response.block(),
					ResponseMovimientosRecursoDto.class);
			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {
				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(dto.getIdRecurso().toString(),
						null, null, dto.getUuid().toString(), dto.getUuidOrigen(), null, null, res.getID_RECURSO_ASG());
				this.iInterOperabilidadService.notificarInteroperavilidadInactivoTemporamenteActualizar(json);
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
