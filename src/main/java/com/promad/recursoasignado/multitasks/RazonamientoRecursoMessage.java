package com.promad.recursoasignado.multitasks;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ItemsCatalogoCierreDTO;
import com.promad.recursoasignado.dto.ItemsDetenidoLesionadoDTO;
import com.promad.recursoasignado.dto.NotificacionEstatusUnidadSiga;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoDTO;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoEventoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.form.FormInsertRazonamientoRecurso;
import com.promad.recursoasignado.service.RecursosAsignadosRetiroEventoServiceImpl;

public class RazonamientoRecursoMessage extends Thread {
	
	private Logger logger = LoggerFactory.getLogger(RazonamientoRecursoMessage.class);
	
	private ResponseMovimientosRecursoDto resp;
	
	private String nombreMS;
	
	private FormInsertRazonamientoRecurso parametrosDataDto;
	
	private ClienteWeb clienteWeb;
	
	private  String despacho;
	
	private String detalle_recurso_evento;
	
	private RecursosAsignadosRetiroEventoServiceImpl recursosAsignadosRetiroEventoServiceImpl;
	private NotificacionEstatusUnidadSiga notificacionEstatusUnidadSiga;
	
	
	
	
	
	public RazonamientoRecursoMessage(Logger logger, ResponseMovimientosRecursoDto resp, String nombreMS,
			FormInsertRazonamientoRecurso parametrosDataDto, ClienteWeb clienteWeb, String despacho,
			String detalle_recurso_evento,
			RecursosAsignadosRetiroEventoServiceImpl recursosAsignadosRetiroEventoServiceImpl) {
		super();
		this.logger = logger;
		this.resp = resp;
		this.nombreMS = nombreMS;
		this.parametrosDataDto = parametrosDataDto;
		this.clienteWeb = clienteWeb;
		this.despacho = despacho;
		this.detalle_recurso_evento = detalle_recurso_evento;
		this.recursosAsignadosRetiroEventoServiceImpl = recursosAsignadosRetiroEventoServiceImpl;
	}

	@Override
	public void run() {
		try {

			if (resp.getINSERTADO() != null && resp.getINSERTADO().equals("1")) {

				/* consultamos banderas */
				String lesionados = null, detenidos = null, muertos = null, nombre_tipo_recurso="", estatusRecurso="";

				try {

					String respTipoCierre = null;

					ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
					parametrosDataDTO.setNombrePaquete("catalogo");
					parametrosDataDTO.setNombreStoreProcedure("cat_tipo_cierre_id");
					parametrosDataDTO.setNombreMs(nombreMS);
					List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();

					listaParametros.add(getParametro("uuid", parametrosDataDto.getUuid()));
					listaParametros.add(getParametro("id_cierre", parametrosDataDto.getIdTipoCierre()));

					parametrosDataDTO.setParam(listaParametros);
					respTipoCierre = clienteWeb.getRequestDataQ(parametrosDataDTO);
					logger.info(respTipoCierre);

					Gson gsrs_cierre = new Gson();

					ItemsCatalogoCierreDTO items = gsrs_cierre.fromJson(respTipoCierre,
							ItemsCatalogoCierreDTO.class);
					logger.info(gsrs_cierre.toJson(items.getItems()));

					for (int i = 0; i < items.getItems().size(); i++) {
						lesionados = items.getItems().get(i).getLesionados();
						detenidos = items.getItems().get(i).getDetenidos();
						muertos = items.getItems().get(i).getMuertos();
					}

					logger.info("lesionados " + lesionados);
					logger.info("detenidos " + detenidos);
					logger.info("muertos " + muertos);

				} catch (Exception e) {
					e.printStackTrace();
				}

				if (lesionados.equalsIgnoreCase("TRUE") || detenidos.equalsIgnoreCase("TRUE")
						|| muertos.equalsIgnoreCase("TRUE")) {

					logger.info(".::Trae una bandera en TRUE:");
					logger.info("..:lesionados " + lesionados);
					logger.info("..:detenidos " + detenidos);
					logger.info("..:muertos " + muertos);

					logger.info("*****...Ahora valida detenido/lesionados...***");
					/* consultar tabla detenido_lesionado_institucion */
					int itemsDetenidos = 0;

					try {

						String respDetenidoLesionado = null;

						ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
						parametrosDataDTO.setNombrePaquete("despacho");
						parametrosDataDTO.setNombreStoreProcedure("recurso_detenido_lesionado");
						parametrosDataDTO.setNombreMs(nombreMS);
						List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();

						listaParametros.add(getParametro("uuid", parametrosDataDto.getUuid()));
						listaParametros.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));
						listaParametros.add(getParametro("id_recurso_asignado",
								parametrosDataDto.getIdRecursoAsignado().toString()));

						parametrosDataDTO.setParam(listaParametros);
						respDetenidoLesionado = clienteWeb.getRequestDataQ(parametrosDataDTO);
						logger.info(respDetenidoLesionado);

						Gson gsrs_detenido = new Gson();

						ItemsDetenidoLesionadoDTO items = gsrs_detenido.fromJson(respDetenidoLesionado,
								ItemsDetenidoLesionadoDTO.class);
						logger.info(gsrs_detenido.toJson(items.getItems()));

						logger.info("tamanio itemsDetenidos: " + items.getItems().size());
						itemsDetenidos = items.getItems().size();

					} catch (Exception e) {
						e.printStackTrace();
					}

					if (itemsDetenidos > 0) {

						logger.info(".::***EXISTEN REGISTROS DETENIDOS/LESIONADOS Y SE TRASLADAN***::.");

						/* datos del recurso evento */
						String folio = null, descripcion = null, color = null;
						Integer idInstitucion = 0, idTipoMovimiento = 0, idRecursoAsignado = 0;

						/* listas */
						List<Integer> listaInstitucion = new ArrayList<Integer>();
						List<String> listaZp = new ArrayList<String>();

						try {

							String jsonRespDetalleRecuEvento = null;

							ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
							parametrosDataDTO.setNombrePaquete(despacho);
							parametrosDataDTO.setNombreStoreProcedure(detalle_recurso_evento);
							parametrosDataDTO.setNombreMs(nombreMS);
							List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
							listaParametros.add(getParametro("uuid", parametrosDataDto.getUuid()));

							if (parametrosDataDto.getIdEvento() != null) {
								listaParametros.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));
							}
							if (parametrosDataDto.getIdRecurso() != null) {
								listaParametros.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));
							}

							parametrosDataDTO.setParam(listaParametros);
							jsonRespDetalleRecuEvento = clienteWeb.getRequestDataQ(parametrosDataDTO);

							ResponseDetalleRecursoEventoDTO respDetalleEventoDTO = new Gson()
									.fromJson(jsonRespDetalleRecuEvento, ResponseDetalleRecursoEventoDTO.class);

							logger.info("el JSOn :" + new Gson().toJson(respDetalleEventoDTO));

							// datos del recurso
							for (int i = 0; i < respDetalleEventoDTO.getRecurso().size(); i++) {

								idInstitucion = respDetalleEventoDTO.getRecurso().get(i).getId_institucion();
								folio = respDetalleEventoDTO.getRecurso().get(i).getFolio();
								descripcion = respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
								idTipoMovimiento = respDetalleEventoDTO.getRecurso().get(i).getId_tipo_movimiento();
								idRecursoAsignado = respDetalleEventoDTO.getRecurso().get(i)
										.getId_recurso_asignado();
								color = respDetalleEventoDTO.getRecurso().get(i).getCodigo_color();
								nombre_tipo_recurso=respDetalleEventoDTO.getRecurso().get(i).getNombre_tipo_recurso();
								estatusRecurso = respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
								
								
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

							/* add listaInstitucion */
							listaInstitucion.add(idInstitucion);

						} catch (Exception e) {
							e.printStackTrace();
						}

						MensajeWs msw = new MensajeWs();

						/* mensajeWS -ELIMINAR RECURSO */
						msw.setUuid(parametrosDataDto.getUuid());
						msw.setFolio(folio);
						msw.setIdInsAsignada(parametrosDataDto.getIdInsAsignada());
						msw.setIdInstitucion(parametrosDataDto.getIdInstitucion());
						msw.setTipoOperacion("ESTATUS-RECURSO-EVENTO");
						msw.setName(parametrosDataDto.getName());
						msw.setIdRecurso(parametrosDataDto.getIdRecurso());
						msw.setNombreUsuario(null);
						msw.setIdEvento(parametrosDataDto.getIdEvento());

						Mensaje message_ws = new Mensaje();
						message_ws.setIdInstitucion(idInstitucion);
						message_ws.setEstatus(null);
						message_ws.setIdEvento(Integer.parseInt(parametrosDataDto.getIdEvento()));
						message_ws.setIdRecurso(Integer.parseInt(parametrosDataDto.getIdRecurso()));
						message_ws.setTipoAccion("ELIMINAR-RECURSO");
						message_ws.setIdInsAsignada(Integer.parseInt(resp.getINST_ASIGNADA()));
						message_ws.setDeleteIncidente(null);

						msw.setMensaje(message_ws);

						/* mensajeWS -TRASLADO PERSONAS */
						MensajeWs msw2 = new MensajeWs();

						msw2.setUuid(parametrosDataDto.getUuid());
						msw2.setFolio(folio);
						msw2.setTipoOperacion("MOVIMIENTO-RECURSO");
						msw2.setName(parametrosDataDto.getName());
						msw2.setIdRecurso(parametrosDataDto.getIdRecurso());
						msw2.setNombreUsuario(null);
						msw2.setIdEvento(parametrosDataDto.getIdEvento());

						Mensaje message_ws_2 = new Mensaje();

						message_ws_2.setIdRecurso(Integer.parseInt(parametrosDataDto.getIdRecurso()));
						message_ws_2.setIdRecursoAsignado(idRecursoAsignado);
						message_ws_2.setIdTipoMovimiento(idTipoMovimiento);
						message_ws_2.setIdInstitucion(idInstitucion);
						message_ws_2.setFolio(folio);
						message_ws_2.setIdEvento(Integer.parseInt(parametrosDataDto.getIdEvento()));
						message_ws_2.setIdInstAsignada(Integer.parseInt(resp.getINST_ASIGNADA()));
						message_ws_2.setCodigoColor(color);
						message_ws_2.setDescripcion(descripcion);

						msw2.setMensaje(message_ws_2);

						parametrosDataDto.setMensajeWS(new Gson().toJson(msw));
						parametrosDataDto.setMensajeWS2(new Gson().toJson(msw2));

						logger.info("BACK MWS1 /retiroRecursoEvento:" + parametrosDataDto.getMensajeWS());
						logger.info("BACK MWS2 /retiroRecursoEvento:" + parametrosDataDto.getMensajeWS2());

						try {
							this.recursosAsignadosRetiroEventoServiceImpl.enviaMensajeWS(parametrosDataDto.getMensajeWS(), resp);
						} catch (Exception e) {
							e.printStackTrace();
						}

						try {
							this.recursosAsignadosRetiroEventoServiceImpl.enviaMensajeWS(parametrosDataDto.getMensajeWS2(), null);
						} catch (Exception e) {
							e.printStackTrace();
						}
						
                          try {
							
							notificacionEstatusUnidadSiga=new NotificacionEstatusUnidadSiga
									(parametrosDataDto.getUuid(),
									 parametrosDataDto.getIdRecurso(),
									 resp.getNOMBRE_RECURSO(),								 
									 "PICKUP", 
									  nombre_tipo_recurso,
									 estatusRecurso);
										
							

							this.notificarSigaEstusUnidad();
						
							
							
						}catch( Exception e ) {
							
						}

					} else {

						logger.info("*****#####...HAY detenido/lesionados PERO SE ATIENDEN EN EVNTO...#####***");

						/* datos del recurso evento */
						String descripcion = null, color = null;
						Integer idInstitucion = 0, idTipoMovimiento = 0, idRecursoAsignado = 0;

						/* listas */
						List<Integer> listaInstitucion = new ArrayList<Integer>();
						List<String> listaZp = new ArrayList<String>();

						try {

							String jsonRespDetalleRecuEvento = null;

							ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
							parametrosDataDTO.setNombrePaquete("despacho");
							parametrosDataDTO.setNombreStoreProcedure("detalle_recurso");
							parametrosDataDTO.setNombreMs(nombreMS);
							List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
							listaParametros.add(getParametro("uuid", parametrosDataDto.getUuid()));
							listaParametros.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));

							parametrosDataDTO.setParam(listaParametros);
							jsonRespDetalleRecuEvento = clienteWeb.getRequestDataQ(parametrosDataDTO);

							ResponseDetalleRecursoDTO respDetalleEventoDTO = new Gson()
									.fromJson(jsonRespDetalleRecuEvento, ResponseDetalleRecursoDTO.class);

							logger.info("el JSOn :" + new Gson().toJson(respDetalleEventoDTO));

							// datos del recurso
							for (int i = 0; i < respDetalleEventoDTO.getRecurso().size(); i++) {

								idInstitucion = respDetalleEventoDTO.getRecurso().get(i).getId_institucion();
								descripcion = respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
								idTipoMovimiento = respDetalleEventoDTO.getRecurso().get(i).getId_tipo_movimiento();
								idRecursoAsignado = respDetalleEventoDTO.getRecurso().get(i)
										.getId_recurso_asignado();
								color = respDetalleEventoDTO.getRecurso().get(i).getCodigo_color();
								nombre_tipo_recurso=respDetalleEventoDTO.getRecurso().get(i).getNombre_tipo_recurso();
								estatusRecurso = respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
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

							/* add listaInstitucion */
							listaInstitucion.add(idInstitucion);

						} catch (Exception e) {
							e.printStackTrace();
						}

						MensajeWs msw = new MensajeWs();

						msw.setUuid(parametrosDataDto.getUuid());
						msw.setFolio(resp.getFOLIO());
						msw.setIdInsAsignada(parametrosDataDto.getIdInsAsignada());
						msw.setIdInstitucion(""+idInstitucion);
//						msw.setIdInstitucion(parametrosDataDto.getIdInstitucion());
						msw.setTipoOperacion("ESTATUS-RECURSO-EVENTO");
						msw.setName(parametrosDataDto.getName());
						msw.setIdRecurso(parametrosDataDto.getIdRecurso());
						msw.setNombreUsuario(null);
						msw.setIdEvento(parametrosDataDto.getIdEvento());

						Mensaje message_ws = new Mensaje();
						message_ws.setIdInstitucion(idInstitucion);
						message_ws.setEstatus(null);
						message_ws.setIdEvento(Integer.parseInt(parametrosDataDto.getIdEvento()));
						message_ws.setIdRecurso(Integer.parseInt(parametrosDataDto.getIdRecurso()));
						message_ws.setTipoAccion("ELIMINAR-RECURSO");
						message_ws.setIdInsAsignada(Integer.parseInt(resp.getINST_ASIGNADA()));
						message_ws.setDeleteIncidente(null);

						msw.setMensaje(message_ws);

						MensajeWs msw2 = new MensajeWs();

						msw2.setUuid(parametrosDataDto.getUuid());
						msw2.setFolio(resp.getFOLIO());
						msw2.setTipoOperacion("MOVIMIENTO-RECURSO");
						msw2.setName(parametrosDataDto.getName());
						msw2.setIdRecurso(parametrosDataDto.getIdRecurso());
						msw2.setNombreUsuario(null);
						msw2.setIdEvento(parametrosDataDto.getIdEvento());

						Mensaje message_ws_2 = new Mensaje();

						message_ws_2.setIdRecurso(Integer.parseInt(parametrosDataDto.getIdRecurso()));
						message_ws_2.setIdRecursoAsignado(idRecursoAsignado);
						message_ws_2.setIdTipoMovimiento(idTipoMovimiento);
						message_ws_2.setIdInstitucion(idInstitucion);
						message_ws_2.setFolio(resp.getFOLIO());
						message_ws_2.setIdEvento(Integer.parseInt(parametrosDataDto.getIdEvento()));
						message_ws_2.setIdInstAsignada(Integer.parseInt(resp.getINST_ASIGNADA()));
						message_ws_2.setCodigoColor(color);
						message_ws_2.setDescripcion(descripcion);

						msw2.setMensaje(message_ws_2);

						parametrosDataDto.setMensajeWS(new Gson().toJson(msw));
						parametrosDataDto.setMensajeWS2(new Gson().toJson(msw2));

						logger.info("BACK MWS1 LIBERACION CON LESION/DET ATENDIDO EN EVENTO /retiroRecursoEvento:"
								+ parametrosDataDto.getMensajeWS());
						logger.info("BACK MWS2 LIBERACION CON LESION/DET ATENDIDO EN EVENTO /retiroRecursoEvento:"
								+ parametrosDataDto.getMensajeWS2());

						try {
							this.recursosAsignadosRetiroEventoServiceImpl.enviaMensajeWS(parametrosDataDto.getMensajeWS(), resp);
						} catch (Exception e) {
							e.printStackTrace();
						}

						try {
							this.recursosAsignadosRetiroEventoServiceImpl.enviaMensajeWS(parametrosDataDto.getMensajeWS2(), null);
						} catch (Exception e) {
							e.printStackTrace();
						}
						
						try {
							
							notificacionEstatusUnidadSiga=new NotificacionEstatusUnidadSiga
									(parametrosDataDto.getUuid(),
									 parametrosDataDto.getIdRecurso(),
									 resp.getNOMBRE_RECURSO(),								 
									 "PICKUP", 
									  nombre_tipo_recurso,
									 estatusRecurso);
										
							

							this.notificarSigaEstusUnidad();
						
							
							
						}catch( Exception e ) {
							
						}

					} // fin del if detenidos/lesionados

				} else {

					logger.info("*****#####...NO HAY detenido/lesionados SE LIBERA...#####***");

					/* datos del recurso evento */
					String descripcion = null, color = null;
					Integer idInstitucion = 0, idTipoMovimiento = 0, idRecursoAsignado = 0;

					/* listas */
					List<Integer> listaInstitucion = new ArrayList<Integer>();
					List<String> listaZp = new ArrayList<String>();

					try {

						String jsonRespDetalleRecuEvento = null;

						ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
						parametrosDataDTO.setNombrePaquete("despacho");
						parametrosDataDTO.setNombreStoreProcedure("detalle_recurso");
						parametrosDataDTO.setNombreMs(nombreMS);
						List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
						listaParametros.add(getParametro("uuid", parametrosDataDto.getUuid()));
						listaParametros.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));

						parametrosDataDTO.setParam(listaParametros);
						jsonRespDetalleRecuEvento = clienteWeb.getRequestDataQ(parametrosDataDTO);

						ResponseDetalleRecursoDTO respDetalleEventoDTO = new Gson()
								.fromJson(jsonRespDetalleRecuEvento, ResponseDetalleRecursoDTO.class);

						logger.info("el JSOn :" + new Gson().toJson(respDetalleEventoDTO));

						// datos del recurso
						for (int i = 0; i < respDetalleEventoDTO.getRecurso().size(); i++) {

							idInstitucion = respDetalleEventoDTO.getRecurso().get(i).getId_institucion();
							descripcion = respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
							idTipoMovimiento = respDetalleEventoDTO.getRecurso().get(i).getId_tipo_movimiento();
							idRecursoAsignado = respDetalleEventoDTO.getRecurso().get(i).getId_recurso_asignado();
							color = respDetalleEventoDTO.getRecurso().get(i).getCodigo_color();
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

						/* add listaInstitucion */
						listaInstitucion.add(idInstitucion);

					} catch (Exception e) {
						e.printStackTrace();
					}

					MensajeWs msw = new MensajeWs();

					msw.setUuid(parametrosDataDto.getUuid());
					msw.setFolio(resp.getFOLIO());
					msw.setIdInsAsignada(parametrosDataDto.getIdInsAsignada());
					msw.setIdInstitucion(""+idInstitucion);
//					msw.setIdInstitucion(parametrosDataDto.getIdInstitucion()); //TODO ??? probablmente esta bien
					msw.setTipoOperacion("ESTATUS-RECURSO-EVENTO");
					msw.setName(parametrosDataDto.getName());
					msw.setIdRecurso(parametrosDataDto.getIdRecurso());
					msw.setNombreUsuario(null);
					msw.setIdEvento(parametrosDataDto.getIdEvento());

					Mensaje message_ws = new Mensaje();
					message_ws.setIdInstitucion(idInstitucion);
					message_ws.setEstatus(null);
					message_ws.setIdEvento(Integer.parseInt(parametrosDataDto.getIdEvento()));
					message_ws.setIdRecurso(Integer.parseInt(parametrosDataDto.getIdRecurso()));
					message_ws.setTipoAccion("ELIMINAR-RECURSO");
					message_ws.setIdInsAsignada(Integer.parseInt(resp.getINST_ASIGNADA()));
					message_ws.setDeleteIncidente(null);

					msw.setMensaje(message_ws);

					MensajeWs msw2 = new MensajeWs();

					msw2.setUuid(parametrosDataDto.getUuid());
					msw2.setFolio(resp.getFOLIO());
					msw2.setTipoOperacion("MOVIMIENTO-RECURSO");
					msw2.setName(parametrosDataDto.getName());
					msw2.setIdRecurso(parametrosDataDto.getIdRecurso());
					msw2.setNombreUsuario(null);
					msw2.setIdEvento(parametrosDataDto.getIdEvento());

					Mensaje message_ws_2 = new Mensaje();

					message_ws_2.setIdRecurso(Integer.parseInt(parametrosDataDto.getIdRecurso()));
					message_ws_2.setIdRecursoAsignado(idRecursoAsignado);
					message_ws_2.setIdTipoMovimiento(idTipoMovimiento);
					message_ws_2.setIdInstitucion(idInstitucion);
					message_ws_2.setFolio(resp.getFOLIO());
					message_ws_2.setIdEvento(Integer.parseInt(parametrosDataDto.getIdEvento()));
					message_ws_2.setIdInstAsignada(Integer.parseInt(resp.getINST_ASIGNADA()));
					message_ws_2.setCodigoColor(color);
					message_ws_2.setDescripcion(descripcion);

					msw2.setMensaje(message_ws_2);

					parametrosDataDto.setMensajeWS(new Gson().toJson(msw));
					parametrosDataDto.setMensajeWS2(new Gson().toJson(msw2));

					logger.info("BACK MWS1 LIBERACION /retiroRecursoEvento:" + parametrosDataDto.getMensajeWS());
					logger.info("BACK MWS2 LIBERACION /retiroRecursoEvento:" + parametrosDataDto.getMensajeWS2());

					try {
						this.recursosAsignadosRetiroEventoServiceImpl.enviaMensajeWS(parametrosDataDto.getMensajeWS(), resp);
					} catch (Exception e) {
						e.printStackTrace();
					}

					try {
						this.recursosAsignadosRetiroEventoServiceImpl.enviaMensajeWS(parametrosDataDto.getMensajeWS2(), null);
					} catch (Exception e) {
						e.printStackTrace();
					}
					

					try {
						
						notificacionEstatusUnidadSiga=new NotificacionEstatusUnidadSiga
								(parametrosDataDto.getUuid(),
								 parametrosDataDto.getIdRecurso(),
								 resp.getNOMBRE_RECURSO(),								 
								 "PICKUP", 
								  nombre_tipo_recurso,
								 estatusRecurso);
									
						

						this.notificarSigaEstusUnidad();
					
						
						
					}catch( Exception e ) {
						
					}

				} // fin del segundo if (banderas)

			} // fin del primer if (resp)

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;
	}
	
	  private void notificarSigaEstusUnidad() {
	    	try {
	    		//gger.info("PARA NOTIF PUSH Estaus EN SIGA : "+new Gson().toJson(notificacionEstatusUnidadSiga));
	    		clienteWeb.notificarSigaEstatusUnidad (this.notificacionEstatusUnidadSiga);
				
			}catch(Exception e) {
				
			}

	    }


}
