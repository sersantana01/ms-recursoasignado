package com.promad.recursoasignado.dto;

public class TiempoDto {

	private String uuid;
	private String idTiempo;
	private String tipoTiempo;
	private String idInstitucion;
	private String duracion;
	private String fechaTiempo;
	private String idEvento;

	public String getIdTiempo() {
		return idTiempo;
	}

	public void setIdTiempo(String idTiempo) {
		this.idTiempo = idTiempo;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getTipoTiempo() {
		return tipoTiempo;
	}

	public void setTipoTiempo(String tipoTiempo) {
		this.tipoTiempo = tipoTiempo;
	}

	public String getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(String idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getDuracion() {
		return duracion;
	}

	public void setDuracion(String duracion) {
		this.duracion = duracion;
	}

	public String getFechaTiempo() {
		return fechaTiempo;
	}

	public void setFechaTiempo(String fechaTiempo) {
		this.fechaTiempo = fechaTiempo;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

}
