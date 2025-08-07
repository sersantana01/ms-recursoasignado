package com.promad.recursoasignado.service;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormCerrarEvento;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosCerrarEventoImpl implements RecursosAsignadosCerrarEventoService {

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${liberarantes.paquete}")
	private String nombrePaqueteCerrarEvento;
	@Value("${liberarantes.store.liberarantes}")
	private String nombreStoreProcedureCerrarEvento;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> cerrarEvento(FormCerrarEvento parametrosDataDto) {

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteCerrarEvento);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureCerrarEvento);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			listParametro.add(getParametro("uuid", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));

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

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;

	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;

	}

}
