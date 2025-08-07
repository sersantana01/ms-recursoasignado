package com.promad.recursoasignado.dto;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

@Service
public class MapValidarFormLlamadaRondaService {

	private Logger logger = LoggerFactory.getLogger(MapValidarFormLlamadaRondaService.class);

	public MapValidarFormLlamadaRondaService() {

	}

	public ResponseEntity<?> valdarFormService(BindingResult result) {

		ResponseEntity<?> mapValidacion = null;
		if (result.hasErrors()) {
			logger.info("HAY ERRORES EN datos:" + result.hasErrors());

			Map<String, String> erroMap = new HashMap<>();
			for (FieldError field : result.getFieldErrors()) {
				erroMap.put(field.getField(), field.getDefaultMessage());
			}

			mapValidacion = new ResponseEntity<Map<String, String>>(erroMap, HttpStatus.BAD_REQUEST);
		}

		return mapValidacion;
	}

	public ResponseEntity<?> validarEventoForm(EventoDto evento) {

		ResponseEntity<?> mapValidacion = null;

		Map<String, Map> errors = new HashMap<>();
		Map<String, String> erroMap = new HashMap<>();

		if (evento.getNoTelefono() == null) {

			erroMap.put("numeroTelefonico", " numero telefonico no debe ser nulo");

		}
		if (evento.getOrigen() == null) {

			erroMap.put("origen", " origen no debe ser nulo");

		}

		if (evento.getNombreMotivo() == null) {

			erroMap.put("nombreMotivo", " motivo no debe ser nulo");

		}

		if (evento.getEjeX() == null) {

			erroMap.put("ejeX", " Eje X (latitud) no puede ser nulo");

		}

		if (evento.getEjeY() == null) {

			erroMap.put("ejeY", " Eje Y (longitud) no puede ser nulo");

		}

		logger.info("-----------------ERRORES--------------------------------");
		logger.info(erroMap.toString());
		logger.info("-----------------ERRORES--------------------------------");

		if (erroMap.size() > 0) {
			errors.put("errors", erroMap);
			mapValidacion = new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
		}

		return mapValidacion;
	}

}
