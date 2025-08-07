package com.promad.recursoasignado.dto;

public class RespTipoMovimientoDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA HOMOLOGAR LAS
										// RESPUESTAS

	private String id_tipo_movimiento;
	private String nombre_movimiento;
	private String clave;

	public RespTipoMovimientoDto() {

	}

	public String getId_tipo_movimiento() {
		return id_tipo_movimiento;
	}

	public void setId_tipo_movimiento(String id_tipo_movimiento) {
		this.id_tipo_movimiento = id_tipo_movimiento;
	}

	public String getNombre_movimiento() {
		return nombre_movimiento;
	}

	public void setNombre_movimiento(String nombre_movimiento) {
		this.nombre_movimiento = nombre_movimiento;
	}

	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

}
