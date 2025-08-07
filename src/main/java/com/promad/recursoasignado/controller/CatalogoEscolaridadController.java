package com.promad.recursoasignado.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.promad.recursoasignado.dto.MensajeDTO;
import com.promad.recursoasignado.dto.recurso.CatalogoEscolaridadDTO;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.service.ICatalogoEscolaridadService;
import com.promad.recursoasignado.utils.Validator;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

//Este codigo es de LGB comenta que era para administracion pero no esta concluido
//Comentario :SF 19/02/2020

@Api()
@RestController(value = "/api/escolaridad")
@RequestMapping("/api/escolaridad")
public class CatalogoEscolaridadController {

	@Autowired
	private ICatalogoEscolaridadService escolaridadService;

	protected static final String FAILED = "FAILED";
	protected static final String UUID = "El atributo uuid es invalido";

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@ApiOperation(value = "Metodo que Obtiene todos los datos del catalogo escolaridad", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/escolaridad-obtener")
	public ResponseEntity obtenerCatalogoEscolaridad(@RequestBody CatalogoEscolaridadDTO dto) {

		try {
			Validator.validate(dto.getUuid()).isEmpty(UUID);
			String json = escolaridadService.obtenerCatalogoEscolaridad(dto);
			return new ResponseEntity<>(json, HttpStatus.OK);
		} catch (ExceptionRecursosAsignados e) {
			return new ResponseEntity(new MensajeDTO("" + e.getMessage(), "failed"), HttpStatus.BAD_REQUEST);
		}
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@ApiOperation(value = "Metodo para insertar datos al catalogo escolaridad", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/escolaridad-insertar")
	public ResponseEntity insertarCatalogoEscolaridad(@RequestBody CatalogoEscolaridadDTO dto) {

		try {
			Validator.validate(dto.getUuid()).isEmpty(UUID);
			Validator.validate(dto.getIdEscolaridad()).minimo("El Id escolaridad es Requerido");
			String json = escolaridadService.insertarCatalogoEscolaridad(dto);
			return new ResponseEntity<>(json, HttpStatus.OK);
		} catch (ExceptionRecursosAsignados e) {
			return new ResponseEntity(new MensajeDTO("" + e.getMessage(), FAILED), HttpStatus.BAD_REQUEST);
		}
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@ApiOperation(value = "Metodo para Actualizar datos del catalogo escolaridad", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/escolaridad-actualizar")
	public ResponseEntity actualizarCatalogoEscolaridad(@RequestBody CatalogoEscolaridadDTO dto) {

		try {
			Validator.validate(dto.getUuid()).isEmpty(UUID);
			Validator.validate(dto.getIdEscolaridad()).minimo("El Id escolaridad es Requerido");
			String json = escolaridadService.actualizarCatalogoEscolaridad(dto);
			return new ResponseEntity<>(json, HttpStatus.OK);
		} catch (ExceptionRecursosAsignados e) {
			return new ResponseEntity(new MensajeDTO("" + e.getMessage(), FAILED), HttpStatus.BAD_REQUEST);
		}
	}

	@ApiOperation(value = "Metodo para eliminar datos del catalogo escolaridad", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/escolaridad-eliminar")
	public ResponseEntity eliminarCatalogoEscolaridad(@RequestBody CatalogoEscolaridadDTO dto) {

		try {
			Validator.validate(dto.getUuid()).isEmpty(UUID);
			Validator.validate(dto.getIdEscolaridad()).minimo("El Id escolaridad es Requerido");
			String json = escolaridadService.eliminarCatalogoEscolaridad(dto);
			return new ResponseEntity<>(json, HttpStatus.OK);
		} catch (ExceptionRecursosAsignados e) {
			return new ResponseEntity(new MensajeDTO("" + e.getMessage(), FAILED), HttpStatus.BAD_REQUEST);
		}
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@ApiOperation(value = "Metodo de busqueda por id en el catalogo escolaridad", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/escolaridad-idBusqueda")
	public ResponseEntity getEscolaridad(@RequestBody CatalogoEscolaridadDTO dto) {

		try {
			Validator.validate(dto.getUuid()).isEmpty(UUID);
			Validator.validate(dto.getIdEscolaridad()).minimo("El Id escolaridad es Requerido");
			String json = escolaridadService.obtenerEscolaridad(dto);
			return new ResponseEntity<>(json, HttpStatus.OK);
		} catch (ExceptionRecursosAsignados ex) {
			return new ResponseEntity(new MensajeDTO("" + ex.getMessage(), FAILED), HttpStatus.BAD_REQUEST);
		}
	}

}
