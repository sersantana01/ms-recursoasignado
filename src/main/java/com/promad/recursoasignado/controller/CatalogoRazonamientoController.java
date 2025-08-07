
package com.promad.recursoasignado.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.promad.recursoasignado.dto.MensajeDTO;
import com.promad.recursoasignado.dto.ProgramasEspecialesRazonamientoDTO;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.service.ICatalogoRazonamientoService;
import com.promad.recursoasignado.utils.Validator;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

@Api()
@RestController(value = "/api/razonamiento")
@RequestMapping("/api/razonamiento")
public class CatalogoRazonamientoController {

	@Autowired
	ICatalogoRazonamientoService iCatalogoRazonamientoService;

	protected static final String FAILED = "FAILED";
	protected static final String UUID = "El atributo uuid es invalido";

	@ApiOperation(value = "Catalogo de razonamiento que obtiene los datos", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/catRazonamiento-obtener")
	public ResponseEntity obtenerCatRazonamiento(@RequestBody ProgramasEspecialesRazonamientoDTO dto) {
		try {

			Validator.validate(dto.getUuid()).isnull(UUID);

			String json = iCatalogoRazonamientoService.obtenerCatRazonamiento(dto);
			return new ResponseEntity<String>(json, HttpStatus.OK);
		} catch (ExceptionRecursosAsignados e) {
			return new ResponseEntity(new MensajeDTO("" + e.getMessage(), "failed"), HttpStatus.BAD_REQUEST);
		}
	}

	@ApiOperation(value = "Metodo donde se  inserta datos del catalogo de razonamiento", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/catRazonamiento-insertar")
	public ResponseEntity insertarCatRazonamiento(@RequestBody ProgramasEspecialesRazonamientoDTO dto) {

		try {
			Validator.validate(dto.getUuid()).isnull(UUID);

			String json = iCatalogoRazonamientoService.insertarCatRazonamiento(dto);
			return new ResponseEntity<String>(json, HttpStatus.OK);
		} catch (ExceptionRecursosAsignados e) {
			return new ResponseEntity(new MensajeDTO("" + e.getMessage(), "failed"), HttpStatus.BAD_REQUEST);
		}
	}

	@ApiOperation(value = "Metodo donde se actualiza datos del catalogo de razonamiento", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/catRazonamiento-actualizar")
	public ResponseEntity actualizarCatRazonamiento(@RequestBody ProgramasEspecialesRazonamientoDTO dto) {

		try {
			Validator.validate(dto.getUuid()).isnull(UUID);
			Validator.validate(dto.getIdTipoCierre()).minimo("El campo id tipo cierre es requerido");

			String json = iCatalogoRazonamientoService.actualizarCatRazonamiento(dto);
			return new ResponseEntity<String>(json, HttpStatus.OK);
		} catch (ExceptionRecursosAsignados e) {
			return new ResponseEntity(new MensajeDTO("" + e.getMessage(), "failed"), HttpStatus.BAD_REQUEST);
		}
	}

	@ApiOperation(value = "Metodo donde se actualiza datos del catalogo de razonamiento", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/catRazonamiento-eliminar")
	public ResponseEntity eliminarCatRazonamiento(@RequestBody ProgramasEspecialesRazonamientoDTO dto) {

		try {
			Validator.validate(dto.getUuid()).isnull(UUID);
			Validator.validate(dto.getIdTipoCierre()).minimo("El campo id tipo cierre es requerido");

			String json = iCatalogoRazonamientoService.eliminarCatRazonamiento(dto);
			return new ResponseEntity<String>(json, HttpStatus.OK);
		} catch (ExceptionRecursosAsignados e) {
			return new ResponseEntity(new MensajeDTO("" + e.getMessage(), "failed"), HttpStatus.BAD_REQUEST);
		}
	}

	@ApiOperation(value = "Metodo donde se elimina datos del catalogo de razonamiento", notes = "Requiere uuid", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@PostMapping("/catRazonamiento-idBusqueda")
	public ResponseEntity<?> catRazonamiento(@RequestBody ProgramasEspecialesRazonamientoDTO dto) {

		try {
			Validator.validate(dto.getUuid()).isnull(UUID);
			Validator.validate(dto.getIdTipoCierre()).minimo("El ID tipo cierre");
			String json = iCatalogoRazonamientoService.idBusquedaCatRazonamiento(dto);
			return new ResponseEntity<>(json, HttpStatus.OK);

		} catch (ExceptionRecursosAsignados e) {
			return new ResponseEntity<MensajeDTO>(new MensajeDTO("" + e.getMessage(), "failed"),
					HttpStatus.BAD_REQUEST);
		}

	}

}
