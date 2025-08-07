package com.promad.recursoasignado.service;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.Items;
import com.promad.recursoasignado.dto.JsonRespEventoFolioDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoEventoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.UnidadAtencionDTO;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormGetEstatusRecurso;
import com.promad.recursoasignado.form.FormUpdateLlegadaInstitucion;
import com.promad.recursoasignado.form.FormUpdateLlegadaRecAsignado;
import com.promad.recursoasignado.form.FormUpdateSiguienteEstatusRecursoAsignado;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosAccionesServiceImpl implements RecursosAsignadosAccionesService {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosAccionesServiceImpl.class);

	@Value("${recurso.estatus.INHABILITADA_TEMPORALMENTE}")
	private String paramInhabilitada;
	@Value("${recurso.estatus.EN_REVISION}")
	private String paramEnRevision;
	@Value("${recurso.estatus.EN_INSTITUCION}")
	private String paramEnInstitucion;
	@Value("${recurso.estatus.EN_PUNTO_FIJO}")
	private String paramEnPuntoFijo;
	@Value("${recurso.estatus.TRASLADO_PERSONAS}")
	private String paramTrasladandoPersonas;
	@Value("${recurso.estatus.LIBRE_O_DISPONIBLE}")
	private String paramLibreDisponible;
	@Value("${recurso.estatus.DE_REGRESO_A_ZP}")
	private String paramRegresoZp;
	@Value("${recurso.estatus.TRANSFERENCIA_PERSONAS}")
	private String paramTransferenciaPersonas;
	@Value("${recurso.estatus.ATENDIENDO_EVENTO}")
	private String paramAtendiendoEvento;
	@Value("${recurso.estatus.CAMINO_EVENTO}")
	private String paramCaminoEvento;

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${llegadarecasignado.paquete}")
	private String nombrePaqueteLlegadaRec;
	@Value("${llegadarecasignado.store.llegadarecasignado}")
	private String nombreStoreProcedureLlegadaRecAsignado;

	@Value("${retirorecasignado.paquete}")
	private String nombrePaqueteRetiroRec;
	@Value("${retirorecasignado.store.retirorecasignado}")
	private String nombreStoreProcedureRetiroRecAsignado;

	@Value("${ultimoestatusrecurso.paquete}")
	private String nombrePaqueteUltimoEstatusRec;
	@Value("${ultimoestatusrecurso.store.ultimoestatusrecurso}")
	private String nombreStoreProcedureUltimoEstatusRec;

	@Value("${llegadainstitucion.paquete}")
	private String nombrePaqueteLlegadaInstitucion;
	@Value("${llegadainstitucion.store.llegadainstitucion}")
	private String nombreStoreProcedureLlegadaInstitucion;

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;

	@Value("${nombre.paquete.telefonista}")
	private String telefonista;
	@Value("${nombre.store.procedure.ultima_sesion}")
	private String ultima_sesion;
	
	@Value("${url.cad.estatusunidad}")
	private String cadEstatusUnidadUrl;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public ResponseEntity<String>  llegaRecursoEvento(FormUpdateLlegadaRecAsignado parametrosDataDto) {

		String json = null;

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));


		 ResponseEntity<String>  responseFinal = null;
		
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteLlegadaRec);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureLlegadaRecAsignado);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", parametrosDataDto.getUuid()));

			if (parametrosDataDto.getEstatusActualRecurso() != null)
				listParametro.add(getParametro("v_estatus_actual", parametrosDataDto.getEstatusActualRecurso()));

			if (parametrosDataDto.getIdInstAsignada() != null)
				listParametro.add(getParametro("id_inst_asignada", parametrosDataDto.getIdInstAsignada()));

			if (parametrosDataDto.getIdRecurso() != null)
				listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));

			if (parametrosDataDto.getFechaInicio() != null)
				listParametro.add(getParametro("fecha_inicio", parametrosDataDto.getFechaInicio()));

			if (parametrosDataDto.getIdUsuario() != null)
				listParametro.add(getParametro("id_usuario", parametrosDataDto.getIdUsuario()));

			if (parametrosDataDto.getIdEvento() != null)
				listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));

			if (parametrosDataDto.getIp() != null)
				listParametro.add(getParametro("direccion_ip", parametrosDataDto.getIp()));
			
			if (parametrosDataDto.getGuidItop() != null)
				listParametro.add(getParametro("guid_itop", parametrosDataDto.getGuidItop()));

			listParametro.add(
					getParametro("uuid_origen", parametrosDataDto.getUuidOrigen() == null ? parametrosDataDto.getUuid()
							: parametrosDataDto.getUuidOrigen()));

			parametrosData.setParam(listParametro);
			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
			responseFinal = (this.clienteWeb.getResponseEntity(this.clienteWeb.getRequestDataORDSCQ(parametrosData))).block();
		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", "004");

		}
 

			return  (responseFinal); 
	}

	@Override
	public Mono<String> getUltimoEstatusRecurso(FormGetEstatusRecurso parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteUltimoEstatusRec);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureUltimoEstatusRec);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));

			listParametro.add(getParametro("ID_RECURSO", parametrosDataDto.getIdRecurso()));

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
	public Mono<String> llegadaAInstitucion(FormUpdateLlegadaInstitucion parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteLlegadaInstitucion);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureLlegadaInstitucion);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("PUT");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro
					.add(getParametro("cantidad_personas_entrega", parametrosDataDto.getNumeroPersonasEntregadas()));
			listParametro
					.add(getParametro("id_detenido_lesionado_inst", parametrosDataDto.getIdDetenidoLesionadoInst()));
			listParametro.add(getParametro("modificado_por", parametrosDataDto.getModificadoPor()));
			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataCQ(parametrosData);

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
	public Mono<String> setEstatusSiguiente(FormUpdateSiguienteEstatusRecursoAsignado parametrosDataDto) {

		String estadoActualRecurso = parametrosDataDto.getTipoMovimientoActualTexto();
		String siguienteEstatusRecurso = "";

		if (estadoActualRecurso.equals(paramAtendiendoEvento)) {// READY
			siguienteEstatusRecurso = paramLibreDisponible;
		}
		if (estadoActualRecurso.equals(paramCaminoEvento)) {// READY
			siguienteEstatusRecurso = paramAtendiendoEvento;
		}
		if (estadoActualRecurso.equals(paramEnInstitucion)) {// READY
			siguienteEstatusRecurso = paramLibreDisponible;
		}
		if (estadoActualRecurso.equals(paramEnPuntoFijo)) {// READY
			siguienteEstatusRecurso = paramLibreDisponible;
		}
		if (estadoActualRecurso.equals(paramEnRevision)) {////// ???

		}
		if (estadoActualRecurso.equals(paramInhabilitada)) {
			siguienteEstatusRecurso = paramLibreDisponible;
		}
		if (estadoActualRecurso.equals(paramLibreDisponible)) {

			if (parametrosDataDto.getIdInstitucionAsignada() != null) {
				siguienteEstatusRecurso = paramCaminoEvento;
			}
		}
		if (estadoActualRecurso.equals(paramRegresoZp)) { // READY
			siguienteEstatusRecurso = paramLibreDisponible;
		}
		if (estadoActualRecurso.equals(paramTransferenciaPersonas)) {// ????????

		}
		if (estadoActualRecurso.equals(paramTrasladandoPersonas)) {// READY
			siguienteEstatusRecurso = paramEnInstitucion;
		}

		return Mono.just("{ \"siguiente\" : \"" + siguienteEstatusRecurso + "\" }");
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
	
	@Override
	public Mono<String> insertaLogTemporales(String idUsuario, String request, String response, String uuidOrigen,
			String idTipoLog, String url) {
		String json = null;

		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete("integracion");
			parametrosDataDTO.setNombreStoreProcedure("cad_log");
			parametrosDataDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("id_tipo_log",  idTipoLog));
			if (idUsuario != null)
				listaParametros.add(getParametro("id_usuario",   idUsuario));
			if (uuidOrigen != null)
				listaParametros.add(getParametro("uuid_origen",  uuidOrigen));
			if (request != null)
				listaParametros.add(getParametro("request",   request));
			if (response != null)
				listaParametros.add(getParametro("response", response));
			if (url != null)
				listaParametros.add(getParametro("url",  url));

			parametrosDataDTO.setParam(listaParametros);

			json = clienteWeb.getRequestDataCQ(parametrosDataDTO);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return Mono.just(json);
	}

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;
	}

}
