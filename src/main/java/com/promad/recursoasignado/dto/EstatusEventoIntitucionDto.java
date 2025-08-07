package com.promad.recursoasignado.dto;

public class EstatusEventoIntitucionDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA HOMOLOGAR LAS
											// RESPUESTAS

	private String descripcion;
	private Integer id_estatus_inst;

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getId_estatus_inst() {
		return id_estatus_inst;
	}

	public void setId_estatus_inst(Integer id_estatus_inst) {
		this.id_estatus_inst = id_estatus_inst;
	}

}
