package com.promad.recursoasignado.form;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.google.gson.Gson;
import com.promad.recursoasignado.dto.SalidaRecursoPuntoFijo;

import reactor.core.publisher.Mono;

@Service
public class MapValidarFormRecursoAsigService {

	public MapValidarFormRecursoAsigService() {

	}

	////////////// VALIDACIONES SOBRE UN RECURSO ASIGNADO AL MOMENTO DE
	////////////// INSERTARLO///////

	public Mono<String> validarRecursoAsignadoForm(FormInsertRecursoAsig recursoAsig) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (recursoAsig.getUuid() == null) {
			lista.add("uuid no debe ser nulo");
		}

		if (recursoAsig.getIdInstAsignada() == null) {
			lista.add("id Institucion asignada no debe ser nulo");
		}

		if (recursoAsig.getIdRecurso() == null) {
			lista.add("id Recurso no debe ser nulo");

		}

		if (recursoAsig.getCreadoPor() == null) {
			lista.add("creadoPor no debe ser nulo");
		}

		if (recursoAsig.getIdEvento() == null) {
			lista.add("id Evento no debe ser nulo");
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

	public Mono<String> validarLlegadaRecursoForm(FormUpdateLlegadaRecAsignado recursoAsig) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (recursoAsig.getUuid() == null) {
			lista.add("uuid no debe ser nulo");
		}

		if (recursoAsig.getIdInstAsignada() == null) {
			lista.add("id Institucion asignada no debe ser nulo");
		}

		if (recursoAsig.getIdRecurso() == null) {
			lista.add("id Recurso no debe ser nulo");
		}

		if (recursoAsig.getIdUsuario() == null) {
			lista.add("idUsuario no debe ser nulo");
		}

		if (recursoAsig.getIdEvento() == null) {
			lista.add("id Evento no debe ser nulo");
		}

		if (lista.size() > 0) {
			erroMap.put("errores", lista);
			mapValidacion = new ResponseEntity<>(erroMap, HttpStatus.BAD_REQUEST);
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

	public Mono<String> validarGetInstitucionesDespacho(FormGetInstPlanMaestro parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("uuid no debe ser nulo");
		}

		if (parametros.getIdRol() == null) {
			lista.add("idRol asignada no debe ser nulo");
		}

		if (parametros.getIdUsuario() == null) {
			lista.add("idUsuario asignada no debe ser nulo");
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

	public Mono<String> validarGetRecursosByZp(FormGetRecursosByZp parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("uuid no debe ser nulo");
		}

		if (parametros.getZp() == null) {
			lista.add("zp asignada no debe ser nulo");
		}

		if (parametros.getIdUsuario() == null) {
			lista.add("idUsuario asignada no debe ser nulo");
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

	public Mono<String> validarGetRecursosAsigEvento(FormGetRecursosAsigEvento parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("uuid no debe ser nulo");
		}

		if (parametros.getIdEvento() == null) {
			lista.add("idEvento asignada no debe ser nulo");
		}

		if (parametros.getIdInstAsig() == null) {
			lista.add("idInstAsig asignada no debe ser nulo");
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

//	Salida de recurso en revision
	public Mono<String> validarSalidaRecursoPuntoFijo(SalidaRecursoPuntoFijo parametro) {
		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametro.getUuid() == null) {
			lista.add("El uuid no debe ser nulo");
		}
		if (lista.size() > 0) {
			erroMap.put("Errorres", lista);
			mapValidacion = new ResponseEntity<>(erroMap, HttpStatus.BAD_REQUEST);
			Gson gson = new Gson();
			return Mono.just(gson.toJson(erroMap));
		} else {
			return null;
		}
	}

	public Mono<String> validarGetRecursosUsuarioInstitucion(FormGetRecursosDeInstituciones parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("uuid no debe ser nulo");
		}

		if (parametros.getIdInstitucion() == null) {
			lista.add("idInstitucion no debe ser nulo");
		}

		if (parametros.getIdUsuario() == null) {
			lista.add("idUsuario no debe ser nulo");
		}

		if (parametros.getIdRolUsuario() == null) {
			lista.add("idRolUsuario no debe ser nulo");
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
