package com.promad.recursoasignado.dto;

public class RecursoEstatusJSON {
	
	private int id_tipo_movimiento_det;
	private int id_tipo_movimiento;
	private String descripcion;
	private String codigo_color;

	public int getId_tipo_movimiento_det() {
		return id_tipo_movimiento_det;
	}

	public void setId_tipo_movimiento_det(int id_tipo_movimiento_det) {
		this.id_tipo_movimiento_det = id_tipo_movimiento_det;
	}

	public int getId_tipo_movimiento() {
		return id_tipo_movimiento;
	}

	public void setId_tipo_movimiento(int id_tipo_movimiento) {
		this.id_tipo_movimiento = id_tipo_movimiento;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getCodigo_color() {
		return codigo_color;
	}

	public void setCodigo_color(String codigo_color) {
		this.codigo_color = codigo_color;
	}
}
