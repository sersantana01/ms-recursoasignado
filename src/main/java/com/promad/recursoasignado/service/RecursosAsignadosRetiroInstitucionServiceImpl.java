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
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormInsertRazonamientoInstitucion;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosRetiroInstitucionServiceImpl implements RecursosAsignadosRetiroInstitucionService {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosRetiroInstitucionServiceImpl.class);

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.paquete.despacho}")
	private String despacho;

	@Value("${nombre.store.procedure.razonamiento_corporacion}")
	private String razonamiento_corporacion;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public ResponseEntity<String> insertRazonamientoInstitucion(FormInsertRazonamientoInstitucion parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
//		String json = null;
		ResponseEntity<String>  responseFinal = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(razonamiento_corporacion);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", "String", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_evento", "int", parametrosDataDto.getIdEvento()));
			listParametro.add(getParametro("descripcion_general", "String", parametrosDataDto.getDescripcionGeneral()));
			listParametro.add(
					getParametro("id_institucion_asignada", "String", parametrosDataDto.getIdInstitucionAsignada()));
			listParametro
					.add(getParametro("id_motivo_despachador", "String", parametrosDataDto.getIdMotivoDespachador()));
			listParametro.add(getParametro("id_tipo_cierre", "String", parametrosDataDto.getIdTipoCierre()));
			listParametro.add(getParametro("parte_informativo", "String", parametrosDataDto.getParteInformativo()));
			listParametro.add(getParametro("creado_por", "String", parametrosDataDto.getCreadoPor()));
			if(parametrosDataDto.getFecha() != null) {
			listParametro.add(getParametro("fecha", "String", parametrosDataDto.getFecha()));
			}
			listParametro.add(getParametro("uuid_cierre", "Integer", parametrosDataDto.getUuidCierre()));

			if (parametrosDataDto.getIdInstitucion() != null)
				listParametro.add(getParametro("id_institucion", "String", parametrosDataDto.getIdInstitucion()));
			
			if (parametrosDataDto.getGuidItop() != null)
				listParametro.add(getParametro("guid_itop", "String", parametrosDataDto.getGuidItop()));

			parametrosData.setParam(listParametro);
//			json = clienteWeb.getRequestDataCQBody(parametrosData);
			logger.info(new Gson().toJson(parametrosData));
			responseFinal = (this.clienteWeb.getResponseEntity(this.clienteWeb.getRequestDataORDSCQ(parametrosData))).block();
			
			logger.info(new Gson().toJson(responseFinal.getBody()));
			return responseFinal;

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");
		}

//		if (json == null) {
//			return null;
//		} else {
//			return Mono.just(json);
//		}

	}

	@Override
	public Mono<String> getResumenRazonamientosRecursos(FormInsertRazonamientoInstitucion parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(razonamiento_corporacion);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", "String", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_evento", "String", parametrosDataDto.getIdEvento()));
			listParametro.add(
					getParametro("id_institucion_asignada", "String", parametrosDataDto.getIdInstitucionAsignada()));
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

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;

	}

}
