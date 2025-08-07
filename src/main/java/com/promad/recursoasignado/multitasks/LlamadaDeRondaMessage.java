package com.promad.recursoasignado.multitasks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.EventoLlamadaRondaControllerDTO;
import com.promad.recursoasignado.dto.Items;
import com.promad.recursoasignado.dto.JsonRespEventoFolioDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoEventoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.ResponseParamBD;
import com.promad.recursoasignado.dto.ResponseParamsItems;
import com.promad.recursoasignado.dto.UnidadAtencionDTO;
import com.promad.recursoasignado.dto.ws.MensajeLlamadaRondaMR;
import com.promad.recursoasignado.dto.ws.MensajeLlamadaRondaRA;
import com.promad.recursoasignado.dto.ws.MensajeWsLlamadaRondaMR;
import com.promad.recursoasignado.dto.ws.MensajeWsLlamadaRondaRA;
import com.promad.recursoasignado.form.FormGetParamsBDDTO;
import com.promad.recursoasignado.service.LlamadaRondaServiceImpl;
import com.promad.recursoasignado.service.RecursosAsignadosAccionesServiceImpl;

public class LlamadaDeRondaMessage extends Thread {

	private Logger logger = LoggerFactory.getLogger(LlegaRecursoEventoMessage.class);

	private ClienteWeb clienteWeb;

	private String nombreMS;

	private String despacho;

	private ResponseMovimientosRecursoDto resp;

	private EventoLlamadaRondaControllerDTO dto;

	private RecursosAsignadosAccionesServiceImpl recursosAsignadosAccionesServiceImpl;

	private LlamadaRondaServiceImpl llamadaRondaServiceImpl;

	private String detalle_recurso_evento;

	private String telefonista;

	private String ultima_sesion;

	private String cadEstatusUnidadUrl;
	

	
	private Boolean bandera;
    private volatile String mensajeWs1;
    private volatile String mensajeWs2;
    
	
	
	

	public LlamadaDeRondaMessage(Logger logger, ClienteWeb clienteWeb, String nombreMS, String despacho,
			ResponseMovimientosRecursoDto resp, EventoLlamadaRondaControllerDTO dto,
			RecursosAsignadosAccionesServiceImpl recursosAsignadosAccionesServiceImpl,
			LlamadaRondaServiceImpl llamadaRondaServiceImpl, String detalle_recurso_evento, String telefonista,
			String ultima_sesion, String cadEstatusUnidadUrl) {
		super();
		this.logger = logger;
		this.clienteWeb = clienteWeb;
		this.nombreMS = nombreMS;
		this.despacho = despacho;
		this.resp = resp;
		this.dto = dto;
		this.recursosAsignadosAccionesServiceImpl = recursosAsignadosAccionesServiceImpl;
		this.llamadaRondaServiceImpl = llamadaRondaServiceImpl;
		this.detalle_recurso_evento = detalle_recurso_evento;
		this.telefonista = telefonista;
		this.ultima_sesion = ultima_sesion;
		this.cadEstatusUnidadUrl = cadEstatusUnidadUrl;
	}

	@Override
	public void run() {
		try {

			Gson gs = new Gson();

			if (resp.getINSERTADO() != null && resp.getINSERTADO().equals("1")) {
				
				logger.info("...: ENVIANDO MENSAJE LLAMADA RONDA RECURSO :...");

				// datos del recurso evento
				String folio = null, descripcion = null, nombreRecurso = null;
				Integer idInsitucion = 0;
				List<Integer> listaInstitucion = new ArrayList<Integer>();
				List<String> listaZp = new ArrayList<String>();

				// MENSAJE A WEBSOCKET
				if (dto.getMensajeWS() == null && dto.getMensajeWS2() == null) {

					logger.info(".:: Se crea MensajeWS desde Back");
					logger.info("..REQ FRONT: " + new Gson().toJson(dto));

					try {

						String jsonRespDetalleRecuEvento = null;

						ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
						parametrosDataDTO.setNombrePaquete(despacho);
						parametrosDataDTO.setNombreStoreProcedure(detalle_recurso_evento);
						parametrosDataDTO.setNombreMs(nombreMS);
						List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
						listaParametros.add(getParametro("uuid", dto.getUuid()));

						if (dto.getIdEvento() != null) {
							listaParametros.add(getParametro("id_evento", dto.getIdEvento()));
						}
						if (dto.getIdRecurso() != null) {
							listaParametros.add(getParametro("id_recurso", dto.getIdRecurso()));
						}

						parametrosDataDTO.setParam(listaParametros);
						jsonRespDetalleRecuEvento = clienteWeb.getRequestDataQ(parametrosDataDTO);

						ResponseDetalleRecursoEventoDTO respDetalleEventoDTO = new Gson()
								.fromJson(jsonRespDetalleRecuEvento, ResponseDetalleRecursoEventoDTO.class);

						logger.info("el JSOn :" + new Gson().toJson(respDetalleEventoDTO));

						// datos del recurso
						for (int i = 0; i < respDetalleEventoDTO.getRecurso().size(); i++) {

							idInsitucion = respDetalleEventoDTO.getRecurso().get(i).getId_institucion();
							folio = respDetalleEventoDTO.getRecurso().get(i).getFolio();
							descripcion = respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
							nombreRecurso = respDetalleEventoDTO.getRecurso().get(i).getNombre_recurso();
						}

						// datos sector
						String listZp = "";
						for (int i = 0; i < respDetalleEventoDTO.getSector().size(); i++) {
							listZp += respDetalleEventoDTO.getSector().get(i).getZps().trim() + ",";
						}

						// SE QUITA LA ULTIMA COMA QUE SE PONE EN EL STRING
						if (listZp.length() > 0) {
							listZp = listZp.substring(0, listZp.length() - 1);

							String[] arrSplit = listZp.split(",");
							for (int i = 0; arrSplit.length > i; i++) {
								listaZp.add(arrSplit[i].trim());
							}

						} else {
							listZp = null;
						}

					} catch (Exception e) {
						e.printStackTrace();
					}

					/* obtiene username y sessionSocket */
					try {

						String jsonResponseUsuario = null;

						ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
						parametrosDataDTO.setNombrePaquete(telefonista);
						parametrosDataDTO.setNombreStoreProcedure(ultima_sesion);
						parametrosDataDTO.setNombreMs(nombreMS);
						List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();

						listaParametros.add(getParametro("id_usuario", dto.getIdUsuario()));
						parametrosDataDTO.setParam(listaParametros);

						jsonResponseUsuario = clienteWeb.getRequestDataQ(parametrosDataDTO);

						Gson gs2 = new Gson();
						Items items = gs2.fromJson(jsonResponseUsuario, Items.class);
						System.out.println(gs2.toJson(items.getItems()));

						String idUsuarioSesion = null;
						String cuenta = null;

						for (int i = 0; i < items.getItems().size(); i++) {

							idUsuarioSesion = items.getItems().get(i).getId_usuario_sesion();
							cuenta = items.getItems().get(i).getCuenta();

						}

						// se generan mensajesWS
						MensajeWsLlamadaRondaMR msw = new MensajeWsLlamadaRondaMR();

						listaInstitucion.add(idInsitucion);

						/* mensajeWS */
						msw.setUuid(dto.getUuid());
						msw.setFolio(folio);
						msw.setListaInstitucion(listaInstitucion);
						msw.setListaZp(listaZp);
						msw.setTipoOperacion("MOVIMIENTO-RECURSO");
						msw.setName(null);
						msw.setIdRecurso(dto.getIdRecurso());
						msw.setNombreUsuario(cuenta);
						msw.setIdEvento(dto.getIdEvento());

						MensajeLlamadaRondaMR mensaje1 = new MensajeLlamadaRondaMR();
						mensaje1.setCodigoColor(resp.getCODIGO_COLOR());
						mensaje1.setDescripcion(descripcion);
						mensaje1.setFolio(folio);
						mensaje1.setIdEvento(Integer.parseInt(dto.getIdEvento()));
						mensaje1.setIdInstAsignada(Integer.parseInt(dto.getIdInstitucionAsignada()));
						mensaje1.setIdRecurso(Integer.parseInt(dto.getIdRecurso()));
						mensaje1.setIdInstitucion(idInsitucion);

						msw.setMensaje(mensaje1);

						/* mensajeWS2 */
						MensajeWsLlamadaRondaRA msw2 = new MensajeWsLlamadaRondaRA();

						msw2.setUuid(dto.getUuid());
						msw2.setFolio(folio);
						msw2.setName(null);
						msw2.setTipoOperacion("RECURSO-ASIGNADO");
						msw2.setListaInstitucion(listaInstitucion);
						msw2.setListaZp(listaZp);
						msw2.setIdRecurso(dto.getIdRecurso());
						msw2.setNombreUsuario(cuenta);

						MensajeLlamadaRondaRA mensaje2 = new MensajeLlamadaRondaRA();

						mensaje2.setIdEvento(Integer.parseInt(dto.getIdEvento()));
						mensaje2.setIdRecurso(Integer.parseInt(dto.getIdRecurso()));
						mensaje2.setNombreMovimiento("ATENDIENDO_EVENTO");
						mensaje2.setNombreRecurso(nombreRecurso);
						mensaje2.setIdInstitucion(idInsitucion);
						mensaje2.setIdInstAsignada(Integer.parseInt(dto.getIdInstitucionAsignada()));
						mensaje2.setIcono(resp.getICONO());
						
						/* agregadas */
						mensaje2.setDeleteIncidente(false);
						mensaje2.setIdTipoMov(2);
						mensaje2.setTipoAccion("RECURSO-ASIGNADO");
						

						msw2.setMensaje(mensaje2);

						dto.setMensajeWS(new Gson().toJson(msw));
						dto.setMensajeWS2(new Gson().toJson(msw2));
						


						mensajeWs1=dto.getMensajeWS();
						mensajeWs2=dto.getMensajeWS2();
						

						logger.info("BACK M1:" + dto.getMensajeWS());
						logger.info("BACK M2:" + dto.getMensajeWS2());

					} catch (Exception e) {
						e.printStackTrace();
					}

					try {

						this.llamadaRondaServiceImpl.enviaMensajeLlamadaRondaMRWS(dto.getMensajeWS(), resp);

					} catch (Exception e) {
						e.printStackTrace();
					}

					try {

					this.llamadaRondaServiceImpl.enviaMensajeLlamadaRondaRAWS(dto.getMensajeWS2(), resp);

					} catch (Exception e) {
						e.printStackTrace();
					}

				} else {
					/* contiene los mensajes WS desde el front */
					logger.info("-... CONTIENE MENSAJES DESDE FRONT ...-");
					logger.info("FRONT M1:" + dto.getMensajeWS());
					logger.info("FRONT M2:" + dto.getMensajeWS2());

					try {
					this.recursosAsignadosAccionesServiceImpl.enviaMensajeWS(dto.getMensajeWS(), resp);
					} catch (Exception e) {
						e.printStackTrace();
					}

					try {
						this.recursosAsignadosAccionesServiceImpl.enviaMensajeWS(dto.getMensajeWS2(), null);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}

				// MENSAJE PARA NOTIFICACION PUSH POLICIA
				try {

					String jsonRespEvent = null, jsonRespCad = null, fechaInicio = null, prioridad = null,
							motivo = null;

					ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
					parametrosDataDTO.setNombrePaquete("interoperabilidad");
					parametrosDataDTO.setNombreStoreProcedure("evento_x_folio");
					parametrosDataDTO.setNombreMs(nombreMS);
					List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();

					listaParametros.add(getParametro("uuid", dto.getUuid()));
					listaParametros.add(getParametro("id_evento", dto.getIdEvento()));
					listaParametros.add(getParametro("folio", folio));

					parametrosDataDTO.setParam(listaParametros);
					jsonRespEvent = clienteWeb.getRequestDataQ(parametrosDataDTO);

					JsonRespEventoFolioDTO respEventoFolioDTO = new Gson().fromJson(jsonRespEvent,
							JsonRespEventoFolioDTO.class);

					logger.info("JSON RESP EVTNREC :" + new Gson().toJson(respEventoFolioDTO));

					for (int i = 0; i < respEventoFolioDTO.getDato_evento().size(); i++) {

						fechaInicio = respEventoFolioDTO.getDato_evento().get(i).getFecha_inicio();
						prioridad = respEventoFolioDTO.getDato_evento().get(i).getPrioridad();
						motivo = respEventoFolioDTO.getDato_evento().get(i).getNombre_motivo();
					}

					UnidadAtencionDTO uatDTO = new UnidadAtencionDTO();
					
					uatDTO.setEstatusUnidad(descripcion);
					uatDTO.setFecha(resp.getFECHA_MOVIMIENTO());
					uatDTO.setFolio(folio);
					uatDTO.setIdEvento(Integer.parseInt(dto.getIdEvento()));
					uatDTO.setIdInstitucionAsignada(Integer.parseInt(dto.getIdInstitucionAsignada()));
					uatDTO.setIdRecurso(Integer.parseInt(dto.getIdRecurso()));
					uatDTO.setMotivo(motivo);
					uatDTO.setNombreRecurso(nombreRecurso);
					uatDTO.setPrioridad(prioridad);
					uatDTO.setIdInstitucion(Integer.parseInt(resp.getNUM_INSTITUCION()));

					logger.info("PARA NOTIF PUSH EN EVENTO: " + new Gson().toJson(uatDTO));

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
					String jsonparams = null;
					try {
						FormGetParamsBDDTO form = new FormGetParamsBDDTO();
						form.setClave("APP_MEDICAS");
						jsonparams = this.clienteWeb.getParamsBD(form).block();

						System.out.println(jsonparams);
					} catch (Exception e) {
						e.printStackTrace();

					}

					ResponseParamsItems respParams = new Gson().fromJson(jsonparams, ResponseParamsItems.class);

					if (respParams.getItems() == null || respParams.getItems().size() > 0) {

						ResponseParamBD paramProtocoloMedios = respParams.getItems().get(0);
						System.out.println(new Gson().toJson(paramProtocoloMedios.getValor()));

						if (paramProtocoloMedios.getValor() != null && paramProtocoloMedios.getValor() != "") {

							List<String> listMedicas = new ArrayList<String>(
									Arrays.asList(paramProtocoloMedios.getValor().split(",")));

							boolean flagPush = false;

							for (String idMedica : listMedicas) {

								if (idMedica.equals(resp.getNUM_INSTITUCION())) {
									flagPush = true;
									break;
								}

							}

							if (flagPush) {
								try {

									logger.info(
											"----------------------------------------SE INTENTARA ENVIAR PUSH A API EXTERNA------------------------ ");
									clienteWeb.getRequestCadEstatusUnidadAtencionDTO(uatDTO);
								} catch (Exception e) {
// TODO: handle exception
								}
							}

						}

					}

///////////////////////////////////////////////////////////////

					// idUsuario , request, response, uuidOrigen, idTipoLog, url
					this.recursosAsignadosAccionesServiceImpl.insertaLogTemporales(null, gs.toJson(uatDTO),
							gs.toJson(jsonRespCad), dto.getUuid(), "3", cadEstatusUnidadUrl);

				} catch (Exception e) {
					e.printStackTrace();
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;
	}
	
	

	public String getMensajeWs1() {
        return mensajeWs1;
    }
    public String getMensajeWs2() {
        return mensajeWs2;
    }

}
