package com.promad.recursoasignado.service.impl;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.RecursoEnTranferirPersonaDTO;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.service.IRecursoEnTranferirPersonasService;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")

public class RecursoEnTranferirPersonaServiceImpl implements IRecursoEnTranferirPersonasService {

	private Logger logger = LoggerFactory.getLogger(RecursoEnTranferirPersonaServiceImpl.class);

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${nombre.paquete.catalogo}")
	private String catalogo;
	@Value("${spring.application.name}")
	private String nombreMS;
	@Value("${nombre.store.procedure.mov_transferir_personas}")
	private String movTransferirPersonas;
	@Value("${nombre.store.procedure.cat_institucion}")
	private String catInstitucion;
	@Value("${nombre.store.procedure.actualizar_recurso_mov_transferir_personas}")
	private String estatusRecurso;

	@Autowired
	ClienteWeb clienteWeb;
	protected static final String INTEGER = "Integer";
	protected static final String STRING = "String";

	@Override
	public Mono<String> obtenerRecursoDestino(RecursoEnTranferirPersonaDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(movTransferirPersonas);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<>();
			listParametro.add(getParametro("uuid", STRING, dto.getUuid()));
			listParametro.add(getParametro("id_institucion", INTEGER, dto.getIdInstitucion()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	@Override
	public Mono<String> obtenerCatalogoInstituciones(RecursoEnTranferirPersonaDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(catalogo);
			parametrosData.setNombreStoreProcedure(catInstitucion);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<>();
			listParametro.add(getParametro("uuid", STRING, dto.getUuid()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	@Override
	public Mono<String> obtenerRecursoOrigen(RecursoEnTranferirPersonaDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(movTransferirPersonas);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<>();
			listParametro.add(getParametro("uuid", STRING, dto.getUuid().toString()));
			listParametro.add(getParametro("contadores", STRING, dto.getContadores()));
			listParametro.add(getParametro("transferidos", STRING, dto.getTransferidos()));
			listParametro.add(getParametro("id_recurso", INTEGER, dto.getIdRecurso()));
			listParametro.add(getParametro("id_evento", INTEGER, dto.getIdEvento()));
			parametrosData.setParam(listParametro);
			logger.info(new Gson().toJson(parametrosData));
			json = clienteWeb.getRequestDataQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	@Override
	public Mono<String> obtenerDetenidosTransferidos(RecursoEnTranferirPersonaDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(movTransferirPersonas);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<>();
			listParametro.add(getParametro("uuid", INTEGER, dto.getUuid()));
			listParametro.add(getParametro("contadores", STRING, dto.getContadores()));
			listParametro.add(getParametro("transferidos", STRING, dto.getTransferidos()));
			listParametro.add(getParametro("id_recurso", INTEGER, dto.getIdRecurso()));
			listParametro.add(getParametro("id_evento", INTEGER, dto.getIdEvento()));
			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	@Override
	public Mono<String> obtenerContadores(RecursoEnTranferirPersonaDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(movTransferirPersonas);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<>();
			listParametro.add(getParametro("uuid", STRING, dto.getUuid().toString()));
			listParametro.add(getParametro("id_recurso", INTEGER, dto.getIdRecurso()));
			listParametro.add(getParametro("id_evento", INTEGER, dto.getIdEvento()));
			listParametro.add(getParametro("transferidos", INTEGER, dto.getTransferidos()));
			listParametro.add(getParametro("contadores", STRING, dto.getContadores()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	@Override
	public Mono<String> insertarTransferirPersona(RecursoEnTranferirPersonaDTO dto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(movTransferirPersonas);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listParametro = new ArrayList<>();
			listParametro.add(getParametro("uuid", STRING, dto.getUuid()));
			listParametro.add(getParametro("creado_por", INTEGER, dto.getCreadoPor()));
			listParametro.add(getParametro("descripcion", STRING, dto.getDescripcion()));
			listParametro.add(getParametro("id_colonia", INTEGER, dto.getIdColonia()));
			listParametro.add(getParametro("id_municipio", INTEGER, dto.getIdMunicipio()));
			listParametro.add(getParametro("id_recurso_transferido", INTEGER, dto.getIdRecursoTransferido()));
			listParametro.add(getParametro("lugar", STRING, dto.getLugar()));
			listParametro.add(getParametro("v_estatus_actual", INTEGER, dto.getEstatusActualRecurso()));

			listParametro.add(getParametro("id_inst_asignada", INTEGER, dto.getIdInstitucionAsignada()));
			listParametro.add(getParametro("fecha_inicio", INTEGER, simpleDateFormat.format((new Date()))));
			listParametro.add(getParametro("id_evento", INTEGER, dto.getIdEvento()));
			listParametro.add(getParametro("id_recurso", INTEGER, dto.getIdRecurso()));

			parametrosData.setParam(listParametro);
			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
			json = clienteWeb.getRequestDataCQ(parametrosData);
		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	@Override
	public Mono<String> actualizarTransferirPersona(RecursoEnTranferirPersonaDTO dto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(movTransferirPersonas);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("PUT");

			List<ParametrosDto> listParametro = new ArrayList<>();
			listParametro.add(getParametro("uuid", STRING, dto.getUuid().toString()));
			listParametro.add(getParametro("creado_por", INTEGER, dto.getCreadoPor()));
			listParametro.add(getParametro("id_evento", INTEGER, dto.getIdEvento()));
			listParametro.add(getParametro("id_detenidos", INTEGER, dto.getIdDetenido()));
			listParametro.add(
					getParametro("id_detenidos_lesionados_inst", INTEGER, dto.getIdDetenidoLesionadoInstitucion()));
			listParametro.add(
					getParametro("id_institucion_destino_transf", INTEGER, dto.getIdInstitucionDestinoTransferido()));
			listParametro.add(getParametro("id_recurso", INTEGER, dto.getIdRecurso()));
			listParametro.add(getParametro("fecha_inicio", INTEGER, simpleDateFormat.format((new Date()))));
			listParametro.add(getParametro("id_recurso_origen", INTEGER, dto.getIdRecursoOrigen()));
			listParametro.add(getParametro("v_estatus_actual", INTEGER, dto.getEstatusActualRecurso()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataCQ(parametrosData);
		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	@Override
	public Mono<String> eliminarTransferirPersona(RecursoEnTranferirPersonaDTO dto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(movTransferirPersonas);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("DELETE");

			List<ParametrosDto> listParametro = new ArrayList<>();
			listParametro.add(getParametro("fecha_inicio", INTEGER, simpleDateFormat.format((new Date()))));
			listParametro.add(getParametro("id_detenido", INTEGER, dto.getIdDetenido()));
			listParametro.add(getParametro("id_evento", INTEGER, dto.getIdEvento()));
			listParametro.add(getParametro("id_recurso", INTEGER, dto.getIdRecurso()));
			listParametro.add(getParametro("id_recurso_asig_transferido", INTEGER, dto.getIdRecursoTransferido()));
			listParametro.add(getParametro("tipo", STRING, dto.getTipo()));
			listParametro.add(getParametro("uuid", INTEGER, dto.getUuid()));
			listParametro.add(getParametro("id_origen", INTEGER, dto.getIdOrigen()));
			listParametro.add(getParametro("modificado_por", INTEGER, dto.getModificadoPor()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;
	}

	@Override
	public Mono<String> actualizarEstatusRecurso(RecursoEnTranferirPersonaDTO dto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(estatusRecurso);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("PUT");

			List<ParametrosDto> listParametro = new ArrayList<>();
			listParametro.add(getParametro("uuid", STRING, dto.getUuid().toString()));
			listParametro.add(getParametro("creado_por", INTEGER, dto.getCreadoPor()));
			listParametro.add(getParametro("id_evento", INTEGER, dto.getIdEvento()));
			listParametro.add(getParametro("fecha_inicio", STRING, simpleDateFormat.format((new Date()))));
			listParametro.add(getParametro("id_recurso", INTEGER, dto.getIdRecurso()));
			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataCQ(parametrosData);
		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

}
