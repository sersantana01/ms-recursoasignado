package com.promad.recursoasignado.multitasks;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.promad.recursoasignado.dto.EntradaSalidaInstitucionesDTO;
import com.promad.recursoasignado.service.IInterOperabilidadService;

public class EntradaSalidaInstInterop extends Thread {

	private Logger logger = LoggerFactory.getLogger(EntradaSalidaInstInterop.class);

	private EntradaSalidaInstitucionesDTO dto;

	private IInterOperabilidadService iInterOperabilidadService;

	public EntradaSalidaInstInterop(Logger logger, EntradaSalidaInstitucionesDTO dto,
			IInterOperabilidadService iInterOperabilidadService) {
		super();
		this.logger = logger;
		this.dto = dto;
		this.iInterOperabilidadService = iInterOperabilidadService;
	}

	@Override
	public void run() {
		try {

			logger.info("==####////-> ENVIANDO A INTEROPERABILIDAD actualizarEntradaSalidaInstituciones <-\\\\####==");
			logger.info(new Gson().toJson(dto));
			this.iInterOperabilidadService.notificarSigaEstusUnidad(dto.getUuidOrigen(), dto.getIdRecurso()+"", dto.getIdEvento()+"");
			
			this.iInterOperabilidadService.entradaSalidaInstituciones(dto);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
