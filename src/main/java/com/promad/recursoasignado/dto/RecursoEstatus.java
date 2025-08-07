package com.promad.recursoasignado.dto;

public class RecursoEstatus {
	private int idEstatusRecurso;
	private int idEstatus;
	private String descripcion;
	private String codigoColor;

	private Integer id_tipo_recurso;
	private String nombre_tipo_recurso;
	private String icono;

	public Integer getId_tipo_recurso() {
		return id_tipo_recurso;
	}

	public void setId_tipo_recurso(Integer id_tipo_recurso) {
		this.id_tipo_recurso = id_tipo_recurso;
	}

	public String getNombre_tipo_recurso() {
		return nombre_tipo_recurso;
	}

	public void setNombre_tipo_recurso(String nombre_tipo_recurso) {
		this.nombre_tipo_recurso = nombre_tipo_recurso;
	}

	public String getIcono() {
		return icono;
	}

	public void setIcono(String icono) {
		this.icono = icono;
	}

	public int getIdEstatusRecurso() {
		return idEstatusRecurso;
	}

	public void setIdEstatusRecurso(int idEstatusRecurso) {
		this.idEstatusRecurso = idEstatusRecurso;
	}

	public int getIdEstatus() {
		return idEstatus;
	}

	public void setIdEstatus(int idEstatus) {
		this.idEstatus = idEstatus;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getCodigoColor() {
		return codigoColor;
	}

	public void setCodigoColor(String codigoColor) {
		this.codigoColor = codigoColor;
	}
}
