package com.promad.recursoasignado.form;

import com.promad.recursoasignado.annotations.Element;

public class FormUpdateRevisionRecurso {

	private String uuid;
	private String idRecurso;
	private String idRevision;
	private String observaciones;
	private String modificadoPor;
	private String fechaInicio;

	@Element("v_estatus_actual")
	private Integer estatusActualRecurso;
	private String uuidOrigen;


	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getModificadoPor() {
		return modificadoPor;
	}

	public void setModificadoPor(String modificadoPor) {
		this.modificadoPor = modificadoPor;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(String idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getIdRevision() {
		return idRevision;
	}

	public void setIdRevision(String idRevision) {
		this.idRevision = idRevision;
	}

	public Integer getEstatusActualRecurso() {
		return estatusActualRecurso;
	}

	public void setEstatusActualRecurso(Integer estatusActualRecurso) {
		this.estatusActualRecurso = estatusActualRecurso;
	}

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

}
