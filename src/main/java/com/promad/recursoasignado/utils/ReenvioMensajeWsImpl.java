package com.promad.recursoasignado.utils;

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
import com.promad.recursoasignado.form.FormActualizaBitacoraDTO;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class ReenvioMensajeWsImpl implements ReenvioMensajeWsService {

	private Logger logger = LoggerFactory.getLogger(ReenvioMensajeWsImpl.class);

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.paquete.telefonista}")
	private String telefonista;

	@Value("${nombre.store.procedure.bitacora_evento}")
	private String bitacoraEvento;

	@Autowired
	ClienteWeb clienteWeb;

	 


	@Override
	public String insertaMensajeWs(InsertMensajeWsDto params) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete("");
			parametrosData.setNombreStoreProcedure("");
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("mensaje", params.getMensajeWs()));
			listParametro.add(getParametro("canal", params.getCanal()));
			//listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);
			return json;
		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");
		}
	}


	@Override
	public String getMensajeWs(GetMensajeWsDto params) {
		
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete("");
			parametrosData.setNombreStoreProcedure("");
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("id_mensaje", params.getIdMensajeWS()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);
			return json;
		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");
		}
		/*
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		} */
	}
	
	

	private ParametrosDto getParametro(String nombreParametro, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;
	}

	
 

}
