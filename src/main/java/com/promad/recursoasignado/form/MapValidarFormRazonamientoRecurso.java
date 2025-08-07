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
public class MapValidarFormRazonamientoRecurso {

	public MapValidarFormRazonamientoRecurso() {

	}

	////////////// VALIDACIONES SOBRE UN RECURSO ASIGNADO AL MOMENTO DE
	////////////// INSERTARLO///////
	public Mono<String> validarRazonamientoRecurso(FormInsertRazonamientoRecurso recursoAsig) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (recursoAsig.getUuid() == null) {

			// erroMap.put("uuid", " uuid no debe ser nulo");
			lista.add("UUID no debe ser nulo");
		}
		if (recursoAsig.getIdTipoCierre() == null) {

			lista.add("ID TIPO CIERRE no debe ser nulo");
		}
		if (recursoAsig.getObservaciones() == null) {

			lista.add("OBSERVACIONES no debe ser nulo");
		}

		if (recursoAsig.getIdEvento() == null) {

			lista.add("ID EVENTO no debe ser nulo");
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

	public Mono<String> validarGetCatalogoTiposCierre(FormGetCatTiposRazonamiento parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getTipoCierre() == null) {
			lista.add("tipoCierre no debe ser nulo");
		}
		if (parametros.getIdInstitucion() == null) {
			lista.add("idInstitucion no debe ser nulo");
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

	public Mono<String> validarGetListaDetenidosLesionadosDeTodosRecursos(
			FormGetListaDetenidosLesionadosTodos parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getIdEvento() == null) {
			lista.add("idEvento no debe ser nulo");
		}
		if (parametros.getIdInstitucionAsignada() == null) {
			lista.add("idInstitucionAsignada no debe ser nulo");
		}
		if (parametros.getIdRecurso() == null) {
			lista.add("idRecurso no debe ser nulo");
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

	public Mono<String> validarGetListaLesionadosDeUnRecurso(FormGetListaDetenidosLesionadosRecurso parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getIdEvento() == null) {
			lista.add("idEvento no debe ser nulo");
		}
		if (parametros.getIdRecurso() == null) {
			lista.add("idRecurso no debe ser nulo");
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

	public Mono<String> validarGetListaDetenidosDeUnRecurso(FormGetListaDetenidosLesionadosRecurso parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getIdEvento() == null) {
			lista.add("idEvento no debe ser nulo");
		}
		if (parametros.getIdRecurso() == null) {
			lista.add("idRecurso no debe ser nulo");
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

	public Mono<String> validarDeleteLesionadosDetenidosDetalle(FormQuitaDetalleLesionadoDetenido parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getIdRegistro() == null) {
			lista.add("idRegistro no debe ser nulo");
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

	public Mono<String> validarSaveLesionadosDetenidosDetalle(FormInsertDetalleLesionadoDetenido parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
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

	public Mono<String> validarSaveMuertoDetalle(FormInsertDetalleMuerto parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getCreadoPor() == null) {
			lista.add("creadoPor no debe ser nulo");
		}
		if (parametros.getIdRecurso() == null) {
			lista.add("idRecurso no debe ser nulo");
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

	public Mono<String> validarSaveLesionado(FormInsertLesionadosEvento parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getCreadoPor() == null) {
			lista.add("creadoPor no debe ser nulo");
		}
		if (parametros.getCantidadLesionados() == null) {
			lista.add("cantidadLesionados no debe ser nulo");
		}
		if (parametros.getIdEvento() == null) {
			lista.add("idEvento no debe ser nulo");
		}
		if (parametros.getIdRecurso() == null) {
			lista.add("idRecurso no debe ser nulo");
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

	public Mono<String> validarSaveMuerto(FormInsertMuertosEvento parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getCreadoPor() == null) {
			lista.add("creadoPor no debe ser nulo");
		}
		if (parametros.getCantidadMuertos() == null) {
			lista.add("cantidadMuertos no debe ser nulo");
		}
		if (parametros.getIdEvento() == null) {
			lista.add("idEvento no debe ser nulo");
		}
		if (parametros.getIdRecurso() == null) {
			lista.add("idRecurso no debe ser nulo");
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

	public Mono<String> validarSaveDetenido(FormInsertDetenidosEvento parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getCreadoPor() == null) {
			lista.add("creadoPor no debe ser nulo");
		}
		if (parametros.getCantidadDetenidos() == null) {
			lista.add("cantidadDetenidos no debe ser nulo");
		}
		if (parametros.getIdEvento() == null) {
			lista.add("idEvento no debe ser nulo");
		}
		if (parametros.getIdRecurso() == null) {
			lista.add("idRecurso no debe ser nulo");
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

	public Mono<String> validarQuitaDetenido(FormQuitaDetenidosEvento parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getIdDetenido() == null) {
			lista.add("idDetenido  no debe ser nulo");
		}

		if (parametros.getModificadoPor() == null) {
			lista.add("modificadoPor  no debe ser nulo");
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

	public Mono<String> validarQuitaLesionados(FormQuitaLesionadosEvento parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getIdLesionado() == null) {
			lista.add("idLesionado  no debe ser nulo");
		}

		if (parametros.getModificadoPor() == null) {
			lista.add("modificadoPor  no debe ser nulo");
		}

		if (lista.size() > 0) {

			erroMap.put("errores", lista);
			mapValidacion = new ResponseEntity<>(erroMap, HttpStatus.BAD_REQUEST);

			Gson gson = new Gson();
			return Mono.just(gson.toJson(erroMap));

		} else {

			return null;
		}
		// return mapValidacion;
	}

	public Mono<String> validarQuitaMuertos(FormQuitaMuertosEvent parametros) {

		ResponseEntity<?> mapValidacion = null;
		Map<String, List<String>> erroMap = new HashMap<>();
		List<String> lista = new ArrayList<String>();

		if (parametros.getUuid() == null) {
			lista.add("UUID no debe ser nulo");
		}
		if (parametros.getIdMuerto() == null) {
			lista.add("idMuerto no debe ser nulo");
		}

		if (parametros.getModificadoPor() == null) {
			lista.add("modificadoPor  no debe ser nulo");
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
