package com.promad.recursoasignado.service;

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
//import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormGetCatMotivosRevision;
import com.promad.recursoasignado.form.FormGetRevisionRecurso;
import com.promad.recursoasignado.form.FormInsertRevisionRecurso;
import com.promad.recursoasignado.form.FormUpdateRevisionRecurso;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosRevisionServiceImpl implements RecursosAsignadosRevisionService {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosRevisionServiceImpl.class);

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${catmotivosrevision.paquete}")
	private String nombrePaqueteMotivosRevision;
	@Value("${catmotivosrevision.store.catmotivosrevision}")
	private String nombreStoreProcedureGetMotivosRevision;

	@Value("${revisionrecurso.paquete}")
	private String nombrePaqueteRevisionRecurso;
	@Value("${revisionrecurso.store.revisionrecurso}")
	private String nombreStoreProcedureRevisionRecurso;

	@Value("${getrevisionrecurso.paquete}")
	private String nombrePaqueteGetRevisionRecurso;
	@Value("${getrevisionrecurso.store.getrevisionrecurso}")
	private String nombreStoreProcedureGetRevisionRecurso;

	@Value("${updaterevisionrecurso.paquete}")
	private String nombrePaqueteUpdateRevisionRecurso;
	@Value("${updaterevisionrecurso.store.updaterevisionrecurso}")
	private String nombreStoreProcedureUpdateRevisionRecurso;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> getMotivosRevision(FormGetCatMotivosRevision parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteMotivosRevision);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureGetMotivosRevision);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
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
	public Mono<String> insertRevisionRecurso(FormInsertRevisionRecurso parametrosDto) {

		String json = null;

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteRevisionRecurso);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureRevisionRecurso);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();

			listaParametros.add(getParametro("uuid", "String", parametrosDto.getUuid()));
			listaParametros.add(getParametro("id_recurso", "String", parametrosDto.getIdRecurso()));

			listaParametros.add(getParametro("id_motivo_revision", "String", parametrosDto.getIdMotivoRevision()));
			listaParametros.add(getParametro("observacion", "String", parametrosDto.getDescripcion()));

			if (parametrosDto.getCreadoPor() != "") {
				listaParametros.add(getParametro("creado_por", "String", parametrosDto.getCreadoPor()));
			}
			if (parametrosDto.getIdMunicipio() != "") {
				listaParametros.add(getParametro("id_municipio", "String", parametrosDto.getIdMunicipio()));
			}
			if (parametrosDto.getIdColonia() != "") {
				listaParametros.add(getParametro("id_colonia", "String", parametrosDto.getIdColonia()));
			}
			if (parametrosDto.getCallePrincipal() != "") {
				listaParametros.add(getParametro("calle", "String", parametrosDto.getCallePrincipal()));
			}
			if (parametrosDto.getEntreCalle() != "") {
				listaParametros.add(getParametro("calle1", "String", parametrosDto.getEntreCalle()));
			}
			if (parametrosDto.getyCalle() != "") {
				listaParametros.add(getParametro("calle2", "String", parametrosDto.getyCalle()));
			}
			if (parametrosDto.getNumero() != "") {
				listaParametros.add(getParametro("numero", "String", parametrosDto.getNumero()));
			}
			if (parametrosDto.getLugar() != "") {
				listaParametros.add(getParametro("lugar", "String", parametrosDto.getLugar()));
			}

			listaParametros.add(getParametro("FECHA", "String", simpleDateFormat.format((new Date()))));
			listaParametros.add(getParametro("v_estatus_actual", "Integer", parametrosDto.getEstatusActualRecurso()));
			listaParametros.add(getParametro("uuid_origen", "String",
					parametrosDto.getUuidOrigen() == null ? parametrosDto.getUuid() : parametrosDto.getUuidOrigen()));

			parametrosData.setParam(listaParametros);
			logger.info(new Gson().toJson(parametrosData));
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
	public Mono<String> getRevisionRecurso(FormGetRevisionRecurso parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteGetRevisionRecurso);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureGetRevisionRecurso);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("ID_RECURSO", parametrosDataDto.getIdRecurso()));
			if (parametrosDataDto.getIdRevision() != null) {
				listParametro.add(getParametro("ID_REVISION", parametrosDataDto.getIdRevision()));
			}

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
	public Mono<String> updateRevisionRecurso(FormUpdateRevisionRecurso parametrosDataDto) {

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteUpdateRevisionRecurso);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureUpdateRevisionRecurso);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("PUT");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", parametrosDataDto.getUuid()));

			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));

			listParametro.add(getParametro("observaciones", parametrosDataDto.getObservaciones()));

			if(parametrosDataDto.getFechaInicio() != null) {
			listParametro.add(getParametro("fecha_fin",parametrosDataDto.getFechaInicio()));
			}

			listParametro.add(getParametro("modificado_por", parametrosDataDto.getModificadoPor()));
			if (parametrosDataDto.getIdRevision() != null) {
				listParametro.add(getParametro("id_revision", parametrosDataDto.getIdRevision()));
			}
			listParametro.add(getParametro("v_estatus_actual", "String", parametrosDataDto.getEstatusActualRecurso()));
			listParametro.add(
					getParametro("uuid_origen", parametrosDataDto.getUuidOrigen() == null ? parametrosDataDto.getUuid()
							: parametrosDataDto.getUuidOrigen()));

			parametrosData.setParam(listParametro);
			logger.info(new Gson().toJson(parametrosData));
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

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;

	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;

	}

}
