package com.promad.recursoasignado.form;

public class FormInsertReporteRecurso {

	private String uuid;
	private String idRecurso;
	private String fechaReporte;
	private String observacionesReporte;
	private String creadoPor;
	private String tiempoTranscurrido;
	private String idSesionRecurso;

	public String getTiempoTranscurrido() {
		return tiempoTranscurrido;
	}

	public void setTiempoTranscurrido(String tiempoTranscurrido) {
		this.tiempoTranscurrido = tiempoTranscurrido;
	}

	public String getIdSesionRecurso() {
		return idSesionRecurso;
	}

	public void setIdSesionRecurso(String idSesionRecurso) {
		this.idSesionRecurso = idSesionRecurso;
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

	public String getFechaReporte() {
		return fechaReporte;
	}

	public void setFechaReporte(String fechaReporte) {
		this.fechaReporte = fechaReporte;
	}

	public String getObservacionesReporte() {
		return observacionesReporte;
	}

	public void setObservacionesReporte(String observacionesReporte) {
		this.observacionesReporte = observacionesReporte;
	}

	public String getCreadoPor() {
		return creadoPor;
	}

	public void setCreadoPor(String creadoPor) {
		this.creadoPor = creadoPor;
	}

}
