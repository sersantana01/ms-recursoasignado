package com.promad.recursoasignado.dto;

import java.util.List;

public class ResponseListaInstitucionesRondaDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA
													// HOMOLOGAR RESPUESTAS

	private List<InstitucionRondaDto> InstitucionAsignada;

	public List<InstitucionRondaDto> getInstitucionAsignada() {
		return InstitucionAsignada;
	}

	public void setInstitucionAsignada(List<InstitucionRondaDto> institucionAsignada) {
		InstitucionAsignada = institucionAsignada;
	}

}
