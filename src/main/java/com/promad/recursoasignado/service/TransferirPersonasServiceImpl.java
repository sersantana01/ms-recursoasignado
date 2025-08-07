package com.promad.recursoasignado.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.JsonRespRecursoTranferidoDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.RecursoTrasladoDTO;
import com.promad.recursoasignado.dto.RecursosDisponiblesDetalleDTO;
import com.promad.recursoasignado.dto.RecursosDisponiblesItemDTO;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeTransferenciaPersonas;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.dto.ws.MensajeWsTransferenciaPersonas;
import com.promad.recursoasignado.form.FormInsertPersonToRecursoAsignadoDTO;
import com.promad.recursoasignado.form.FormPersonasTransferidasDTO;
import com.promad.recursoasignado.form.FormRecursoTransferirDTO;
import com.promad.recursoasignado.form.RecursosDisponiblesDTO;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class TransferirPersonasServiceImpl implements TransferirPersonasService {

	private Logger logger = LoggerFactory.getLogger(TransferirPersonasServiceImpl.class);

	@Autowired
	ClienteWeb clienteWeb;

	@Value("${spring.application.name}")
	private String nombreMS;
	@Value("${moduloOrdsTransPersonas.paquete}")
	private String nomPaqTranferirPersonas;
	@Value("${moduloOrdsTransPersonas.store.getdatosrecurso}")
	private String nomSPTranferirPersonas;

	@Value("${moduloOrdsTransPersonas.store.getrecursosdisponibles}")
	private String nomSPRecursosDisponibles;

	@Override
	public Mono<String> obtenerDatosDelRecursoPorTransferir(FormRecursoTransferirDTO formRecursoTransferirDTO) {
		String json = null;
		try {

			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nomPaqTranferirPersonas);
			parametrosData.setNombreStoreProcedure(nomSPTranferirPersonas);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			if (formRecursoTransferirDTO.getUuid() != null)
				listParametro.add(getParametro("uuid", formRecursoTransferirDTO.getUuid().toString()));

			if (formRecursoTransferirDTO.getIdEvento() != null)
				listParametro.add(getParametro("id_evento", formRecursoTransferirDTO.getIdEvento().toString()));

			if (formRecursoTransferirDTO.getIdRecurso() != null)
				listParametro.add(getParametro("id_recurso", formRecursoTransferirDTO.getIdRecurso().toString()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

			if (json == null) {
				logger.info("No se pudo obtener resultados con los parametros mandados.");
				json = "{\r\n" + "	\"serverStatus:\" : 404\r\n"
						+ " 	\"mensaje\" : \"No se encontro informacion con los datos solicitados.\"\r\n" + "}";
				return Mono.just(json);
			} else {
				return Mono.just(json);
			}
		} catch (Exception e) {
			logger.error("Ocurrio un error al consultar el MS_Q de mov_transferir_personas: ", e.getMessage());
			return null;
		}
	}

	@Override
	public Mono<String> obtenerRecursosDisponibles(RecursosDisponiblesDTO recursosDisponibles) {
		String json = null;
		RecursosDisponiblesItemDTO objetoFinal = new RecursosDisponiblesItemDTO();
		try {

			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nomPaqTranferirPersonas);
			parametrosData.setNombreStoreProcedure(nomSPRecursosDisponibles);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			if (recursosDisponibles.getUuid() != null)
				listParametro.add(getParametro("uuid", recursosDisponibles.getUuid().toString()));
			if (recursosDisponibles.getIdInstitucion() != null)
				listParametro.add(getParametro("id_institucion", recursosDisponibles.getIdInstitucion().toString()));
			if (recursosDisponibles.getIdRecurso() != null)
				listParametro.add(getParametro("id_recurso", recursosDisponibles.getIdRecurso().toString()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

			if (json == null) {
				logger.info("No se pudo obtener resultados con los parametros mandados.");
				json = "{\r\n" + "	\"serverStatus:\" : 404\r\n"
						+ " 	\"mensaje\" : \"No se encontro informacion con los datos solicitados.\"\r\n" + "}";

				return Mono.just(json);

			} else {
				RecursosDisponiblesItemDTO recursos = new RecursosDisponiblesItemDTO();
				GsonBuilder builder = new GsonBuilder();
				Gson gson = builder.create();
				recursos = gson.fromJson(json, RecursosDisponiblesItemDTO.class);

				if (!recursos.getItems().isEmpty()) {

					logger.info("Tamanio del arreglo", recursos.getItems().size() - 1);

					List<RecursosDisponiblesDetalleDTO> recursosArreglo = new ArrayList<RecursosDisponiblesDetalleDTO>();
					RecursosDisponiblesDetalleDTO temp = new RecursosDisponiblesDetalleDTO();

					String ClaveZonaPatrullaje = null, recusroAnterior = null;
					int conteo = 0, index = 0, conteoRegistros = 0;

					for (RecursosDisponiblesDetalleDTO data : recursos.getItems()) {
						conteo++;
						recusroAnterior = recusroAnterior == null ? recusroAnterior = data.getNombre_recurso()
								: recusroAnterior;
						String recursoActual = data.getNombre_recurso();
						if (conteo == 1) {
							temp = new RecursosDisponiblesDetalleDTO();
							temp.setUuid(data.getUuid());
							temp.setId_recurso_traslado(data.getId_recurso_traslado());
							temp.setNombre_recurso(data.getNombre_recurso());
							temp.setId_tipo_recurso(data.getId_tipo_recurso());
							temp.setId_grupo_recurso(data.getId_grupo_recurso());
							temp.setGrupo(data.getGrupo());
							temp.setId_institucion(data.getId_institucion());
							temp.setId_zona_patrullaje(data.getId_zona_patrullaje());
							ClaveZonaPatrullaje = data.getClave_zona_patrullaje();
							conteoRegistros++;
						} else {
							if (recursoActual.equals(recusroAnterior)) {
								if (!data.getClave_zona_patrullaje().equals("SIN ASIGNAR")) {
									ClaveZonaPatrullaje += "," + data.getClave_zona_patrullaje();
								}
								if (conteoRegistros == recursos.getItems().size() - 2) {
									temp.setClave_zona_patrullaje(ClaveZonaPatrullaje);
									recursosArreglo.add(index, temp);
								}
								conteoRegistros++;
							} else {
								temp.setClave_zona_patrullaje(ClaveZonaPatrullaje);
								recursosArreglo.add(index, temp);
								conteo = 0;
								recusroAnterior = null;
								index++;
								conteoRegistros++;
							}
						}
					}
					objetoFinal.setItems(recursosArreglo);
					json = gson.toJson(objetoFinal);
					logger.info("Se armo correctamente el json.");
				}

				return Mono.just(json);
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Ocurrio un error al consultar el MS_Q de obtener_recurso_mov_transferir_personas: ",
					e.getMessage());
			return null;
		}
	}

	@Override
	public Mono<String> insertarRecursosTransferidos(FormInsertPersonToRecursoAsignadoDTO personasTransferidas) {
		
		String json = null;

		ParametrosDataDto parametrosDTO = new ParametrosDataDto();
		List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
		
		Gson gs = new Gson();
		
		/* para el recurso */
		List<RecursoTrasladoDTO> recursos_trasladoTEMP = new ArrayList<RecursoTrasladoDTO>();

		for (FormPersonasTransferidasDTO data : personasTransferidas.getDetenidosLesionados()) {

			parametrosDTO.setNombrePaquete(nomPaqTranferirPersonas);
			parametrosDTO.setNombreStoreProcedure(nomSPTranferirPersonas);
			parametrosDTO.setNombreMs(nombreMS);

			/* recurso transfiere data */
			logger.info("***.. INFO RECURSO TRANSFIERE ..***");
			logger.info("idRecurso          " + personasTransferidas.getIdRecurso());
			logger.info("idEvento  		    " + personasTransferidas.getIdEvento());
			logger.info("idInstAsignada     " + personasTransferidas.getIdInstAsignada());
			logger.info("folio              " + personasTransferidas.getFolio());
			logger.info("liberado           " + personasTransferidas.getLiberado());
			logger.info("nombreRecurso      " + personasTransferidas.getNombreRecurso());
			logger.info("idTipoMovimiento   " + personasTransferidas.getIdTipoMovimiento());
			logger.info("codigoColor        " + personasTransferidas.getCodigoColor());
			logger.info("descripcion        " + personasTransferidas.getDescripcion());
			logger.info("uuid               " + personasTransferidas.getUuid());

			/* params recurso transfiere */
			listaParametros.add(getParametro("uuid", personasTransferidas.getUuid().toString()));
			listaParametros.add(getParametro("id_evento", personasTransferidas.getIdEvento().toString()));
			listaParametros.add(getParametro("id_inst_asignada", personasTransferidas.getIdInstAsignada().toString()));
			listaParametros.add(getParametro("id_recurso", personasTransferidas.getIdRecurso().toString()));

			/* params recurso trasladan */
			listaParametros.add(getParametro("id_tipo_persona_inv", data.getIdTipoPersonaInv().toString()));
			listaParametros.add(getParametro("id_recurso_traslado", data.getIdRecursoTraslado().toString()));
			listaParametros.add(getParametro("id_detenido_lesionado", data.getIdDetenidoLesionado().toString()));
			listaParametros.add(getParametro("estatus_transferido", data.getEstatusTransferido()));
			parametrosDTO.setParam(listaParametros);
			
			
			json = clienteWeb.getRequestDataCQ(parametrosDTO);
			
			JsonRespRecursoTranferidoDTO resp = gs.fromJson(json, JsonRespRecursoTranferidoDTO.class);
			RecursoTrasladoDTO trasladoDTO = new RecursoTrasladoDTO();
			logger.info("listRecusros_traslado BD:  "+ new Gson().toJson(resp.getRecursos_traslado()));
			
			trasladoDTO.setId_tipo_movimiento(resp.getRecursos_traslado().get(0).getId_tipo_movimiento());
			trasladoDTO.setDescripcion(resp.getRecursos_traslado().get(0).getDescripcion());
			trasladoDTO.setId_recurso_asignado(resp.getRecursos_traslado().get(0).getId_recurso_asignado());
			trasladoDTO.setCodigo_color(resp.getRecursos_traslado().get(0).getCodigo_color());
			trasladoDTO.setId_institucion(resp.getRecursos_traslado().get(0).getId_institucion());
			trasladoDTO.setId_recurso(resp.getRecursos_traslado().get(0).getId_recurso());
			trasladoDTO.setNombre_recurso(resp.getRecursos_traslado().get(0).getNombre_recurso());
			trasladoDTO.setZps(resp.getRecursos_traslado().get(0).getZps());
			
			recursos_trasladoTEMP.add(trasladoDTO);

		}
		
		logger.info("::: AFUERA DEL FOR:::");
		logger.info("LA LISTA TRASLADOS: "+ new Gson().toJson(recursos_trasladoTEMP));
		
		int tmpIdRec = 00000;
		for (int i = 0; i < recursos_trasladoTEMP.size(); i++) {
			
			if(tmpIdRec == recursos_trasladoTEMP.get(i).getId_recurso()) {
				recursos_trasladoTEMP.remove(i);
				break;
			}
			
			tmpIdRec = recursos_trasladoTEMP.get(i).getId_recurso();
			
		}
		
		JsonRespRecursoTranferidoDTO jsonResp = new JsonRespRecursoTranferidoDTO();
		JsonRespRecursoTranferidoDTO respJSONBD = gs.fromJson(json, JsonRespRecursoTranferidoDTO.class);
		
		jsonResp.setMensaje(respJSONBD.getMensaje());
		jsonResp.setRecurso(respJSONBD.getRecurso());
		jsonResp.setRecursos_traslado(recursos_trasladoTEMP);
		json = gs.toJson(jsonResp);

		
		
		/* (1) mensajeWS recurso transfiere */
		MensajeWsTransferenciaPersonas msw_tp_rectransfer = new MensajeWsTransferenciaPersonas();
		
		/* listas */
		List<Integer> listaInstitucion_transfiere = new ArrayList<Integer>();
		List<String> listaZp_transfiere = new ArrayList<String>();
		
		listaInstitucion_transfiere.add(respJSONBD.getRecurso().get(0).getId_institucion());
		listaZp_transfiere.add(personasTransferidas.getZps());

		msw_tp_rectransfer.setUuid(personasTransferidas.getUuid().toString());
		msw_tp_rectransfer.setFolio(personasTransferidas.getFolio());
		msw_tp_rectransfer.setListaInstitucion(listaInstitucion_transfiere);
		msw_tp_rectransfer.setListaZp(listaZp_transfiere);
		msw_tp_rectransfer.setTipoOperacion("MOVIMIENTO-RECURSO");
		msw_tp_rectransfer.setName(null);
		msw_tp_rectransfer.setIdRecurso(personasTransferidas.getIdRecurso().toString());
		msw_tp_rectransfer.setNombreUsuario(null);
		msw_tp_rectransfer.setIdEvento(personasTransferidas.getIdEvento().toString());

		MensajeTransferenciaPersonas ms_tp_rectransfer = new MensajeTransferenciaPersonas();
		ms_tp_rectransfer.setCodigoColor(respJSONBD.getRecurso().get(0).getCodigo_color());
		ms_tp_rectransfer.setDescripcion(respJSONBD.getRecurso().get(0).getDescripcion());
		ms_tp_rectransfer.setIdRecurso(personasTransferidas.getIdRecurso());
		ms_tp_rectransfer.setIdTipoMovimiento(respJSONBD.getRecurso().get(0).getId_tipo_movimiento());
		ms_tp_rectransfer.setIdRecursoAsignado(respJSONBD.getRecurso().get(0).getId_recurso_asignado());
		ms_tp_rectransfer.setIdInstitucion(respJSONBD.getRecurso().get(0).getId_institucion());
		ms_tp_rectransfer.setIdEvento(personasTransferidas.getIdEvento());
		ms_tp_rectransfer.setIdInstAsignada(personasTransferidas.getIdInstAsignada());
		ms_tp_rectransfer.setFolio(personasTransferidas.getFolio());
		ms_tp_rectransfer.setLiberado(false);
		ms_tp_rectransfer.setZps(personasTransferidas.getZps());

		msw_tp_rectransfer.setMensaje(ms_tp_rectransfer);
		personasTransferidas.setMensajeWS_rectransfer(new Gson().toJson(msw_tp_rectransfer));
		
		logger.info("MENSAJE WS RECURSO-TRANSFIERE: "+new Gson().toJson(msw_tp_rectransfer));
		
//		try {
//			
//			this.enviaMensajeWS(personasTransferidas.getMensajeWS_rectransfer(), respJSONBD);
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
		
		/* (2) mensajeWS recursos trasladan */
		for (int j = 0; j < recursos_trasladoTEMP.size(); j++) {
			
			MensajeWsTransferenciaPersonas msw_tp_rectraslad = new MensajeWsTransferenciaPersonas();
			
			/* listas */
			List<Integer> listaInstitucion_traslado = new ArrayList<Integer>();
			List<String> listaZp_traslado = new ArrayList<String>();
			
			listaInstitucion_traslado.add(respJSONBD.getRecursos_traslado().get(0).getId_institucion());
			listaZp_traslado.add(respJSONBD.getRecursos_traslado().get(0).getZps());

			msw_tp_rectraslad.setUuid(personasTransferidas.getUuid().toString());
			msw_tp_rectraslad.setFolio(personasTransferidas.getFolio());
			msw_tp_rectraslad.setListaInstitucion(listaInstitucion_traslado);
			msw_tp_rectraslad.setListaZp(listaZp_traslado);
			msw_tp_rectraslad.setTipoOperacion("MOVIMIENTO-RECURSO");
			msw_tp_rectraslad.setName(null);
			msw_tp_rectraslad.setIdRecurso(respJSONBD.getRecursos_traslado().get(0).getId_recurso().toString());
			msw_tp_rectraslad.setNombreUsuario(null);
			msw_tp_rectraslad.setIdEvento(personasTransferidas.getIdEvento().toString());
			
			MensajeTransferenciaPersonas ms_tp_rectraslad = new MensajeTransferenciaPersonas();
			
			ms_tp_rectraslad.setCodigoColor(respJSONBD.getRecursos_traslado().get(0).getCodigo_color());
			ms_tp_rectraslad.setDescripcion(respJSONBD.getRecursos_traslado().get(0).getDescripcion());
			ms_tp_rectraslad.setIdRecurso(respJSONBD.getRecursos_traslado().get(0).getId_recurso());
			ms_tp_rectraslad.setIdTipoMovimiento(respJSONBD.getRecursos_traslado().get(0).getId_tipo_movimiento());
			ms_tp_rectraslad.setIdRecursoAsignado(respJSONBD.getRecursos_traslado().get(0).getId_recurso_asignado());
			ms_tp_rectraslad.setIdInstitucion(respJSONBD.getRecursos_traslado().get(0).getId_institucion());
			ms_tp_rectraslad.setIdEvento(personasTransferidas.getIdEvento());
			ms_tp_rectraslad.setIdInstAsignada(personasTransferidas.getIdInstAsignada());
			ms_tp_rectraslad.setFolio(personasTransferidas.getFolio());
			ms_tp_rectraslad.setLiberado(false);
			ms_tp_rectraslad.setZps(respJSONBD.getRecursos_traslado().get(0).getZps());

			msw_tp_rectraslad.setMensaje(ms_tp_rectraslad);
			personasTransferidas.setMensajeWS_rectraslad(new Gson().toJson(msw_tp_rectraslad));
			
			logger.info("MENSAJE WS RECURSOS-TRASLADAN: "+new Gson().toJson(msw_tp_rectraslad));
			
			
		}
		
		return Mono.just(json);
	}

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;
	}

	@Override
	public Mono<String> enviaMensajeWS(String mensaje, JsonRespRecursoTranferidoDTO resp) {

		String json = null;

		logger.info(mensaje);

		try {

			Gson gs = new Gson();
			MensajeWs mensajeWebSocket = gs.fromJson(mensaje, MensajeWs.class);

			if (resp != null) {
				Mensaje m = mensajeWebSocket.getMensaje();
//				m.setIdTipoMovimiento(Integer.parseInt(resp.getULTIMO_ESTATUS()));
//				m.setIdRecursoAsignado(Integer.parseInt(resp.getID_RECURSO_ASG()));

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
