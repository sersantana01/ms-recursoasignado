package com.promad.recursoasignado.dto;

public class ActualizaCierreGlobalDTO {

	private String uuid;
	private String idEvento;
	private String modificadoPor;
	private String idTipoCierre;

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

	public String getModificadoPor() {
		return modificadoPor;
	}

	public void setModificadoPor(String modificadoPor) {
		this.modificadoPor = modificadoPor;
	}

	public String getIdTipoCierre() {
		return idTipoCierre;
	}

	public void setIdTipoCierre(String idTipoCierre) {
		this.idTipoCierre = idTipoCierre;
	}

}
