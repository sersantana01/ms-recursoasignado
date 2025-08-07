package com.promad.recursoasignado.multitasks;

import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.SalidaRecursoPuntoFijoDTO;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.service.IInterOperabilidadService;

public class MovimientoEnInstitucionInterop extends Thread {

	private SalidaRecursoPuntoFijoDTO dto;

	private IInterOperabilidadService iInterOperabilidadService;

	private ResponseMovimientosRecursoDto res;

	public MovimientoEnInstitucionInterop(SalidaRecursoPuntoFijoDTO dto,
			IInterOperabilidadService iInterOperabilidadService, ResponseMovimientosRecursoDto res) {
		super();
		this.dto = dto;
		this.iInterOperabilidadService = iInterOperabilidadService;
		this.res = res;
	}

	@Override
	public void run() {
		try {

			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {

				System.out.println("INST_ASIGNADA: " + res.getINST_ASIGNADA());
				if (res.getULTIMO_ESTATUS().equalsIgnoreCase("8")) {
					System.out.println("..::ESTATUS 8");
					dto.setIdInstitucionAsignada(Integer.parseInt(res.getINST_ASIGNADA()));
				}

				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(dto.getIdRecurso().toString(),
						dto.getIdEvento().toString(), dto.getIdInstitucionAsignada().toString(), dto.getUuid(),
						dto.getUuidOrigen(), null, null, res.getID_RECURSO_ASG());
				this.iInterOperabilidadService.notificarInteroperavilidadMovimientoEnInstitucion(json);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
