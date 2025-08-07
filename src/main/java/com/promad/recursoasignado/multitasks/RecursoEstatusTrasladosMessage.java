package com.promad.recursoasignado.multitasks;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.EntradaSalidaInstitucionesDTO;
import com.promad.recursoasignado.dto.NotificacionEstatusUnidadSiga;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.service.IEntradaSalidaInstitucionesService;

public class RecursoEstatusTrasladosMessage extends Thread {

	private Logger logger = LoggerFactory.getLogger(RecursoEstatusTrasladosMessage.class);

	private EntradaSalidaInstitucionesDTO dto;

	private ResponseMovimientosRecursoDto resp;

	private ClienteWeb clienteWeb;

	private String nombreMS;

	private IEntradaSalidaInstitucionesService iEntradaSalidaInstitucionesService;
	private NotificacionEstatusUnidadSiga notificacionEstatusUnidadSiga;
	    
	    

	public RecursoEstatusTrasladosMessage(Logger logger, EntradaSalidaInstitucionesDTO dto,
			ResponseMovimientosRecursoDto resp, ClienteWeb clienteWeb, String nombreMS,
			IEntradaSalidaInstitucionesService iEntradaSalidaInstitucionesService) {
		super();
		this.logger = logger;
		this.dto = dto;
		this.resp = resp;
		this.clienteWeb = clienteWeb;
		this.nombreMS = nombreMS;
		this.iEntradaSalidaInstitucionesService = iEntradaSalidaInstitucionesService;
	}

	@Override
	public void run() {
		try {

			/* datos del recurso evento */
			String descripcion = null, color = null,estatusRecurso="",  nombre_tipo_recurso="", nombre_recurso="";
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
				listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
				listaParametros.add(getParametro("id_recurso", "Integer", dto.getIdRecurso()));

				parametrosDataDTO.setParam(listaParametros);
				jsonRespDetalleRecuEvento = clienteWeb.getRequestDataQ(parametrosDataDTO);

				ResponseDetalleRecursoDTO respDetalleEventoDTO = new Gson().fromJson(jsonRespDetalleRecuEvento,
						ResponseDetalleRecursoDTO.class);

				logger.info("actualizarRecursoEstatusTraslados despacho/detalle_recurso");
				logger.info("el JSOn :" + new Gson().toJson(respDetalleEventoDTO));

				// datos del recurso
				for (int i = 0; i < respDetalleEventoDTO.getRecurso().size(); i++) {

					idInstitucion = respDetalleEventoDTO.getRecurso().get(i).getId_institucion();
					descripcion = respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
					idTipoMovimiento = respDetalleEventoDTO.getRecurso().get(i).getId_tipo_movimiento();
					idRecursoAsignado = respDetalleEventoDTO.getRecurso().get(i).getId_recurso_asignado();
					color = respDetalleEventoDTO.getRecurso().get(i).getCodigo_color();
					nombre_tipo_recurso=respDetalleEventoDTO.getRecurso().get(i).getNombre_tipo_recurso();
					estatusRecurso = respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
					nombre_recurso= respDetalleEventoDTO.getRecurso().get(i).getNombre_recurso();
					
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
				
				notificacionEstatusUnidadSiga=new NotificacionEstatusUnidadSiga
						(dto.getUuid()+"",
						dto.getIdRecurso().toString()+"",
						 resp.getNOMBRE_RECURSO(),								 
						 "PICKUP", 
						  nombre_tipo_recurso,
						 estatusRecurso);
							
				
				

			} catch (Exception e) {
				e.printStackTrace();
			}

			MensajeWs msw = new MensajeWs();

			msw.setUuid(dto.getUuid().toString());
			msw.setListaInstitucion(listaInstitucion);
			msw.setListaZp(listaZp);
			msw.setTipoOperacion("MOVIMIENTO-RECURSO");
			msw.setName(null);
			msw.setIdRecurso(dto.getIdRecurso().toString());
			msw.setNombreUsuario(null);
			msw.setIdEvento(dto.getIdEvento().toString());

			Mensaje message_ws = new Mensaje();
			message_ws.setCodigoColor(color);
			if (descripcion.equalsIgnoreCase("TRASLADO PERSONAS")) {
				message_ws.setDescripcion("SALIDA INSTITUCION TRASLADO");
			} else {
				message_ws.setDescripcion(descripcion);
			}
			message_ws.setIdRecurso(dto.getIdRecurso());
			message_ws.setIdTipoMovimiento(idTipoMovimiento);
			message_ws.setIdEvento(dto.getIdEvento());
			message_ws.setIdRecursoAsignado(idRecursoAsignado);
			message_ws.setIdInstitucion(idInstitucion);

			msw.setMensaje(message_ws);

			dto.setMensajeWS(new Gson().toJson(msw));

			logger.info("BACK MWS1 /actualizarRecursoEstatusTraslados:" + dto.getMensajeWS());

			try {
				this.iEntradaSalidaInstitucionesService.enviaMensajeWS(dto.getMensajeWS(), resp);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			try {
				clienteWeb.notificarSigaEstatusUnidad (this.notificacionEstatusUnidadSiga);
				
			}catch(Exception e) {
				e.printStackTrace();
			}



		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;
	}

}

