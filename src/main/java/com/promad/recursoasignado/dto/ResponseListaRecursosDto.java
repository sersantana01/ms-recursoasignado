package com.promad.recursoasignado.dto;

import java.util.List;

public class ResponseListaRecursosDto {

	private List<ResponseRecursoDetalleDto> items;

	public List<ResponseRecursoDetalleDto> getItems() {
		return items;
	}

	public void setItems(List<ResponseRecursoDetalleDto> items) {
		this.items = items;
	}

}
