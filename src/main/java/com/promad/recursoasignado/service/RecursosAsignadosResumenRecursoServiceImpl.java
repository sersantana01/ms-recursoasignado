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
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormResumenRecurso;
import com.promad.recursoasignado.utils.TimeConverter;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosResumenRecursoServiceImpl implements RecursosAsignadosResumenRecursoService {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosResumenRecursoServiceImpl.class);

	@Value("${resumenrecurso.paquete}")
	private String paqueteResumen;

	@Value("${resumenrecurso.store.allestatus}")
	private String storeAllEstatus;
	@Value("${resumenrecurso.store.allzp}")
	private String storeAllZp;
	@Value("${resumenrecurso.store.allreportes}")
	private String storeAllReportes;
	@Value("${resumenrecurso.store.alleventos}")
	private String storeAllEventos;
	@Value("${resumenrecurso.store.allelementos}")
	private String storeAllElementos;
	@Value("${nombre.paquete.despacho}")
	private String paqueteDespacho;

	@Value("${nombre.store.procedure.historial_recurso}")
	private String historialRecurso;

	@Value("${spring.application.name}")
	private String nombreMS;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> getAllEstatus(FormResumenRecurso parametrosDataDto) {
		String pattern = "dd/MM/yyyy";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(paqueteResumen);
			parametrosData.setNombreStoreProcedure(storeAllEstatus);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");
			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", "int", parametrosDataDto.getUuid()));

			listParametro.add(getParametro("ID_RECURSO", "int", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("FECHA_FIN",
					simpleDateFormat.format((new Date(Long.parseLong(parametrosDataDto.getFechaConsulta()))))));

			if (parametrosDataDto.getRangoDias() != null) {
				listParametro.add(getParametro("rango_dias", "int", parametrosDataDto.getRangoDias()));
			} else {
				listParametro.add(getParametro("rango_dias", "30"));
			}
			parametrosData.setParam(listParametro);
			Gson gs = new Gson();
			logger.info(gs.toJson(parametrosData));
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
	public Mono<String> getAllZp(FormResumenRecurso parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(paqueteResumen);
			parametrosData.setNombreStoreProcedure(storeAllZp);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", "int", parametrosDataDto.getUuid()));

			listParametro.add(getParametro("ID_RECURSO", "int", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("FECHA",
					simpleDateFormat.format((new Date(Long.parseLong(parametrosDataDto.getFechaConsulta()))))));

			if (parametrosDataDto.getRangoDias() != null) {
				listParametro.add(getParametro("DIAS", "int", parametrosDataDto.getRangoDias()));
			} else {
				listParametro.add(getParametro("DIAS", "30"));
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
	public Mono<String> getAllReportes(FormResumenRecurso parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(paqueteResumen);
			parametrosData.setNombreStoreProcedure(storeAllReportes);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", "int", parametrosDataDto.getUuid()));

			listParametro.add(getParametro("ID_RECURSO", "int", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("FECHA",
					simpleDateFormat.format((new Date(Long.parseLong(parametrosDataDto.getFechaConsulta()))))));

			if (parametrosDataDto.getRangoDias() != null) {
				listParametro.add(getParametro("DIAS", "int", parametrosDataDto.getRangoDias()));
			} else {
				listParametro.add(getParametro("DIAS", "30"));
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
	public Mono<String> getAllElementos(FormResumenRecurso parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(paqueteResumen);
			parametrosData.setNombreStoreProcedure(storeAllElementos);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", "int", parametrosDataDto.getUuid()));

			listParametro.add(getParametro("ID_RECURSO", "int", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("FECHA",
					simpleDateFormat.format((new Date(Long.parseLong(parametrosDataDto.getFechaConsulta()))))));

			if (parametrosDataDto.getRangoDias() != null) {
				listParametro.add(getParametro("DIAS", "int", parametrosDataDto.getRangoDias()));
			} else {
				listParametro.add(getParametro("DIAS", "30"));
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
	public Mono<String> getAllEventos(FormResumenRecurso parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(paqueteResumen);
			parametrosData.setNombreStoreProcedure(storeAllEventos);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", "int", parametrosDataDto.getUuid()));

			listParametro.add(getParametro("ID_RECURSO", "int", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("FECHA",
					simpleDateFormat.format((new Date(Long.parseLong(parametrosDataDto.getFechaConsulta()))))));

			if (parametrosDataDto.getRangoDias() != null) {
				listParametro.add(getParametro("DIAS", "int", parametrosDataDto.getRangoDias()));
			} else {
				listParametro.add(getParametro("DIAS", "30"));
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
	public Mono<String> getBitacoraRecurso(FormResumenRecurso parametrosDataDto) {
		String pattern = "dd/MM/yyyy";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(paqueteDespacho);
			parametrosData.setNombreStoreProcedure(historialRecurso);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", "int", parametrosDataDto.getUuid()));

			listParametro.add(getParametro("id_recurso", "int", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("fecha_fin", "String", simpleDateFormat.format((new Date()))));

			if (parametrosDataDto.getRangoDias() != null) {
				listParametro.add(getParametro("rango_dias", "int", parametrosDataDto.getRangoDias()));
			} else {
				listParametro.add(getParametro("rango_dias", "int", "30"));
			}

			if (parametrosDataDto.getIdEvento() != null) {
				listParametro.add(getParametro("id_evento", "int", parametrosDataDto.getIdEvento()));

			}

			parametrosData.setParam(listParametro);
			Gson gs = new Gson();
			logger.info(gs.toJson(parametrosData));

			json = clienteWeb.getRequestDataQ(parametrosData);

			logger.info(json);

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

	@Override
	public Mono<String> getDetalleMovimiento(FormResumenRecurso parametrosDataDto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(paqueteDespacho);
			parametrosData.setNombreStoreProcedure(historialRecurso);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", "int", parametrosDataDto.getUuid()));

			listParametro.add(getParametro("id_recurso", "int", parametrosDataDto.getIdRecurso()));

			listParametro.add(getParametro("id_evento", "int", parametrosDataDto.getIdEvento()));

			parametrosData.setParam(listParametro);
			Gson gs = new Gson();
			logger.info(gs.toJson(parametrosData));
			json = clienteWeb.getRequestDataQ(parametrosData);

			JsonObject jsonObject = new JsonParser().parse(json).getAsJsonObject();
			JsonArray movimientosr = jsonObject.get("movimientosr").getAsJsonArray();
			JsonArray newMovimientos = new JsonArray();

			for (JsonElement movimiento : movimientosr) {
				JsonObject element = movimiento.getAsJsonObject();
				String tiempoStr = TimeConverter.segundosAHoras(element.get("tiempo").getAsDouble());
				element.remove("tiempo");
				element.addProperty("tiempo", tiempoStr);
				newMovimientos.add(element.getAsJsonObject());
			}

			jsonObject.remove("movimientosr");
			jsonObject.add("movimientosr", newMovimientos);
			json = jsonObject.toString();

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

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;

	}

}
