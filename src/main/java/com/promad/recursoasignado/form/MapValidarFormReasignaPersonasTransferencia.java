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
public class MapValidarFormReasignaPersonasTransferencia {

	public MapValidarFormReasignaPersonasTransferencia() {

	}

	public Mono<String> validarReasignacionPersonas(FormInsertReasignarLesionadoDetenido parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}

		if (parametros.getIdDetenidoLesionadoInst() == null) {
			lista.add("idDetenidoLesionadoInst no debe ser nulo");
		}

		if (parametros.getCantidad() == null) {
			lista.add("cantidad no debe ser nulo");
		}

		if (parametros.getIdRecursoReceptor() == null) {
			lista.add("idRecursoReceptor no debe ser nulo");
		}
		if (parametros.getCreadoPor() == null) {
			lista.add("creadoPor no debe ser nulo");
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

	public Mono<String> validarMovimientoTransferencia(FormInsertTransferenciaLesionadoDetenido parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}

		if (parametros.getIdDetenidoLesionadoInst() == null) {
			lista.add("idDetenidoLesionadoInst no debe ser nulo");
		}

		if (parametros.getObservacionesTransferencia() == null) {
			lista.add("observacionesTransferencia no debe ser nulo");
		}

		if (parametros.getModificadoPor() == null) {
			lista.add("modificadoPor no debe ser nulo");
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
