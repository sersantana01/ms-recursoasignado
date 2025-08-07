package com.promad.recursoasignado.dto;

import java.util.List;

public class RecursosDisponiblesItemDTO {
	
	List<RecursosDisponiblesDetalleDTO> items;

	public List<RecursosDisponiblesDetalleDTO> getItems() {
		return items;
	}

	public void setItems(List<RecursosDisponiblesDetalleDTO> items) {
		this.items = items;
	}
}
