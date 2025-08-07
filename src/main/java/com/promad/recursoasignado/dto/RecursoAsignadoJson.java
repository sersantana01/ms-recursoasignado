package com.promad.recursoasignado.dto;

public class RecursoAsignadoJson {

	private String recurso_asignado;
	private String id_recurso;
	private String id_tipo_movimiento;
	private String estatus;
	private String id_evento;
	private String folio;
	private String id_inst_asignada;

	public String getRecurso_asignado() {
		return recurso_asignado;
	}

	public void setRecurso_asignado(String recurso_asignado) {
		this.recurso_asignado = recurso_asignado;
	}

	public String getId_recurso() {
		return id_recurso;
	}

	public void setId_recurso(String id_recurso) {
		this.id_recurso = id_recurso;
	}

	public String getId_tipo_movimiento() {
		return id_tipo_movimiento;
	}

	public void setId_tipo_movimiento(String id_tipo_movimiento) {
		this.id_tipo_movimiento = id_tipo_movimiento;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getId_evento() {
		return id_evento;
	}

	public void setId_evento(String id_evento) {
		this.id_evento = id_evento;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public String getId_inst_asignada() {
		return id_inst_asignada;
	}

	public void setId_inst_asignada(String id_inst_asignada) {
		this.id_inst_asignada = id_inst_asignada;
	}

}
