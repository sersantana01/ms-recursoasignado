package com.promad.recursoasignado.dto;

public class EstatusEventoDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA HOMOLOGAR LAS
								// RESPUESTAS

	private String nombre_columna;
	private Integer id_columna;

	public String getNombre_columna() {
		return nombre_columna;
	}

	public void setNombre_columna(String nombre_columna) {
		this.nombre_columna = nombre_columna;
	}

	public Integer getId_columna() {
		return id_columna;
	}

	public void setId_columna(Integer id_columna) {
		this.id_columna = id_columna;
	}

}
