package com.promad.recursoasignado.multitasks;

import com.promad.recursoasignado.dto.EntradaSalidaInstitucionesDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.service.IInterOperabilidadService;

public class RecursoEstatusTrasladosItop extends Thread {

	private EntradaSalidaInstitucionesDTO dto;

	private IInterOperabilidadService iInterOperabilidadService;

	private ResponseMovimientosRecursoDto res;

	public RecursoEstatusTrasladosItop(EntradaSalidaInstitucionesDTO dto,
			IInterOperabilidadService iInterOperabilidadService, ResponseMovimientosRecursoDto res) {
		super();
		this.dto = dto;
		this.iInterOperabilidadService = iInterOperabilidadService;
		this.res = res;
	}

	@Override
	public void run() {
		try {

			InterRecurso interRecurso = this.iInterOperabilidadService.obtenerObjetoInter(dto.getIdRecurso().toString(),
					dto.getIdEvento().toString(), null, dto.getUuid().toString(), dto.getUuidOrigen(), null, null,
					res.getID_RECURSO_ASG_12());
			iInterOperabilidadService.notificarInteroperavilidadActualizarRecursoEstatusTraslados(interRecurso);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

