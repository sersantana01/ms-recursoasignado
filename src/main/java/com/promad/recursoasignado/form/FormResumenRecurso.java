package com.promad.recursoasignado.form;

public class FormResumenRecurso {

	private Integer uuid;
	private Integer idRecurso;
	private Integer rangoDias;
	private String fechaConsulta;
	private Integer idEvento;

	public Integer getUuid() {
		return uuid;
	}

	public void setUuid(Integer uuid) {
		this.uuid = uuid;
	}

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

	public Integer getRangoDias() {
		return rangoDias;
	}

	public void setRangoDias(Integer rangoDias) {
		this.rangoDias = rangoDias;
	}

	public String getFechaConsulta() {
		return fechaConsulta;
	}

	public void setFechaConsulta(String fechaConsulta) {
		this.fechaConsulta = fechaConsulta;
	}

	public Integer getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}

}
