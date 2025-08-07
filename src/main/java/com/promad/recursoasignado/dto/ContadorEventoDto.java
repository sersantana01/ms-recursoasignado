package com.promad.recursoasignado.dto;

public class ContadorEventoDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA HOMOLOGAR LAS
									// RESPUESTAS

	private String prioridad;
	private Integer total;

	public String getPrioridad() {
		return prioridad;
	}

	public void setPrioridad(String prioridad) {
		this.prioridad = prioridad;
	}

	public Integer getTotal() {
		return total;
	}

	public void setTotal(Integer total) {
		this.total = total;
	}

}
