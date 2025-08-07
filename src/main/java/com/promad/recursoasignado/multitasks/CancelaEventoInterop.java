package com.promad.recursoasignado.multitasks;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.RecursoIncidenteNoAtendidoDTO;
import com.promad.recursoasignado.form.FormActualizaSiga;
import com.promad.recursoasignado.service.InterOperabilidadService;

public class CancelaEventoInterop extends Thread {

	private Logger logger = LoggerFactory.getLogger(CancelaEventoInterop.class);

	private RecursoIncidenteNoAtendidoDTO dto;

	private InterOperabilidadService interOperabilidadService;

	private ClienteWeb clienteWeb;

	private String mensajeriaUrl;

	private String cancelaSiga;

	public CancelaEventoInterop(Logger logger, RecursoIncidenteNoAtendidoDTO dto,
			InterOperabilidadService interOperabilidadService, ClienteWeb clienteWeb, String mensajeriaUrl,
			String cancelaSiga) {
		super();
		this.logger = logger;
		this.dto = dto;
		this.interOperabilidadService = interOperabilidadService;
		this.clienteWeb = clienteWeb;
		this.mensajeriaUrl = mensajeriaUrl;
		this.cancelaSiga = cancelaSiga;
	}

	@Override
	public void run() {
		try {
			Gson gson = new Gson();
			FormActualizaSiga form = new FormActualizaSiga();

			form.setFolio(dto.getFolio());
			form.setUuidOrigen(dto.getUuid().toString());

			String respSiga = clienteWeb.getRequestDataVariable(gson.toJson(form), mensajeriaUrl + cancelaSiga);

			logger.info("SIGA ACTUALIZA:" + respSiga);

			try {

				interOperabilidadService.notificarCierreEvento(dto);
			} catch (Exception e) {
				e.printStackTrace();

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
