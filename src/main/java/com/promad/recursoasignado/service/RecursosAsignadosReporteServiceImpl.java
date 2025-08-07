package com.promad.recursoasignado.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
import com.promad.recursoasignado.form.FormInsertReporteRecurso;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosReporteServiceImpl implements RecursosAsignadosReporteService {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosReporteServiceImpl.class);

	@Value("${reporterecurso.paquete}")
	private String paqueteReporte;

	@Value("${reporterecurso.store.insertreporte}")
	private String storeInsertReporte;

	@Value("${spring.application.name}")
	private String nombreMS;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> insertReporteRecurso(FormInsertReporteRecurso parametrosDataDto) {
		String json = null;
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		String fecha = format.format(new Date().getTime());
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(paqueteReporte);
			parametrosData.setNombreStoreProcedure(storeInsertReporte);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_usuario", parametrosDataDto.getCreadoPor())); 
			listParametro.add(getParametro("observaciones", parametrosDataDto.getObservacionesReporte())); 
			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));

			if (parametrosDataDto.getTiempoTranscurrido() != null) {
				listParametro.add(getParametro("tiempo_transcurrido", parametrosDataDto.getTiempoTranscurrido()));
			}

			parametrosData.setParam(listParametro);
			Gson gs = new Gson();
			logger.info(gs.toJson(parametrosData));
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {
			e.printStackTrace();
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");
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

}
