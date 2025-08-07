package com.promad.recursoasignado.form;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.dto.CombinarIncidentesDTO;

import reactor.core.publisher.Mono;

@Service
public class MapValidarFormCombinarIncidentes {

	public MapValidarFormCombinarIncidentes() {

	}

	public Mono<String> validarSetCombinarIncidentes(CombinarIncidentesDTO parametros) {

		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("uuid no debe ser nulo");
		}
		if (parametros.getCreadoPor() == null) {
			lista.add("creadoPor no debe ser nulo");
		}
		if (parametros.getDireccionIp() == null) {
			lista.add("la direccionIp no debe ser nulo");
		}
		if (parametros.getIdEventoAsociado() == null) {
			lista.add("El idEventoAsociado no debe ser nulo");
		}
		if (parametros.getIdPrimerEvento() == null) {
			lista.add("El idPrimerEvento no debe ser nulo");
		}
		if (parametros.getInstAsignadaAsociado() == null) {
			lista.add("La instAsignadaAsociado no debe ser nulo");
		}
		if (parametros.getInstAsignadaPrimera() == null) {
			lista.add("La instAsignadaPrimera no debe ser nulo");
		}
		if (parametros.getTipoRecurrente() == null) {
			lista.add("El tipoRecurrente no debe ser nulo");
		}

		if (lista.size() > 0) {
			erroMap.put("errores", lista);
			Gson gson = new Gson();
			return Mono.just(gson.toJson(erroMap));
		} else {
			return null;
		}

	}

	public Mono<String> validaciones(CombinarIncidentesDTO parametros) {

		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getTipoRecurrente().equals("DUPLICADO")) {

			if (parametros.getInstAsignadaAsociado() != parametros.getInstAsignadaPrimera()) {
				lista.add("La instAsignadaAsociado y la instAsignadaPrimera deben ser iguales");
			}

		}

		if (lista.size() > 0) {
			erroMap.put("errores", lista);
			Gson gson = new Gson();
			return Mono.just(gson.toJson(erroMap));
		} else {
			return null;
		}

	}

}
