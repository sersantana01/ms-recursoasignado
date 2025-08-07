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
import com.promad.recursoasignado.dto.ResponseAntesDeLiberarDTO;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoDTO;
import com.promad.recursoasignado.dto.ws.MensajeLiberarRecursoAntesERE;
import com.promad.recursoasignado.dto.ws.MensajeLiberarRecursoAntesMR;
import com.promad.recursoasignado.dto.ws.MensajeWsLiberarRecursoAntesERE;
import com.promad.recursoasignado.dto.ws.MensajeWsLiberarRecursoAntesMR;
import com.promad.recursoasignado.form.FormLiberarRecursoAntes;
import com.promad.recursoasignado.service.RecursosAsignadosLiberarAntesImpl;

public class liberarRecursoAntesMessage extends Thread {

	private Logger logger = LoggerFactory.getLogger(liberarRecursoAntesMessage.class);

	private ClienteWeb clienteWeb;

	private RecursosAsignadosLiberarAntesImpl recursosAsignadosLiberarAntesImpl;

	private String nombreMS;

	private String despacho;

	private String detalleRecurso;

	private ResponseAntesDeLiberarDTO resp;

	private FormLiberarRecursoAntes parametrosDataDto;
	private NotificacionEstatusUnidadSiga notificacionEstatusUnidadSiga;

	public liberarRecursoAntesMessage(Logger logger, ClienteWeb clienteWeb,
			RecursosAsignadosLiberarAntesImpl recursosAsignadosLiberarAntesImpl, String nombreMS, String despacho,
			String detalleRecurso, ResponseAntesDeLiberarDTO resp, FormLiberarRecursoAntes parametrosDataDto) {
		super();
		this.logger = logger;
		this.clienteWeb = clienteWeb;
		this.recursosAsignadosLiberarAntesImpl = recursosAsignadosLiberarAntesImpl;
		this.nombreMS = nombreMS;
		this.despacho = despacho;
		this.detalleRecurso = detalleRecurso;
		this.resp = resp;
		this.parametrosDataDto = parametrosDataDto;
	}

	@Override
	public void run() {

		try {
			String nombre_tipo_recurso="", nombreRecurso = "";
			 

			if (resp.getINSERTADO() != null && !resp.getINSERTADO().equals("0")) {

				logger.info("..:: ENTRA OBTIENE DATOS DEL RECURSO ::..");

				/* datos del recurso evento */
				String descripcion = null;
				String color = null;
				Integer idInstitucion = 0;
				Integer idTipoMovimiento = 0;
				Integer idRecursoAsignado = 0;

				/* listas */
				List<Integer> listaInstitucion = new ArrayList<Integer>();
				List<String> listaZp = new ArrayList<String>();

				try {

					String jsonRespDetalleRecuEvento = null;

					ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
					parametrosDataDTO.setNombrePaquete(despacho);
					parametrosDataDTO.setNombreStoreProcedure(detalleRecurso);
					parametrosDataDTO.setNombreMs(nombreMS);
					List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
					listaParametros.add(getParametro("uuid", "String", parametrosDataDto.getUuid()));
					listaParametros.add(getParametro("id_recurso", "Integer", parametrosDataDto.getIdRecurso()));

					parametrosDataDTO.setParam(listaParametros);
					jsonRespDetalleRecuEvento = clienteWeb.getRequestDataQ(parametrosDataDTO);

					ResponseDetalleRecursoDTO respDetalleEventoDTO = new Gson().fromJson(jsonRespDetalleRecuEvento,
							ResponseDetalleRecursoDTO.class);

					logger.info("Respuesta de detalle Recurso :" + new Gson().toJson(respDetalleEventoDTO));

					// datos del recurso
					for (int i = 0; i < respDetalleEventoDTO.getRecurso().size(); i++) {

						idInstitucion = respDetalleEventoDTO.getRecurso().get(i).getId_institucion();
						descripcion = respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
						idTipoMovimiento = respDetalleEventoDTO.getRecurso().get(i).getId_tipo_movimiento();
						idRecursoAsignado = respDetalleEventoDTO.getRecurso().get(i).getId_recurso_asignado();
						color = respDetalleEventoDTO.getRecurso().get(i).getCodigo_color();
						nombreRecurso = respDetalleEventoDTO.getRecurso().get(i).getNombre_recurso();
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

					/* add listaInstitucion */
					listaInstitucion.add(idInstitucion);

					/* Se forma mensajeerews para liberar recurso antes */

					MensajeWsLiberarRecursoAntesERE mwslra = new MensajeWsLiberarRecursoAntesERE();
					mwslra.setUuid(parametrosDataDto.getUuid().toString());
					mwslra.setFolio(resp.getFOLIO());
					mwslra.setListaInstitucion(listaInstitucion);
					mwslra.setListaZp(listaZp);
					mwslra.setTipoOperacion("ESTATUS-RECURSO-EVENTO");
					mwslra.setName(parametrosDataDto.getName());
					mwslra.setIdRecurso(parametrosDataDto.getIdRecurso().toString());
					mwslra.setNombreUsuario(resp.getCUENTA());
					mwslra.setIdEvento(parametrosDataDto.getIdEvento());

					MensajeLiberarRecursoAntesERE mlra = new MensajeLiberarRecursoAntesERE();
					mlra.setIdInstitucion(idInstitucion.toString());
					mlra.setEstatus(null);
					mlra.setIdEvento(parametrosDataDto.getIdEvento().toString());
					mlra.setIdRecurso(parametrosDataDto.getIdRecurso().toString());
					mlra.setTipoAccion("ELIMINAR-RECURSO");
					mlra.setIdInsAsignada(resp.getINSTITUCION_ASIGNADA());
					mlra.setDeleteIncidente(null);

					mwslra.setMensaje(mlra);

					parametrosDataDto.setMensajeEREWs(new Gson().toJson(mwslra));
					logger.info("Mensaje ESTATUS RECURSO EVENTO - liberar recursos antes de llegar:"
							+ parametrosDataDto.getMensajeEREWs());

					/* Se forma mensajemrws para liberar recurso antes */

					MensajeWsLiberarRecursoAntesMR mwslramr = new MensajeWsLiberarRecursoAntesMR();
					mwslramr.setUuid(parametrosDataDto.getUuid().toString());
					mwslramr.setFolio(resp.getFOLIO());
					mwslramr.setListaInstitucion(listaInstitucion);
					mwslramr.setListaZp(listaZp);
					mwslramr.setTipoOperacion("MOVIMIENTO-RECURSO");
					mwslramr.setName(parametrosDataDto.getName());
					mwslramr.setIdRecurso(parametrosDataDto.getIdRecurso().toString());
					mwslramr.setNombreUsuario(resp.getCUENTA());
					mwslramr.setIdEvento(parametrosDataDto.getIdEvento());

					MensajeLiberarRecursoAntesMR mlramr = new MensajeLiberarRecursoAntesMR();
					mlramr.setCodigoColor(color);
					mlramr.setDescripcion(descripcion);
					mlramr.setIdRecurso(parametrosDataDto.getIdRecurso().toString());
					mlramr.setIdRecursoAsignado(null);
					mlramr.setIdTipoMovimiento(idTipoMovimiento.toString());
					mlramr.setIdEvento("null");
					mlramr.setIdInstAsignada("null");
					mlramr.setFolio("null");
					mlramr.setIdInstitucion(idInstitucion.toString());

					mwslramr.setMensaje(mlramr);

					parametrosDataDto.setMensajeMRWs(new Gson().toJson(mwslramr));
					logger.info("Mensaje MOVIMIENTO-RECURSO - liberar recursos antes de llegar:"
							+ parametrosDataDto.getMensajeMRWs());

					try {
						this.recursosAsignadosLiberarAntesImpl.enviaMensajeWSERE(parametrosDataDto.getMensajeEREWs(),
								resp);
						this.recursosAsignadosLiberarAntesImpl.enviaMensajeWSMR(parametrosDataDto.getMensajeMRWs(),
								resp);
					} catch (Exception e) {
						e.printStackTrace();
					}
					

					notificacionEstatusUnidadSiga=new NotificacionEstatusUnidadSiga
							(parametrosDataDto.getUuid(), 
									parametrosDataDto.getIdRecurso()+"", 
									nombreRecurso, 
							        "PICKUP", 
							        nombre_tipo_recurso,
							 "RECURSO DISPONIBLE");

					this.notificarSigaEstusUnidad();

				} catch (Exception e) {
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
	
    private void notificarSigaEstusUnidad() {
    	try {
    		//gger.info("PARA NOTIF PUSH Estaus EN SIGA : "+new Gson().toJson(notificacionEstatusUnidadSiga));
    		clienteWeb.notificarSigaEstatusUnidad (this.notificacionEstatusUnidadSiga);
			
		}catch(Exception e) {
			
		}

    }

}
