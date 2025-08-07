package com.promad.recursoasignado.dto;

import java.util.List;

public class ResponseContadoresEventosDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA HOMOLOGAR LAS
											// RESPUESTAS

	private List<ContadorEventoDto> ESTATUS_EVENTO;
	private List<ContadorInstitucionDto> ESTATUS_INSTITUCION;
	private List<EstatusEventoDto> NOMBRE_CONTADORES_EVENTO;
	private List<EstatusEventoIntitucionDto> NOMBRE_CONTADORES_INSTITUCION;

	public List<EstatusEventoDto> getNOMBRE_CONTADORES_EVENTO() {
		return NOMBRE_CONTADORES_EVENTO;
	}

	public void setNOMBRE_CONTADORES_EVENTO(List<EstatusEventoDto> nOMBRE_CONTADORES_EVENTO) {
		NOMBRE_CONTADORES_EVENTO = nOMBRE_CONTADORES_EVENTO;
	}

	public List<EstatusEventoIntitucionDto> getNOMBRE_CONTADORES_INSTITUCION() {
		return NOMBRE_CONTADORES_INSTITUCION;
	}

	public void setNOMBRE_CONTADORES_INSTITUCION(List<EstatusEventoIntitucionDto> nOMBRE_CONTADORES_INSTITUCION) {
		NOMBRE_CONTADORES_INSTITUCION = nOMBRE_CONTADORES_INSTITUCION;
	}

	public List<ContadorEventoDto> getESTATUS_EVENTO() {
		return ESTATUS_EVENTO;
	}

	public void setESTATUS_EVENTO(List<ContadorEventoDto> eSTATUS_EVENTO) {
		ESTATUS_EVENTO = eSTATUS_EVENTO;
	}

	public List<ContadorInstitucionDto> getESTATUS_INSTITUCION() {
		return ESTATUS_INSTITUCION;
	}

	public void setESTATUS_INSTITUCION(List<ContadorInstitucionDto> eSTATUS_INSTITUCION) {
		ESTATUS_INSTITUCION = eSTATUS_INSTITUCION;
	}

}
