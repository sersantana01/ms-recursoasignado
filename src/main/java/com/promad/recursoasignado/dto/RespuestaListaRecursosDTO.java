package com.promad.recursoasignado.dto;

import java.util.List;

public class RespuestaListaRecursosDTO {

	private List<ResponseRecursoDetalleDto> Recursos;

	public List<ResponseRecursoDetalleDto> getRecursos() {
		return Recursos;
	}

	public void setRecursos(List<ResponseRecursoDetalleDto> recursos) {
		Recursos = recursos;
	}
	
}
