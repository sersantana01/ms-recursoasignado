package com.promad.recursoasignado.form;

public class FormQuitaDetenidosEvento {

	private String uuid;
	private String idDetenido;
	private String modificadoPor;
	private String fechaHora;

	public String getIdDetenido() {
		return idDetenido;
	}

	public void setIdDetenido(String idDetenido) {
		this.idDetenido = idDetenido;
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

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

}
