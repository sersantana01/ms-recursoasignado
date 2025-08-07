package com.promad.recursoasignado.form;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import com.google.gson.Gson;

import reactor.core.publisher.Mono;

@Service
public class MapValidarFormCerrarEvento {

	public MapValidarFormCerrarEvento() {

	}

	public Mono<String> validarCerrarEvento(FormCerrarEvento parametros) {

		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("uuid no debe ser nulo");
		}
		if (parametros.getCreadoPor() == null) {
			lista.add("creadoPor no debe ser nulo");
		}
		if (parametros.getIdEvento() == null) {
			lista.add("idEvento no debe ser nulo");
		}

		if (parametros.getIdTipoCierre() == null) {
			lista.add("idTipoCierre no debe ser nulo");
		}

		if (parametros.getIdInstitucionAsignada() == null) {
			lista.add("idInstitucionAsignada no debe ser nulo");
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
