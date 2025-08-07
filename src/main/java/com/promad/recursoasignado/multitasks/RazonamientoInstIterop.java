package com.promad.recursoasignado.multitasks;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.dto.recurso.RespuestaRazonInstDTO;
import com.promad.recursoasignado.form.FormInsertRazonamientoInstitucion;
import com.promad.recursoasignado.service.IInterOperabilidadService;

public class RazonamientoInstIterop extends Thread {

	private Logger logger = LoggerFactory.getLogger(RazonamientoInstIterop.class);

	private FormInsertRazonamientoInstitucion parametros;

	private IInterOperabilidadService iInterOperabilidadService;

	private RespuestaRazonInstDTO respuestaRazonInstDTO;

	public RazonamientoInstIterop(Logger logger, FormInsertRazonamientoInstitucion parametros,
			IInterOperabilidadService iInterOperabilidadService, RespuestaRazonInstDTO respuestaRazonInstDTO) {
		super();
		this.logger = logger;
		this.parametros = parametros;
		this.iInterOperabilidadService = iInterOperabilidadService;
		this.respuestaRazonInstDTO = respuestaRazonInstDTO;
	}

	@Override
	public void run() {

		try {

			InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(null, parametros.getIdEvento(),
					parametros.getIdInstitucionAsignada(), parametros.getUuid(), parametros.getUuidOrigen(), null, null,
					null, parametros.getParteInformativo(),respuestaRazonInstDTO.getFECHA_RAZONAMIENTO());
			this.iInterOperabilidadService.notificarInteroperabilidadRazonamientoInstitucion(json);

		} catch (Exception e) {

			e.printStackTrace();

		}
	}

}
