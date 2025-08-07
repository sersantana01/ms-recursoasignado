package com.promad.recursoasignado.multitasks;

 
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.google.gson.Gson; 
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.Items;
import com.promad.recursoasignado.dto.JsonRespEventoFolioDTO;
import com.promad.recursoasignado.dto.NotificacionEstatusUnidadSiga;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoEventoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.ResponseParamBD;
import com.promad.recursoasignado.dto.ResponseParamsItems;
import com.promad.recursoasignado.dto.UnidadAtencionDTO;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.form.FormGetParamsBDDTO;
import com.promad.recursoasignado.form.FormInsertRecursoAsig;
import com.promad.recursoasignado.service.RecursosAsignadosServiceImpl;

import reactor.core.publisher.Mono;

public class RecursoAsignadoCaminoEventoMessage extends Thread {

	private Logger logger = LoggerFactory.getLogger(RecursoAsignadoCaminoEventoMessage.class);

	private ClienteWeb clienteWeb;

	private RecursosAsignadosServiceImpl recursosAsignadosServiceImpl;

	private String nombreMS;

	private String despacho;

	private String detalle_recurso_evento;

	private String telefonista;

	private String ultima_sesion;

	private ResponseMovimientosRecursoDto resp;

	private FormInsertRecursoAsig parametrosDataDto;
	
	private String cadEstatusUnidadUrl;

	
	
	private Boolean bandera;
    private volatile String mensajeWs1;
    private volatile String mensajeWs2;
    
    private NotificacionEstatusUnidadSiga notificacionEstatusUnidadSiga;
    
    
    

	public RecursoAsignadoCaminoEventoMessage(Logger logger, ClienteWeb clienteWeb,
			RecursosAsignadosServiceImpl recursosAsignadosServiceImpl, String nombreMS, String despacho,
			String detalle_recurso_evento, String telefonista, String ultima_sesion, ResponseMovimientosRecursoDto resp,
			FormInsertRecursoAsig parametrosDataDto, String cadEstatusUnidadUrl, Boolean bandera) {
		super();
		this.logger = logger;
		this.clienteWeb = clienteWeb;
		this.recursosAsignadosServiceImpl = recursosAsignadosServiceImpl;
		this.nombreMS = nombreMS;
		this.despacho = despacho;
		this.detalle_recurso_evento = detalle_recurso_evento;
		this.telefonista = telefonista;
		this.ultima_sesion = ultima_sesion;
		this.resp = resp;
		this.parametrosDataDto = parametrosDataDto;
		this.cadEstatusUnidadUrl = cadEstatusUnidadUrl;
		this.bandera=bandera;
	}

	@Override
	public void run() {

		try {
			Gson gs = new Gson();
			
			if (resp.getINSERTADO() != null && resp.getINSERTADO().equals("1")) {

				// MENSAJE A WEBSOCKET
//				if (parametrosDataDto.getMensajeWS() == null && parametrosDataDto.getMensajeWS2() == null
//						&& !parametrosDataDto.isNotificacionInterop()) {
				
				logger.info("| UUidOrigen |");
				logger.info(""+parametrosDataDto.getUuidOrigen());
				
//				if (parametrosDataDto.getUuidOrigen() == null) {


					/* datos del recurso evento */
					String folio = null, descripcion = null, nombreRecurso = null, codigoColor = null, icono = null, nombre_tipo_recurso="";
					Integer idInsitucion = 0;
					List<Integer> listaInstitucion = new ArrayList<Integer>();
					List<String> listaZp = new ArrayList<String>();


					/* obtiene listasZP */
					try {

						String jsonResponseZP = null;

						ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
						parametrosDataDTO.setNombrePaquete(despacho);
						parametrosDataDTO.setNombreStoreProcedure(detalle_recurso_evento);
						parametrosDataDTO.setNombreMs(nombreMS);
						List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
						listaParametros.add(getParametro("uuid", "int", parametrosDataDto.getUuid()));

						if (parametrosDataDto.getIdEvento() != null) {
							listaParametros.add(getParametro("id_evento", "int", parametrosDataDto.getIdEvento()));
						}
						if (parametrosDataDto.getIdRecurso() != null) {
							listaParametros.add(getParametro("id_recurso", "int", parametrosDataDto.getIdRecurso()));
						}

						parametrosDataDTO.setParam(listaParametros);
						jsonResponseZP = clienteWeb.getRequestDataQ(parametrosDataDTO);

						ResponseDetalleRecursoEventoDTO respDetalleEventoDTO = new Gson().fromJson(jsonResponseZP,
								ResponseDetalleRecursoEventoDTO.class);

						logger.info(" | JSON RESP detalle recurso en RecursoAsignadoCaminoEvento |");
						logger.info(new Gson().toJson(respDetalleEventoDTO));
						
						// datos del recurso
						for (int i = 0; i < respDetalleEventoDTO.getRecurso().size(); i++) {

							idInsitucion = respDetalleEventoDTO.getRecurso().get(i).getId_institucion();
							folio = respDetalleEventoDTO.getRecurso().get(i).getFolio();
							descripcion = respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
							nombreRecurso = respDetalleEventoDTO.getRecurso().get(i).getNombre_recurso();
							
							codigoColor = respDetalleEventoDTO.getRecurso().get(i).getCodigo_color();
							icono = respDetalleEventoDTO.getRecurso().get(i).getIcono();
							nombre_tipo_recurso=respDetalleEventoDTO.getRecurso().get(i).getNombre_tipo_recurso();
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

						listaParametros.add(
								getParametro("id_usuario", "int", Integer.parseInt(parametrosDataDto.getCreadoPor())));
						parametrosDataDTO.setParam(listaParametros);

						jsonResponseUsuario = clienteWeb.getRequestDataQ(parametrosDataDTO);

						Gson gs2 = new Gson();
						Items items = gs2.fromJson(jsonResponseUsuario, Items.class);

						String idUsuarioSesion = null;
						String cuenta = null;

						for (int i = 0; i < items.getItems().size(); i++) {
							idUsuarioSesion = items.getItems().get(i).getId_usuario_sesion();
							cuenta = items.getItems().get(i).getCuenta();
						}
						
						MensajeWs msw = new MensajeWs();
						
						listaInstitucion.add(parametrosDataDto.getIdInstitucion());

						/* mensajeWS */
						msw.setUuid(parametrosDataDto.getUuid());
						msw.setFolio(folio);
//						msw.setFolio(parametrosDataDto.getFolio());
						//msw.setListaInstitucion(listaInstitucion);
						//msw.setListaZp(listaZp);
						msw.setTipoOperacion("MOVIMIENTO-RECURSO");
						//msw.setName(idUsuarioSesion);
						msw.setIdRecurso(parametrosDataDto.getIdRecurso());
						msw.setNombreUsuario(cuenta);
						msw.setIdEvento(parametrosDataDto.getIdEvento());

						/* mensaje */
						Mensaje mensaje1 = new Mensaje();
						mensaje1.setCodigoColor(codigoColor);
//						mensaje1.setCodigoColor(parametrosDataDto.getCodigoColor());
						mensaje1.setDescripcion(descripcion);
//						mensaje1.setDescripcion(resp.getNOM_MOVIMIENTO());
						mensaje1.setFolio(folio);
//						mensaje1.setFolio(parametrosDataDto.getFolio());
						mensaje1.setIdEvento(Integer.parseInt(parametrosDataDto.getIdEvento()));
						mensaje1.setIdInstAsignada(Integer.parseInt(parametrosDataDto.getIdInstAsignada()));
						mensaje1.setIdRecurso(Integer.parseInt(parametrosDataDto.getIdRecurso()));
						mensaje1.setIdInstitucion(idInsitucion);
//						mensaje1.setIdInstitucion(parametrosDataDto.getIdInstitucion());

						mensaje1.setBanderaConfirmado(!bandera);
						mensaje1.setConfirmado(!bandera);

						msw.setMensaje(mensaje1);

						/* mensajeWS2 */
						MensajeWs msw2 = new MensajeWs();

						msw2.setUuid(parametrosDataDto.getUuid());
						msw2.setFolio(folio);
//						msw2.setFolio(parametrosDataDto.getFolio());
						//msw2.setName(idUsuarioSesion);
						msw2.setTipoOperacion("RECURSO-ASIGNADO");
						//msw2.setListaInstitucion(listaInstitucion);
						//msw2.setListaZp(listaZp);
						msw2.setIdRecurso(parametrosDataDto.getIdRecurso());
						msw2.setNombreUsuario(cuenta);

						Mensaje mensaje2 = new Mensaje();
						mensaje2.setIdEvento(Integer.parseInt(parametrosDataDto.getIdEvento()));
						mensaje2.setIdRecurso(Integer.parseInt(parametrosDataDto.getIdRecurso()));
						mensaje2.setNombreMovimiento("CAMINO_EVENTO");
//						mensaje2.setNombreMovimiento(parametrosDataDto.getNombreMovimiento());
						mensaje2.setNombreRecurso(nombreRecurso);
//						mensaje2.setNombreRecurso(parametrosDataDto.getNombreRecurso());
						mensaje2.setIdInstitucion(idInsitucion);
//						mensaje2.setIdInstitucion(parametrosDataDto.getIdInstitucion());
						mensaje2.setIdInstAsignada(Integer.parseInt(parametrosDataDto.getIdInstAsignada()));
						mensaje2.setIcono(icono);
//						mensaje2.setIcono(parametrosDataDto.getIcono());
						mensaje2.setUuid(Integer.parseInt(parametrosDataDto.getUuid()));
						mensaje2.setCodigoColor(codigoColor);
//						mensaje2.setCodigoColor(parametrosDataDto.getCodigoColor());
						mensaje2.setBanderaConfirmado(!bandera);
						mensaje2.setConfirmado(!bandera);
						
						msw2.setMensaje(mensaje2);

						parametrosDataDto.setMensajeWS(new Gson().toJson(msw));
						parametrosDataDto.setMensajeWS2(new Gson().toJson(msw2));

						logger.info("BACK MSG M1:" + parametrosDataDto.getMensajeWS());
						logger.info("BACK MSG M2:" + parametrosDataDto.getMensajeWS2());
						
						mensajeWs1=parametrosDataDto.getMensajeWS();
						mensajeWs2=parametrosDataDto.getMensajeWS2();
						

					} catch (Exception e) {
						e.printStackTrace();
					}

					try {
						this.recursosAsignadosServiceImpl.enviaMensajeWS(parametrosDataDto.getMensajeWS(), resp);
					} catch (Exception e) {
						e.printStackTrace();
					}

					try {
						this.recursosAsignadosServiceImpl.enviaMensajeWS(parametrosDataDto.getMensajeWS2(), null);
					} catch (Exception e) {
						e.printStackTrace();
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

					listaParametros.add(getParametro("uuid", "int", parametrosDataDto.getUuid()));
					listaParametros.add(getParametro("id_evento", "int", parametrosDataDto.getIdEvento()));
					listaParametros.add(getParametro("folio", "int", parametrosDataDto.getFolio()));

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

					uatDTO.setEstatusUnidad(resp.getNOM_MOVIMIENTO());
					uatDTO.setFecha(resp.getFECHA_MOVIMIENTO());
					uatDTO.setFolio(parametrosDataDto.getFolio());
					uatDTO.setIdEvento(Integer.parseInt(parametrosDataDto.getIdEvento()));
					uatDTO.setIdInstitucionAsignada(Integer.parseInt(parametrosDataDto.getIdInstAsignada()));
					uatDTO.setIdRecurso(Integer.parseInt(parametrosDataDto.getIdRecurso()));
					uatDTO.setMotivo(motivo);
					uatDTO.setNombreRecurso(parametrosDataDto.getNombreRecurso());
					uatDTO.setPrioridad(prioridad);
					uatDTO.setIdInstitucion(Integer.parseInt(resp.getNUM_INSTITUCION()));

					logger.info("PARA NOTIF PUSH CAMINO A EVENTO: " + new Gson().toJson(uatDTO));
					
					notificacionEstatusUnidadSiga=new NotificacionEstatusUnidadSiga
							(parametrosDataDto.getUuid(), 
							 uatDTO.getIdRecurso()+"", 
							 uatDTO.getNombreRecurso(), 
							 "PICKUP", 
							 nombre_tipo_recurso,
							 uatDTO.getEstatusUnidad());
					////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
					String jsonparams=null;
					try {
						FormGetParamsBDDTO form = new FormGetParamsBDDTO();			
						form.setClave("APP_MEDICAS");
						jsonparams=this.clienteWeb.getParamsBD(form).block();
						
						System.out.println(jsonparams);
					}catch(Exception e) {
						e.printStackTrace();
						
					}
					
					ResponseParamsItems respParams = new Gson().fromJson(jsonparams, ResponseParamsItems.class);
					
					if(respParams.getItems()== null ||respParams.getItems().size()>0 ) {

						ResponseParamBD paramProtocoloMedios = respParams.getItems().get(0);
						System.out.println(new Gson().toJson(paramProtocoloMedios.getValor()));
						
						if(paramProtocoloMedios.getValor() !=null && paramProtocoloMedios.getValor()!="") {
							
							List<String> listMedicas = new ArrayList<String>(Arrays.asList(paramProtocoloMedios.getValor().split(",")));
							
							
							boolean flagPush=false;
							
							
							for(String idMedica : listMedicas) {
								
								 if(idMedica.equals(resp.getNUM_INSTITUCION())) {
									flagPush=true;
									break;
								} 
								
							}
							
							if(flagPush) { 
								try {

									logger.info("----------------------------------------SE INTENTARA ENVIAR PUSH A API EXTERNA------------------------ "  );
								     clienteWeb.getRequestCadEstatusUnidadAtencionDTO(uatDTO);
								} catch (Exception e) {
									// TODO: handle exception
								}  								
							}  
						
						} 
						
					}
					
					///////////////////////////////////////////////////////////////

					// idUsuario , request, response, uuidOrigen, idTipoLog, url
					this.recursosAsignadosServiceImpl.insertaLogTemporales(null, gs.toJson(uatDTO), gs.toJson(jsonRespCad), parametrosDataDto.getUuid(),
							"3", cadEstatusUnidadUrl);

				} catch (Exception e) {
					e.printStackTrace();
				}
				
				try {
					clienteWeb.notificarSigaEstatusUnidad (this.notificacionEstatusUnidadSiga);
					
				}catch(Exception e) {
					e.printStackTrace();
				}


			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;

	}
	

    public String getMensajeWs1() {
        return mensajeWs1;
    }
    public String getMensajeWs2() {
        return mensajeWs2;
    }

}
