package com.promad.recursoasignado.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.EntradaSalidaInstitucionesDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.service.IEntradaSalidaInstitucionesService;
import com.promad.recursoasignado.service.IInterOperabilidadService;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class EntradaSalidaInstitucionesServiceImpl implements IEntradaSalidaInstitucionesService {

	private Logger logger = LoggerFactory.getLogger(EntradaSalidaInstitucionesServiceImpl.class);

	@Autowired
	ClienteWeb clienteWeb;

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${spring.application.name}")
	private String nombreMS;
	@Value("${nombre.store.procedure.entrada_salida_institucion}")
	private String entrada_salida_institucion;

	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;

	@Override
	public Mono<String> obtenerEntradaSalidaInstituciones(EntradaSalidaInstitucionesDTO dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(entrada_salida_institucion);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "Integer", dto.getUuid()));
			listaParametros.add(getParametro("id_evento", "Integer", dto.getIdEvento()));
			listaParametros.add(getParametro("id_recurso", "Integer", dto.getIdRecurso()));
			listaParametros.add(getParametro("id_institucion_destino", "Integer", dto.getIdInstitucion()));
			parametrosData.setParam(listaParametros);
			Gson gs = new Gson();
			logger.info("Lo que se le envia al cliente..: " + gs.toJson(parametrosData));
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
	public Mono<String> actualizarEntradaSalidaInstituciones(EntradaSalidaInstitucionesDTO dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(entrada_salida_institucion);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("PUT");

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "Integer", dto.getUuid()));
			listaParametros.add(getParametro("id_institucion_entregado", "Integer", dto.getIdInstitucionEntregado()));
			listaParametros.add(getParametro("id_institucion_destino", "Integer", dto.getIdInstitucionDestino()));
			listaParametros.add(getParametro("id", "Integer", dto.getIdDetenidoLesionado()));
			listaParametros.add(getParametro("id_tipo", "String", dto.getTipo()));
			listaParametros.add(getParametro("modificado_por", "Integer", dto.getModificadoPor()));
			listaParametros.add(getParametro("observaciones", "String", dto.getObservaciones()));
			listaParametros.add(getParametro("institucion", "String", dto.getIdInstitucion()));
			if(dto.getDerechohabiente() == false) {
				listaParametros.add(getParametro("derechohabiente", "String", "FALSE"));
			}else if(dto.getDerechohabiente() == true) {
				listaParametros.add(getParametro("derechohabiente", "String", "TRUE"));
			}
			listaParametros.add(getParametro("edad", "String", dto.getEdad()));
			listaParametros.add(getParametro("domicilio", "String", dto.getDomicilio()));
			listaParametros.add(getParametro("id_tipo_lesionado", "String", dto.getIdTipoLesionado()));
			listaParametros.add(getParametro("id_rol_persona_inv", "String", dto.getIdRolPersonaInv()));

			listaParametros.add(getParametro("recibido", "Integer", dto.getRecibido()));
			listaParametros.add(getParametro("nombre", "Integer", dto.getNombre()));
			listaParametros.add(getParametro("sexo", "Integer", dto.getSexo()));
			listaParametros.add(getParametro("id_estatus", "String", dto.getIdEstatus()));
			if(dto.getFechaInicio() != null) {
			listaParametros.add(getParametro("fecha_inicio_movimiento", "String", dto.getFechaInicio()));
			}
			if(dto.getGuidItop() != null)
				listaParametros.add(getParametro("guid_itop", "String", dto.getGuidItop()));

			parametrosData.setParam(listaParametros);
			
			json = clienteWeb.getRequestDataCQBody(parametrosData);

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
	public Mono<String> actualizarRecursoEstatusTraslados(EntradaSalidaInstitucionesDTO dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(entrada_salida_institucion);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();

			listaParametros.add(getParametro("uuid", "Integer", dto.getUuid()));
			listaParametros.add(getParametro("id_evento", "Integer", dto.getIdEvento()));
			listaParametros.add(getParametro("id_recurso", "Integer", dto.getIdRecurso()));
			listaParametros.add(getParametro("modificado_por", "Integer", dto.getModificadoPor()));
			listaParametros.add(getParametro("uuid_origen", "Integer",
					dto.getUuidOrigen() == null ? dto.getUuid() : dto.getUuidOrigen()));
			if(dto.getFechaInicio() != null) {
				listaParametros.add(getParametro("fecha_inicio_movimiento","String", dto.getFechaInicio()));
			}
			if(dto.getGuidItop() != null)
				listaParametros.add(getParametro("guid_itop","String", dto.getGuidItop()));

			parametrosData.setParam(listaParametros);
			Gson gs = new Gson();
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

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;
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
