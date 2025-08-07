package com.promad.recursoasignado.form;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;

import reactor.core.publisher.Mono;

@Service
public class MapValidarFormEnRevisionRecurso {

	public MapValidarFormEnRevisionRecurso() {

	}

	////////////// VALIDACIONES RAZONAMIENTO INSTITUCION///////
	public Mono<String> validarRevisionRecurso(FormInsertRevisionRecurso parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}

		if (parametros.getCallePrincipal() == null) {
			lista.add("CALLE PRINCIPAL no debe ser nulo");
		}
		if (parametros.getDescripcion() == null) {
			lista.add("DESCRIPCION no debe ser nulo");
		}
		if (parametros.getIdMotivoRevision() == null) {
			lista.add("MOTIVO REVISION no debe ser nulo");
		}
		if (parametros.getIdRecurso() == null) {
			lista.add("ID RECURSO no debe ser nulo");
		}
		if (parametros.getLugar() == null) {
			lista.add("LUGAR no debe ser nulo");
		}

		if (lista.size() > 0) {

			erroMap.put("errores", lista);
			mapValidacion = new ResponseEntity<>(erroMap, HttpStatus.BAD_REQUEST);
			Gson gson = new Gson();
			return Mono.just(gson.toJson(erroMap));

		} else {

			return null;
		}

	}

	public Mono<String> validarGetRevisionRecurso(FormGetRevisionRecurso parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}

		if (parametros.getIdRecurso() == null) {
			lista.add("ID RECURSO no debe ser nulo");
		}

		if (lista.size() > 0) {
			erroMap.put("errores", lista);
			mapValidacion = new ResponseEntity<>(erroMap, HttpStatus.BAD_REQUEST);
			Gson gson = new Gson();
			return Mono.just(gson.toJson(erroMap));

		} else {

			return null;
		}

	}

	public Mono<String> validarUpdateRevisionRecurso(FormUpdateRevisionRecurso parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}

		if (parametros.getIdRecurso() == null) {
			lista.add("ID RECURSO no debe ser nulo");
		}
		if (parametros.getObservaciones() == null) {
			lista.add("OBSERVACIONES no debe ser nulo");
		}
		if (parametros.getModificadoPor() == null) {
			lista.add("MODIFICADO POR no debe ser nulo");
		}

		if (lista.size() > 0) {

			erroMap.put("errores", lista);
			mapValidacion = new ResponseEntity<>(erroMap, HttpStatus.BAD_REQUEST);
			Gson gson = new Gson();
			return Mono.just(gson.toJson(erroMap));

		} else {

			return null;
		}

	}

}
