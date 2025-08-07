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
import com.promad.recursoasignado.dto.ResponseDetalleRecursoEventoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.SalidaRecursoPuntoFijoDTO;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.service.ISalidaRecursoPuntoFijoService;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class SalidaRecursoPuntoFijoServiceImpl implements ISalidaRecursoPuntoFijoService {

	private Logger logger = LoggerFactory.getLogger(SalidaRecursoPuntoFijoServiceImpl.class);

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.store.procedure.mov_punto_fijo}")
	private String mov_punto_fijo;
	@Value("${nombre.store.procedure.mov_en_institucion}")
	private String mov_en_institucion;

	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> liberarRecursoPuntoFijo(SalidaRecursoPuntoFijoDTO dto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(despacho);
			parametrosDataDTO.setNombreStoreProcedure(mov_punto_fijo);
			parametrosDataDTO.setNombreMs(nombreMS);
			parametrosDataDTO.setTipo("PUT");
			List<ParametrosDto> listaParametros = new ArrayList<>();
			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("observacion", "String", dto.getObservaciones()));
			listaParametros.add(getParametro("id_recurso", "Integer", dto.getIdRecurso()));
			if(dto.getFechaInicio() != null) {
			listaParametros.add(getParametro("fecha_fin", "String",dto.getFechaInicio()));
			}
			listaParametros.add(getParametro("direccion_ip", "String", dto.getDireccionIp()));
			listaParametros.add(getParametro("modificado_por", "String", dto.getModificadoPor()));
			listaParametros.add(getParametro("v_estatus_actual", "Integer", dto.getEstatusActualRecurso()));
			listaParametros.add(getParametro("uuid_origen", "Integer",
					dto.getUuidOrigen() == null ? dto.getUuid() : dto.getUuidOrigen()));

			parametrosDataDTO.setParam(listaParametros);
			logger.info(new Gson().toJson(parametrosDataDTO));
			json = clienteWeb.getRequestDataCQ(parametrosDataDTO);
		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", e.getCause());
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
	public Mono<String> movimientoEnInstitucion(SalidaRecursoPuntoFijoDTO dto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(despacho);
			parametrosDataDTO.setNombreStoreProcedure(mov_en_institucion);
			parametrosDataDTO.setNombreMs(nombreMS);
			parametrosDataDTO.setTipo("POST");

			List<ParametrosDto> listaParametros = new ArrayList<>();
			if (dto.getFechaInicio() != null) {
				listaParametros.add(getParametro("fecha_inicio", "String", dto.getFechaInicio()));
			}
			listaParametros.add(getParametro("id_evento", "String", dto.getIdEvento()));
			listaParametros.add(getParametro("id_inst_asignada", "Integer", dto.getIdInstitucionAsignada()));
			listaParametros.add(getParametro("id_recurso", "Integer", dto.getIdRecurso()));
			listaParametros.add(getParametro("id_usuario", "Integer", dto.getIdUsuario()));
			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("v_estatus_actual", "String", dto.getEstatusActualRecurso()));
			if (dto.getDireccionIp() != null) {
				listaParametros.add(getParametro("direccion_ip", "String", dto.getDireccionIp()));
			}
			
			if (dto.getGuidItop() != null)
				listaParametros.add(getParametro("guid_itop", "String", dto.getGuidItop()));

			listaParametros.add(getParametro("uuid_origen", "String",
					dto.getUuidOrigen() == null ? dto.getUuid() : dto.getUuidOrigen()));

			parametrosDataDTO.setParam(listaParametros);
			logger.info("LO QUE SE MANDA"+new Gson().toJson(parametrosDataDTO));
			json = clienteWeb.getRequestDataCQ(parametrosDataDTO);
			logger.info("LO QUE SE RECIBE"+json);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", e.getCause());
		}
		if (json == null) {
			return null;
		} else {

			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> enviaMensajeWS(String mensaje, ResponseMovimientosRecursoDto resp) {

		String json = null;

		logger.info(mensaje);

		try {

			Gson gs = new Gson();
			MensajeWs mensajeWebSocket = gs.fromJson(mensaje, MensajeWs.class);

			if (resp != null) {
				Mensaje m = mensajeWebSocket.getMensaje();
				m.setIdTipoMovimiento(Integer.parseInt(resp.getULTIMO_ESTATUS()));
				m.setIdRecursoAsignado(Integer.parseInt(resp.getID_RECURSO_ASG()));

				mensajeWebSocket.setMensaje(m);
			}

			logger.info("################## MENSAJE A ENVIAR############ ");
			logger.info(gs.toJson(mensajeWebSocket));

			json = this.clienteWeb.enviaMensajeWS(mensajeWebSocket);

			logger.info("########### RESPUESTA WS############");
			logger.info(json);

		} catch (Exception e) {

			e.printStackTrace();

		}

		if (json == null)
			return null;

		return Mono.just(json);

	}

}
