package com.promad.recursoasignado.dto;

public class FormRazonamientoInstirucionDTO {

	private String uuid;
	private String idEvento;
	private String idInstitucion;
	private String idRecursoAsignado;
	private String descripcionGeneral;
	private Integer idMotivoDespachador;
	private Integer idTipoCierre;
	private String parteInformativo;
	private Integer creadoPor;
	private String fechaHora;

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

	public String getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(String idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getIdRecursoAsignado() {
		return idRecursoAsignado;
	}

	public void setIdRecursoAsignado(String idRecursoAsignado) {
		this.idRecursoAsignado = idRecursoAsignado;
	}

	public String getDescripcionGeneral() {
		return descripcionGeneral;
	}

	public void setDescripcionGeneral(String descripcionGeneral) {
		this.descripcionGeneral = descripcionGeneral;
	}

	public Integer getIdMotivoDespachador() {
		return idMotivoDespachador;
	}

	public void setIdMotivoDespachador(Integer idMotivoDespachador) {
		this.idMotivoDespachador = idMotivoDespachador;
	}

	public Integer getIdTipoCierre() {
		return idTipoCierre;
	}

	public void setIdTipoCierre(Integer idTipoCierre) {
		this.idTipoCierre = idTipoCierre;
	}

	public String getParteInformativo() {
		return parteInformativo;
	}

	public void setParteInformativo(String parteInformativo) {
		this.parteInformativo = parteInformativo;
	}

	public Integer getCreadoPor() {
		return creadoPor;
	}

	public void setCreadoPor(Integer creadoPor) {
		this.creadoPor = creadoPor;
	}

	public String getFechaHora() {
		return fechaHora;
	}

	public void setFechaHora(String fechaHora) {
		this.fechaHora = fechaHora;
	}

}
