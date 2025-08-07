package com.promad.recursoasignado.form;

public class FormInsertMuertosEvento {

	private String uuid;
	private String idRecurso;
	private String cantidadMuertos;
	private String creadoPor;
	private String idEvento;
	private String fecha;

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

	private String uuidOrigen;

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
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

	public String getCantidadMuertos() {
		return cantidadMuertos;
	}

	public void setCantidadMuertos(String cantidadMuertos) {
		this.cantidadMuertos = cantidadMuertos;
	}

	public String getCreadoPor() {
		return creadoPor;
	}

	public void setCreadoPor(String creadoPor) {
		this.creadoPor = creadoPor;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

}
