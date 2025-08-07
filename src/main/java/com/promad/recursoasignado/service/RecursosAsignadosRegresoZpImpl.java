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
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormRegresoZPRecurso;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosRegresoZpImpl implements RecursosAsignadosRegresoZpService {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosRegresoZpImpl.class);

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${nombre.store.procedure.mov_regreso_a_zp}")
	private String mov_regreso_a_zp;
	@Value("${spring.application.name}")
	private String nombreMS;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> entradaEnRegresoZp(FormRegresoZPRecurso dto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(mov_regreso_a_zp);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			if (dto.getDireccionIp() != null) {
				listParametro.add(getParametro("direccion_ip", "String", dto.getDireccionIp()));
			}
			listParametro.add(getParametro("fecha_inicio", "String", simpleDateFormat.format((new Date()))));
			if (dto.getIdEvento() != null) {
				listParametro.add(getParametro("id_evento", "Integer", dto.getIdEvento()));
			}
			listParametro.add(getParametro("id_ins_asignada", "Integer", dto.getIdInstitucionAsignada()));
			listParametro.add(getParametro("id_recurso", "Integer", dto.getIdRecurso()));
			listParametro.add(getParametro("id_sesion", "Integer", dto.getIdSesion()));
			listParametro.add(getParametro("id_usuario", "Integer", dto.getIdUsuario()));
			listParametro.add(getParametro("uuid", "String", dto.getUuid()));
			listParametro.add(getParametro("v_estatus_actual", "Integer", dto.getEstatusActualRecurso()));

			parametrosData.setParam(listParametro);
			logger.info(new Gson().toJson(parametrosData));
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", e.getCause());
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
	public Mono<String> salidaEnRegresoZp(FormRegresoZPRecurso dto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(mov_regreso_a_zp);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("PUT");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			if (dto.getEstatus() != null) {
				listParametro.add(getParametro("estatus", "String", dto.getEstatus()));
			}
			listParametro.add(getParametro("fecha", "String", simpleDateFormat.format((new Date()))));
			if (dto.getIdEvento() != null) {
				listParametro.add(getParametro("id_evento", "Integer", dto.getIdEvento()));
			}
			if (dto.getIdMunicipio() != null) {
				listParametro.add(getParametro("id_municipio", "Integer", dto.getIdMunicipio()));
			}
			listParametro.add(getParametro("id_recurso", "Integer", dto.getIdRecurso()));
			listParametro.add(getParametro("id_usuario", "Integer", dto.getIdUsuario()));
			if (dto.getLatitud() != null) {
				listParametro.add(getParametro("latitud", "String", dto.getLatitud()));
			}
			if (dto.getLongitud() != null) {
				listParametro.add(getParametro("longitud", "String", dto.getLongitud()));
			}
			if (dto.getLugar() != null) {
				listParametro.add(getParametro("lugar", "String", dto.getLugar()));
			}
			listParametro.add(getParametro("observacion", "Integer", dto.getObservacion()));
			listParametro.add(getParametro("uuid", "String", dto.getUuid()));
			listParametro.add(getParametro("v_estatus_actual", "Integer", dto.getEstatusActualRecurso()));

			parametrosData.setParam(listParametro);
			logger.info(new Gson().toJson(parametrosData));
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", e.getCause());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

}
