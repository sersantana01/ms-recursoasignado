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
import com.promad.recursoasignado.dto.ContadorEventoDto;
import com.promad.recursoasignado.dto.ContadorInstitucionDto;
import com.promad.recursoasignado.dto.EstatusEventoDto;
import com.promad.recursoasignado.dto.EstatusEventoIntitucionDto;
import com.promad.recursoasignado.dto.JsonResponseIncidenteNoAtendidoDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.RecursoIncidenteNoAtendidoDTO;
import com.promad.recursoasignado.dto.ResponseContadoresEventosDto;
import com.promad.recursoasignado.dto.ResponseListasContadoresEventosDto;
import com.promad.recursoasignado.dto.RespuestaLlamadaDeRondaDTO;
import com.promad.recursoasignado.dto.RespuestaSaveEventoZpsDTO;
import com.promad.recursoasignado.dto.ws.MensajeCancelaEvento;
import com.promad.recursoasignado.dto.ws.MensajeSaveEventoceoWs;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormActualizaSiga;
import com.promad.recursoasignado.service.IRegistroDeIncidenteNoAtendidosService;
import com.promad.recursoasignado.service.InterOperabilidadService;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")

public class RecursoIncidenteNoAsigandoServiceImpl implements IRegistroDeIncidenteNoAtendidosService {

	private Logger logger = LoggerFactory.getLogger(RecursoIncidenteNoAsigandoServiceImpl.class);

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${nombre.paquete.catalogo}")
	private String catalogo;

	@Value("${spring.application.name}")
	private String nombreMS;
	@Value("${nombre.store.procedure.cancelar_evento}")
	private String cancelar_evento;
	@Value("${nombre.paquete.telefonista}")
	private String telefonista;

	@Value("${nombre.store.procedure.evento_zp}")
	private String evento_zp;
	@Value("${nombre.store.procedure.cat_motivo_cancelacion_evento}")
	private String cat_motivo_cancelacion_evento;
	@Value("${nombre.store.procedure.contador_eventos_activos}")
	private String contador_eventos_activos;
	@Value("${nombre.store.procedure.contador_evento_estatus}")
	private String contador_evento_estatus;

	@Value("${nombre.store.procedure.contadores_evento}")
	private String contadores_evento;

	@Value("${url.micro.mensajeria}")
	private String mensajeriaUrl;

	@Value("${url.micro.mensajeria.cancelasiga}")
	private String cancelaSiga;

	@Autowired
	private InterOperabilidadService interOperabilidadService;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> actualizarRecursoIncidenteNoAtendido(RecursoIncidenteNoAtendidoDTO dto) {

		String json = null;
		Gson gson = new Gson();

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(cancelar_evento);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("PUT");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", "Integer", dto.getUuid()));
			listParametro.add(getParametro("id_evento", "Int", dto.getIdEvento()));
			listParametro.add(getParametro("modificado_por", "Int", dto.getModificadoPor()));
			listParametro.add(getParametro("desc_cierre_no_atendida", "String", dto.getDescripcionCierreNoAtendida()));
			listParametro.add(getParametro("id_cierre_no_atendida", "Int", dto.getIdCierreNoAtendida()));
			listParametro.add(getParametro("id_institucion", "Int", dto.getIdInstitucion()));
			listParametro.add(getParametro("uuid_cierre", "Int", dto.getUuidCierre()));
			if (dto.getGuidItop() != null)
				listParametro.add(getParametro("guid_itop", "String", dto.getGuidItop()));

			parametrosData.setParam(listParametro);
			logger.info(gson.toJson(parametrosData));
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
	public Mono<String> obtenerZpsInst(Integer uuid, Integer idEvento) {

		String JsonZp = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setNombrePaquete(telefonista);
			parametrosData.setNombreStoreProcedure(evento_zp);
			List<ParametrosDto> listParametro = new ArrayList<>();
			listParametro.add(getParametro("uuid", "String", uuid.toString()));
			listParametro.add(getParametro("id_evento", "String", idEvento.toString()));
			parametrosData.setParam(listParametro);
			
			
			logger.info("LO QUE MANDA A EVENTO ZP"+ new Gson().toJson(parametrosData));

			JsonZp = clienteWeb.getRequestDataQBody(parametrosData);
			
			logger.info("LO QUE RECIBE A EVENTO ZP"+ new Gson().toJson(parametrosData));

		} catch (Exception e) {
			e.printStackTrace();
		}

		if (JsonZp == null) {
			return null;
		} else {
			return Mono.just(JsonZp);
		}

	}

	@Override
	public Mono<String> obtenerIncidente(RecursoIncidenteNoAtendidoDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(cancelar_evento);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", "Integer", dto.getUuid()));
			listParametro.add(getParametro("id_ins_asignada", "Integer", dto.getIdInstitucionAsignada()));

			parametrosData.setParam(listParametro);
			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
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
	public Mono<String> obtenerMotivoCancelacion(RecursoIncidenteNoAtendidoDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(catalogo);
			parametrosData.setNombreStoreProcedure(cat_motivo_cancelacion_evento);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", "Integer", dto.getUuid()));

			parametrosData.setParam(listParametro);
			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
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
	public Mono<String> obtenerContadoresActivos(RecursoIncidenteNoAtendidoDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(contador_eventos_activos);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", "Integer", dto.getUuid()));
			listParametro.add(getParametro("id_usuario", "Integer", dto.getIdUsuario()));
			listParametro.add(getParametro("id_rol_usuario", "Integer", dto.getIdRolUsuario()));
			listParametro.add(getParametro("prioridad", "string", dto.getPrioridad()));

			parametrosData.setParam(listParametro);
			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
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
	public Mono<String> obtenerContadoresEstatus(RecursoIncidenteNoAtendidoDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(contador_evento_estatus);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", "Integer", dto.getUuid()));
			listParametro.add(getParametro("id_usuario", "Integer", dto.getIdUsuario()));
			listParametro.add(getParametro("id_rol_usuario", "Integer", dto.getIdRolUsuario()));
			listParametro.add(getParametro("estatus", "Integer", dto.getIdEstatus()));

			parametrosData.setParam(listParametro);
			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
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
	public Mono<String> obtenerContadores(RecursoIncidenteNoAtendidoDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(contadores_evento);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", "Integer", dto.getUuid()));
			listParametro.add(getParametro("id_usuario", "Integer", dto.getIdUsuario()));
			listParametro.add(getParametro("id_rol_usuario", "Integer", dto.getIdRolUsuario()));

			parametrosData.setParam(listParametro);

			json = clienteWeb.getRequestDataQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");

		}

		if (json == null) {
			return null;
		} else {

			ResponseListasContadoresEventosDto res = new ResponseListasContadoresEventosDto();
			try {
				Gson gson = new Gson();

				ResponseContadoresEventosDto resp = gson.fromJson(json, ResponseContadoresEventosDto.class);

				List<ContadorEventoDto> listContEvento = new ArrayList<>();
				List<ContadorInstitucionDto> listContEventoInst = new ArrayList<>();

				for (EstatusEventoDto estEve : resp.getNOMBRE_CONTADORES_EVENTO()) {

					ContadorEventoDto contador = new ContadorEventoDto();
					contador.setPrioridad(estEve.getNombre_columna());
					contador.setTotal(0);
					listContEvento.add(contador);
				}

				for (EstatusEventoIntitucionDto estEveInst : resp.getNOMBRE_CONTADORES_INSTITUCION()) {

					ContadorInstitucionDto contador = new ContadorInstitucionDto();
					contador.setEstatus(estEveInst.getDescripcion());
					contador.setTotal(0);

					listContEventoInst.add(contador);
				}

				for (int x = 0; x < listContEvento.size(); x++) {

					for (ContadorEventoDto count : resp.getESTATUS_EVENTO()) {

						if (listContEvento.get(x).getPrioridad().equals(count.getPrioridad())) {

							listContEvento.get(x).setTotal(count.getTotal());
						}
					}
				}
				logger.info(gson.toJson(resp.getESTATUS_INSTITUCION()));
				for (int y = 0; y < listContEventoInst.size(); y++) {
					for (ContadorInstitucionDto count : resp.getESTATUS_INSTITUCION()) {

						if (listContEventoInst.get(y).getEstatus().equals(count.getEstatus())) {

							listContEventoInst.get(y).setTotal(count.getTotal());
						}
					}

				}

				res.setContadoresEvento(listContEvento);
				res.setContadoresInstitucion(listContEventoInst);

			}

			catch (Exception e) {
				e.printStackTrace();
			}
			return Mono.just(new Gson().toJson(res));

		}

	}

	@Override
	public Mono<String> enviaMensajeCancelaEventWS(String mensaje, JsonResponseIncidenteNoAtendidoDTO responseBD) {
		String json = null;

		logger.info(mensaje);

		try {

			Gson gs = new Gson();

			MensajeCancelaEvento mensajeWebSocket = gs.fromJson(mensaje, MensajeCancelaEvento.class);

			if (responseBD != null) {

				mensajeWebSocket.setFolio(responseBD.getFOLIO());
			}

			logger.info("################## MENSAJE A ENVIAR############ ");
			logger.info(gs.toJson(mensajeWebSocket));

			json = this.clienteWeb.enviaMensajeCancelaEventoWS(mensajeWebSocket);

			logger.info("########### RESPUESTA WS############");
			logger.info(json);

		} catch (Exception e) {

			e.printStackTrace();

		}

		if (json == null)
			return null;

		return Mono.just(json);

	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);

		return parametro;

	}
}
