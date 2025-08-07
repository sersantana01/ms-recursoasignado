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
import com.promad.recursoasignado.dto.NotificacionEstatusUnidadSiga;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ResponseAntesDeLiberarDTO;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoDTO;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoEventoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeLiberarRecursoAntesERE;
import com.promad.recursoasignado.dto.ws.MensajeLiberarRecursoAntesMR;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.dto.ws.MensajeWsLiberarRecursoAntesERE;
import com.promad.recursoasignado.dto.ws.MensajeWsLiberarRecursoAntesMR;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormLiberarRecursoAntes;
import com.promad.recursoasignado.service.impl.EntradaSalidaInstitucionesServiceImpl;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosLiberarAntesImpl implements RecursosAsignadosLiberarAntesService {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosLiberarAntesImpl.class);

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${nombre.store.procedure.mov_liberar_unidad}")
	private String liberarUnidad;

	@Value("${nombre.store.procedure.detalle_recurso}")
	private String detalleRecurso;
	
	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> liberarRecursoAntes(FormLiberarRecursoAntes parametrosDataDto) {

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(liberarUnidad);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			listParametro.add(getParametro("uuid", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));
			listParametro.add(getParametro("id_tipo_cierre", parametrosDataDto.getIdTipoCierre()));
			listParametro.add(getParametro("creado_por", parametrosDataDto.getCreadoPor()));
			listParametro.add(getParametro("observacion", parametrosDataDto.getObservaciones()));
			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso().toString()));
			listParametro.add(getParametro("direccion_ip", parametrosDataDto.getDireccionIp()));
			if (parametrosDataDto.getFechaInicio() != null) {
				listParametro.add(getParametro("fecha", parametrosDataDto.getFechaInicio()));
			}
			listParametro.add(getParametro("v_estatus_actual", "Integer", parametrosDataDto.getEstatusActualRecurso()));
			listParametro.add(
					getParametro("uuid_origen", parametrosDataDto.getUuidOrigen() == null ? parametrosDataDto.getUuid()
							: parametrosDataDto.getUuidOrigen()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataCQ(parametrosData);
			
			
			notificarSigaEstusUnidad(parametrosDataDto.getUuid(),parametrosDataDto.getIdRecurso().toString(),parametrosDataDto.getIdEvento()  ) ;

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
	public Mono<String> enviaMensajeWSERE(String mensaje, ResponseAntesDeLiberarDTO resp) {

		String json = null;
		logger.info("###############MENSAJE ESTATUS-RECURSO-EVENTO################" + mensaje);

		try {

			Gson gs = new Gson();
			MensajeWsLiberarRecursoAntesERE mensajeWebSocket = gs.fromJson(mensaje,
					MensajeWsLiberarRecursoAntesERE.class);

			if (resp != null) {
				MensajeLiberarRecursoAntesERE m = mensajeWebSocket.getMensaje();
				m.setEstatus(resp.getULTIMO_ESTATUS());
				mensajeWebSocket.setMensaje(m);
			}

			logger.info("################## MENSAJE A ENVIAR############ ");
			logger.info(gs.toJson(mensajeWebSocket));

			json = this.clienteWeb.enviaMensajeLiberarAntesWS(mensajeWebSocket);

			logger.info("########### RESPUESTA WS############");
			logger.info(json);

		} catch (Exception e) {
			e.printStackTrace();
		}

		if (json == null)
			return null;

		return Mono.just(json);

	}

	@Override
	public Mono<String> enviaMensajeWSMR(String mensaje, ResponseAntesDeLiberarDTO resp) {

		String json = null;
		logger.info("###############MENSAJE MOVIMIENTO-RECURSO################" + mensaje);

		try {

			Gson gs = new Gson();
			MensajeWsLiberarRecursoAntesMR mensajeWebSocket = gs.fromJson(mensaje,
					MensajeWsLiberarRecursoAntesMR.class);

			if (resp != null) {
				MensajeLiberarRecursoAntesMR m = mensajeWebSocket.getMensaje();
				m.setIdRecursoAsignado(resp.getID_RECURSO_ASG());
				mensajeWebSocket.setMensaje(m);
			}

			logger.info("################## MENSAJE A ENVIAR############ ");
			logger.info(gs.toJson(mensajeWebSocket));

			json = this.clienteWeb.enviaMensajeLiberarAntesWSMR(mensajeWebSocket);

			logger.info("########### RESPUESTA WS############");
			logger.info(json);

		} catch (Exception e) {
			e.printStackTrace();
		}

		if (json == null)
			return null;

		return Mono.just(json);

	}

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;

	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;

	}
	 private void notificarSigaEstusUnidad(String uudi, String idRecurso , String idEvento  ) {
	    	try {
	    		
	    		
	    		ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
				parametrosDataDTO.setNombrePaquete(despacho);
				parametrosDataDTO.setNombreStoreProcedure(detalle_recurso_evento);
				parametrosDataDTO.setNombreMs(nombreMS);
				List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
				listaParametros.add(getParametro("uuid", uudi));

				if (idRecurso!= null) {
					listaParametros.add(getParametro("id_evento",idEvento ));
				}
				if (idRecurso != null) {
					listaParametros.add(getParametro("id_recurso", idRecurso));
				}

				parametrosDataDTO.setParam(listaParametros);
				String jsonRespDetalleRecuEvento = clienteWeb.getRequestDataQ(parametrosDataDTO);

				ResponseDetalleRecursoEventoDTO respDetalleEventoDTO = new Gson()
						.fromJson(jsonRespDetalleRecuEvento, ResponseDetalleRecursoEventoDTO.class);

				String nombreRecurso=respDetalleEventoDTO.getRecurso().get(0).getNombre_recurso();
				String nombreTipoRecurso=respDetalleEventoDTO.getRecurso().get(0).getId_tipo_recurso()+"";
	    		
	    		NotificacionEstatusUnidadSiga notificacionEstatusUnidadSiga = new NotificacionEstatusUnidadSiga
						(uudi, 
						 idRecurso, 
						 nombreRecurso, 
						 "PICKUP", 
						 nombreTipoRecurso,
						 "RECURSO DISPONIBLE");
	    		
	    		//gger.info("PARA NOTIF PUSH Estaus EN SIGA : "+new Gson().toJson(notificacionEstatusUnidadSiga));
	    		clienteWeb.notificarSigaEstatusUnidad (notificacionEstatusUnidadSiga);
				
			}catch(Exception e) {
				
			}

	    }

}
