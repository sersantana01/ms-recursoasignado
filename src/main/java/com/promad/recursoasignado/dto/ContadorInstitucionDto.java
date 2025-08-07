package com.promad.recursoasignado.dto;

public class ContadorInstitucionDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA HOMOLOGAR LAS
										// RESPUESTAS

	private String estatus;
	private Integer total;

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Integer getTotal() {
		return total;
	}

	public void setTotal(Integer total) {
		this.total = total;
	}

}
