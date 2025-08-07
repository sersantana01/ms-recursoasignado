package com.promad.recursoasignado.dto;

/**
 * Luis Casas Transferir
 */

public class RecursoTransfiereDTO {

	private Integer id_tipo_movimiento;
	private String nombre_recurso;
	private Integer id_institucion;
	private String descripcion;
	private Integer id_recurso_asignado;
	private String codigo_color;

	public Integer getId_tipo_movimiento() {
		return id_tipo_movimiento;
	}

	public void setId_tipo_movimiento(Integer id_tipo_movimiento) {
		this.id_tipo_movimiento = id_tipo_movimiento;
	}

	public String getNombre_recurso() {
		return nombre_recurso;
	}

	public void setNombre_recurso(String nombre_recurso) {
		this.nombre_recurso = nombre_recurso;
	}

	public Integer getId_institucion() {
		return id_institucion;
	}

	public void setId_institucion(Integer id_institucion) {
		this.id_institucion = id_institucion;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getId_recurso_asignado() {
		return id_recurso_asignado;
	}

	public void setId_recurso_asignado(Integer id_recurso_asignado) {
		this.id_recurso_asignado = id_recurso_asignado;
	}

	public String getCodigo_color() {
		return codigo_color;
	}

	public void setCodigo_color(String codigo_color) {
		this.codigo_color = codigo_color;
	}

}
