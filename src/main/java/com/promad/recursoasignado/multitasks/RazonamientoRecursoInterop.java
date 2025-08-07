package com.promad.recursoasignado.multitasks;

import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.form.FormInsertRazonamientoRecurso;
import com.promad.recursoasignado.service.IInterOperabilidadService;

public class RazonamientoRecursoInterop extends Thread {

	private ResponseMovimientosRecursoDto res;

	private IInterOperabilidadService iInterOperabilidadService;

	private FormInsertRazonamientoRecurso parametros;

	public RazonamientoRecursoInterop(ResponseMovimientosRecursoDto res,
			IInterOperabilidadService iInterOperabilidadService, FormInsertRazonamientoRecurso parametros) {
		super();
		this.res = res;
		this.iInterOperabilidadService = iInterOperabilidadService;
		this.parametros = parametros;
	}

	@Override
	public void run() {
		try {

			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {

				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(parametros.getIdRecurso(),
						parametros.getIdEvento(), null, parametros.getUuid(), parametros.getUuidOrigen(), null, null,
						res.getID_RECURSO_ASG_12());
				json.setObservacion(parametros.getObservaciones());
				json.setIdTipoCierre(parametros.getIdTipoCierre());
				this.iInterOperabilidadService.notificarInteroperavilidadRetiroEvento(json);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
