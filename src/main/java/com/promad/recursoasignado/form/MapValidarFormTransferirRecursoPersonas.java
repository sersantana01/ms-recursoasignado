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
public class MapValidarFormTransferirRecursoPersonas {
	
	
	public MapValidarFormTransferirRecursoPersonas() {
		
	}
	
	public Mono<String> validarObtenerDatosDelRecursoPorTransferir(FormRecursoTransferirDTO parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("uuid no debe ser nulo");
		}

		if (parametros.getIdEvento() == null) {
			lista.add("idEvento no debe ser nulo");
		}

		if (parametros.getIdRecurso() == null) {
			lista.add("idRecurso no debe de ser nulo");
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
