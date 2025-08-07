package com.promad.recursoasignado.dto;

public class InstitucionRondaDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA
									// HOMOLOGAR RESPUESTAS

	private String nombre_institucion;

	private Integer id_inst_asignada;
	private Integer id_institucion;

	public String getNombre_institucion() {
		return nombre_institucion;
	}

	public void setNombre_institucion(String nombre_institucion) {
		this.nombre_institucion = nombre_institucion;
	}

	public Integer getId_inst_asignada() {
		return id_inst_asignada;
	}

	public void setId_inst_asignada(Integer id_inst_asignada) {
		this.id_inst_asignada = id_inst_asignada;
	}

	public Integer getId_institucion() {
		return id_institucion;
	}

	public void setId_institucion(Integer id_institucion) {
		this.id_institucion = id_institucion;
	}

}
