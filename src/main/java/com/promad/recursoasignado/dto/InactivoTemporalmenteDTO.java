package com.promad.recursoasignado.dto;

public class InactivoTemporalmenteDTO {

	private Integer idRecursoAsignado;
	private String fechaInicio;
	private Integer modificadoPor;
	private String estatusActualRecurso;
	private Integer idRecurso;
	private Integer uuid;
	private String uuidOrigen;

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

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

	public String getEstatusActualRecurso() {
		return estatusActualRecurso;
	}

	public void setEstatusActualRecurso(String estatusActualRecurso) {
		this.estatusActualRecurso = estatusActualRecurso;
	}

	public Integer getIdRecursoAsignado() {
		return idRecursoAsignado;
	}

	public void setIdRecursoAsignado(Integer idRecursoAsignado) {
		this.idRecursoAsignado = idRecursoAsignado;
	}


	public Integer getModificadoPor() {
		return modificadoPor;
	}

	public void setModificadoPor(Integer modificadoPor) {
		this.modificadoPor = modificadoPor;
	}

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

}
