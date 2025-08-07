package com.promad.recursoasignado.annotations;

import java.util.List;

public class ResultadoDTO {

	private List<?> items;

	public ResultadoDTO(List<?> items) {
		super();
		this.items = items;
	}

	public List<?> getItems() {
		return items;
	}

	public void setItems(List<?> items) {
		this.items = items;
	}

}
