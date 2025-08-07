package com.promad.recursoasignado.multitasks;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.NotificacionEstatusUnidadSiga;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoEventoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.SalidaRecursoPuntoFijoDTO;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.service.impl.SalidaRecursoPuntoFijoServiceImpl;

public class MovimientoEnInstitucionMessage extends Thread {

	private Logger logger = LoggerFactory.getLogger(MovimientoEnInstitucionMessage.class);

	private ResponseMovimientosRecursoDto resp;

	private SalidaRecursoPuntoFijoDTO dto;

	private ClienteWeb clienteWeb;

	private String despacho;

	private String nombreMS;

	private String detalle_recurso_evento;

	private SalidaRecursoPuntoFijoServiceImpl salidaRecursoPuntoFijoServiceImpl;
	private NotificacionEstatusUnidadSiga notificacionEstatusUnidadSiga;

	public MovimientoEnInstitucionMessage(Logger logger, ResponseMovimientosRecursoDto resp,
			SalidaRecursoPuntoFijoDTO dto, ClienteWeb clienteWeb, String despacho, String nombreMS,
			String detalle_recurso_evento, SalidaRecursoPuntoFijoServiceImpl salidaRecursoPuntoFijoServiceImpl) {
		super();
		this.logger = logger;
		this.resp = resp;
		this.dto = dto;
		this.clienteWeb = clienteWeb;
		this.despacho = despacho;
		this.nombreMS = nombreMS;
		this.detalle_recurso_evento = detalle_recurso_evento;
		this.salidaRecursoPuntoFijoServiceImpl = salidaRecursoPuntoFijoServiceImpl;
	}

	@Override
	public void run() {
		try {

			if (resp.getINSERTADO() != null && resp.getINSERTADO().equals("1")) {

				/* datos del recurso evento */
				String folio = null, descripcion = null, color = null, nombre_tipo_recurso="", nombreRecurso = "", estatusRecurso="";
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
					listaParametros.add(getParametro("uuid", "String", dto.getUuid()));

					if (dto.getIdEvento() != null) {
						listaParametros.add(getParametro("id_evento", "Integer", dto.getIdEvento()));
					}
					if (dto.getIdRecurso() != null) {
						listaParametros.add(getParametro("id_recurso", "Integer", dto.getIdRecurso()));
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
						idRecursoAsignado = respDetalleEventoDTO.getRecurso().get(i).getId_recurso_asignado();
						color = respDetalleEventoDTO.getRecurso().get(i).getCodigo_color();
						nombreRecurso = respDetalleEventoDTO.getRecurso().get(i).getNombre_recurso();
						nombre_tipo_recurso=respDetalleEventoDTO.getRecurso().get(i).getNombre_tipo_recurso();
						estatusRecurso=respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
						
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

				/* mensajeWS En intitucion */
				msw.setUuid(dto.getUuid());
				msw.setFolio(folio);
				msw.setListaInstitucion(listaInstitucion);
				msw.setListaZp(listaZp);
				msw.setTipoOperacion("MOVIMIENTO-RECURSO");
				msw.setName(null);
				msw.setIdRecurso(dto.getIdRecurso().toString());
				msw.setNombreUsuario(null);
				msw.setIdEvento(dto.getIdEvento().toString());

				Mensaje message_ws = new Mensaje();
				message_ws.setCodigoColor(color);
				message_ws.setDescripcion(descripcion);
				message_ws.setIdRecurso(dto.getIdRecurso());
				message_ws.setIdTipoMovimiento(idTipoMovimiento);
				message_ws.setIdRecursoAsignado(idRecursoAsignado);
				message_ws.setIdInstitucion(idInstitucion);
				message_ws.setIdEvento(dto.getIdEvento());
				message_ws.setIdInstAsignada(dto.getIdInstitucionAsignada());
				message_ws.setFolio(folio);

				msw.setMensaje(message_ws);

				dto.setMensajeWS(new Gson().toJson(msw));

				logger.info("BACK MWS1 /movimientoEnInstitucion:" + dto.getMensajeWS());

				try {
					this.salidaRecursoPuntoFijoServiceImpl.enviaMensajeWS(dto.getMensajeWS(), resp);
				} catch (Exception e) {
					e.printStackTrace();
				}
				
				notificacionEstatusUnidadSiga=new NotificacionEstatusUnidadSiga
						(dto.getUuid(), 
								dto.getIdRecurso()+"", 
								nombreRecurso, 
						        "PICKUP", 
						        nombre_tipo_recurso,
						        estatusRecurso);

				this.notificarSigaEstusUnidad();

			} // fin del if resp

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);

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
