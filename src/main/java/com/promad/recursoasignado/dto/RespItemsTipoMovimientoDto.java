package com.promad.recursoasignado.dto;

import java.util.List;

public class RespItemsTipoMovimientoDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA HOMOLOGAR LAS
											// RESPUESTAS

	private List<RespTipoMovimientoDto> items;

	public RespItemsTipoMovimientoDto() {

	}

	public List<RespTipoMovimientoDto> getItems() {
		return items;
	}

	public void setItems(List<RespTipoMovimientoDto> items) {
		this.items = items;
	}

}
