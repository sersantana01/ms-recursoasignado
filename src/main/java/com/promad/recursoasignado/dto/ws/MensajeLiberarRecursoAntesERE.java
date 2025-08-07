package com.promad.recursoasignado.dto.ws;

public class MensajeLiberarRecursoAntesERE {

	private String idInstitucion;
	private String estatus;
	private String idEvento;
	private String idRecurso;
	private String tipoAccion;
	private String idInsAsignada;
	private String deleteIncidente;

	public String getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(String idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

	public String getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(String idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getTipoAccion() {
		return tipoAccion;
	}

	public void setTipoAccion(String tipoAccion) {
		this.tipoAccion = tipoAccion;
	}

	public String getIdInsAsignada() {
		return idInsAsignada;
	}

	public void setIdInsAsignada(String idInsAsignada) {
		this.idInsAsignada = idInsAsignada;
	}

	public String getDeleteIncidente() {
		return deleteIncidente;
	}

	public void setDeleteIncidente(String deleteIncidente) {
		this.deleteIncidente = deleteIncidente;
	}

}
