package com.promad.recursoasignado.dto;

import java.util.List;

public class ResponseListasContadoresEventosDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA HOMOLOGAR
													// LAS RESPUESTAS

	private List<ContadorEventoDto> contadoresEvento;
	private List<ContadorInstitucionDto> contadoresInstitucion;

	public List<ContadorEventoDto> getContadoresEvento() {
		return contadoresEvento;
	}

	public void setContadoresEvento(List<ContadorEventoDto> contadoresEvento) {
		this.contadoresEvento = contadoresEvento;
	}

	public List<ContadorInstitucionDto> getContadoresInstitucion() {
		return contadoresInstitucion;
	}

	public void setContadoresInstitucion(List<ContadorInstitucionDto> contadoresInstitucion) {
		this.contadoresInstitucion = contadoresInstitucion;
	}

}
