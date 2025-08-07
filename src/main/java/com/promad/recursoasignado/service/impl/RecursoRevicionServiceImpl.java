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

import com.promad.recursoasignado.annotations.BaseService;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.RecursoRevisionDTO;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormGetRecursoInfo;
import com.promad.recursoasignado.service.IRecursoRevisionService;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursoRevicionServiceImpl extends BaseService implements IRecursoRevisionService {

	private Logger logger = LoggerFactory.getLogger(RecursoRevicionServiceImpl.class);

	@Value("${nombre.paquete.despacho}")
	private String catalogo;

	@Value("${nombre.store.procedure.crear_revision}")
	private String crear_revision;

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.paquete.tactico}")
	private String tactico;

	@Value("${nombre.store.procedure.detalle_revision}")
	private String detalle_revision;

	@Value("${nombre.store.procedure.datos_recurso}")
	private String datos_recurso;
	@Value("${recursoasignado.paquete}")
	private String despacho;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> insertarRecursoRevision(RecursoRevisionDTO dto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(catalogo);
			parametrosData.setNombreStoreProcedure(crear_revision);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("calle", "String", dto.getCalle()));
			listaParametros.add(getParametro("calle1", "String", dto.getCalle1()));
			listaParametros.add(getParametro("calle2", "String", dto.getCalle2()));
			if (dto.getFechaInicio() != null) {
				listaParametros.add(getParametro("fecha", "String", dto.getFechaInicio()));
			}
			listaParametros.add(getParametro("numero", "int", dto.getNumero()));
			listaParametros.add(getParametro("id_colonia", "Integer", dto.getIdColonia()));
			listaParametros.add(getParametro("id_motivo_revision", "Integer", dto.getIdMotivoRevision()));
			listaParametros.add(getParametro("id_municipio", "Integer", dto.getIdMunicipio()));
			listaParametros.add(getParametro("id_recurso", "Integer", dto.getIdRecurso()));
			listaParametros.add(getParametro("lugar", "String", dto.getLugar()));
			listaParametros.add(getParametro("observacion", "String", dto.getObservacion()));
			listaParametros.add(getParametro("creado_por", "Integer", dto.getCreadoPor()));
			listaParametros.add(getParametro("uuid_origen", "Integer",
					dto.getUuidOrigen() == null ? dto.getUuid() : dto.getUuidOrigen()));

			parametrosData.setParam(listaParametros);
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", "004");

		}

		if (json == null) {
			return null;
		} else {
			logger.info("json: " + json);
			return Mono.just(json);
		}

	}

	@Override
	public Mono<String> asociarRecursoRevision(RecursoRevisionDTO dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(tactico);
			parametrosData.setNombreStoreProcedure(detalle_revision);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			if (dto.getIdObjetoInvolucrado() != null) {
				listaParametros.add(getParametro("id_objeto_involucrado", "Integer", dto.getIdObjetoInvolucrado()));
			}
			if (dto.getIdPersonaInvolucrada() != null) {
				listaParametros.add(getParametro("id_persona_involucrada", "Integer", dto.getIdPersonaInvolucrada()));
			}
			if (dto.getIdRecursoAsignado() != null) {
				listaParametros.add(getParametro("id_recurso_asignado", "Integer", dto.getIdRecursoAsignado()));
			}
			if (dto.getIdVehiculoInvolucrado() != null) {
				listaParametros.add(getParametro("id_vehiculo_involucrado", "String", dto.getIdVehiculoInvolucrado()));
			}
			if (dto.getCreadoPor() != null) {
				listaParametros.add(getParametro("creado_por", "Integer", dto.getCreadoPor()));
			}

			if (dto.getUuid() != null) {
				listaParametros.add(getParametro("uuid", "Integer", dto.getUuid()));
			}

			parametrosData.setParam(listaParametros);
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
	public Mono<String> getInfoRecurso(FormGetRecursoInfo dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(datos_recurso);
			parametrosData.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();

			listaParametros.add(getParametro("clave_recurso", "Integer", dto.getClaveRecurso()));
			listaParametros.add(getParametro("uuid", "Integer", dto.getUuid()));

			parametrosData.setParam(listaParametros);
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

}
