package com.promad.recursoasignado.multitasks;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.promad.recursoasignado.dto.JsonResponseIncidenteNoAtendidoDTO;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.RecursoIncidenteNoAtendidoDTO;
import com.promad.recursoasignado.dto.ws.MensajeCancelaEvento;
import com.promad.recursoasignado.dto.ws.MensajeCancelaEventoWs;
import com.promad.recursoasignado.service.impl.RecursoIncidenteNoAsigandoServiceImpl;

public class CancelarEventoMessage extends Thread {

	private Logger logger = LoggerFactory.getLogger(CancelarEventoMessage.class);

	private RecursoIncidenteNoAtendidoDTO dto;

	private JsonResponseIncidenteNoAtendidoDTO responseBD;

	private RecursoIncidenteNoAsigandoServiceImpl recursoIncidenteNoAsigandoServiceImpl;

	private List<Integer> listaInstitucion;
	
	private List<Integer> listaZp;

	public CancelarEventoMessage(Logger logger, RecursoIncidenteNoAtendidoDTO dto,
			JsonResponseIncidenteNoAtendidoDTO responseBD,
			RecursoIncidenteNoAsigandoServiceImpl recursoIncidenteNoAsigandoServiceImpl, List<Integer> listaInstitucion,
			List<Integer> listaZp) {
		super();
		this.logger = logger;
		this.dto = dto;
		this.responseBD = responseBD;
		this.recursoIncidenteNoAsigandoServiceImpl = recursoIncidenteNoAsigandoServiceImpl;
		this.listaInstitucion = listaInstitucion;
		this.listaZp = listaZp;
	}

	@Override
	public void run() {
		try {


			// Se construye el mensaje para cancelar evento

			MensajeCancelaEvento mensajeCancelaEvento = new MensajeCancelaEvento();
			mensajeCancelaEvento.setName(null);
			mensajeCancelaEvento.setNombreUsuario(responseBD.getCUENTA());
			mensajeCancelaEvento.setUuid(dto.getUuid().toString());
			mensajeCancelaEvento.setFolio(null);
			mensajeCancelaEvento.setListaZp(listaZp);
			mensajeCancelaEvento.setListaInstitucion(listaInstitucion);
			mensajeCancelaEvento.setPuerto("8095");
			mensajeCancelaEvento.setEndPoint("eventos/grid");
			mensajeCancelaEvento.setTipoOperacion("CANCELAR-EVENTO");

			MensajeCancelaEventoWs mensajeCancelaEventoWs = new MensajeCancelaEventoWs();
			mensajeCancelaEventoWs.setIdEvento(dto.getIdEvento().toString());
			mensajeCancelaEventoWs.setIdInstitucion(dto.getIdInstitucion().toString());
			mensajeCancelaEventoWs.setIdInstitucionAsignada(responseBD.getID_INSTITUCION_ASIGNADA());
			mensajeCancelaEvento.setMensaje(mensajeCancelaEventoWs);

			/* Se construyen los mensajes */
			dto.setMensajeWS(new Gson().toJson(mensajeCancelaEvento));

			logger.info("BACK M1:" + dto.getMensajeWS());

			try {

				logger.info("... >>>> ENVIA MENSAJE WS CANCELA EVENTO <<<<< ....");

				this.recursoIncidenteNoAsigandoServiceImpl.enviaMensajeCancelaEventWS(dto.getMensajeWS(), responseBD);

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);

		return parametro;

	}

}
