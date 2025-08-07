package com.promad.recursoasignado.multitasks;

import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.form.FormLiberarRecursoAntes;
import com.promad.recursoasignado.service.IInterOperabilidadService;

public class liberarRecursoAntesInterop extends Thread{
	
	private ResponseMovimientosRecursoDto res;
	
	private FormLiberarRecursoAntes parametros;
	
	private IInterOperabilidadService iInterOperabilidadService;
	
	
	public liberarRecursoAntesInterop(ResponseMovimientosRecursoDto res, FormLiberarRecursoAntes parametros,
			IInterOperabilidadService iInterOperabilidadService) {
		super();
		this.res = res;
		this.parametros = parametros;
		this.iInterOperabilidadService = iInterOperabilidadService;
	}



	@Override
	public void run() {
		try {
			
			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {
				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(parametros.getIdRecurso()+"", parametros.getIdEvento(),
						null, parametros.getUuid(), parametros.getUuidOrigen(), null, null,
						res.getID_RECURSO_ASG_12());
				this.iInterOperabilidadService.notificarInteroperavilidadCancelarRecurso(json);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
