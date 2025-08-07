package com.promad.recursoasignado.form;

public class FormQuitaMuertosEvent {

	private String uuid;
	private String idMuerto;
	private String modificadoPor;

	private String fechaHora;

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getIdMuerto() {
		return idMuerto;
	}

	public void setIdMuerto(String idMuerto) {
		this.idMuerto = idMuerto;
	}

	public String getModificadoPor() {
		return modificadoPor;
	}

	public void setModificadoPor(String modificadoPor) {
		this.modificadoPor = modificadoPor;
	}

	public String getFechaHora() {
		return fechaHora;
	}

	public void setFechaHora(String fechaHora) {
		this.fechaHora = fechaHora;
	}

}
