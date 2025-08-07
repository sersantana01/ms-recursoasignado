package com.promad.recursoasignado.dto;

import java.util.List;

public class RespItemsDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA HOMOLOGAR LAS
							// RESPUESTAS

	private Integer cantidad;

	private List<Object> items;

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}

	public List<Object> getItems() {
		return items;
	}

	public void setItems(List<Object> items) {
		this.items = items;
	}

}
