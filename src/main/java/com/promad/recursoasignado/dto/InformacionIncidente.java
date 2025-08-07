package com.promad.recursoasignado.dto;

public class InformacionIncidente {

	private Integer uuid;
	private Integer idEvento;
	private Integer idDireccionEvento;
	private Integer idInstitucion;
	private Integer idRecurso;
	private Integer idMotivo;
	private String lugar;
	private String detalleLugar;
	private Integer modificadoPor;

	private Integer idInstitucionAsignada;

	public Integer getUuid() {
		return uuid;
	}

	public void setUuid(Integer uuid) {
		this.uuid = uuid;
	}

	public Integer getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}

	public Integer getIdDireccionEvento() {
		return idDireccionEvento;
	}

	public void setIdDireccionEvento(Integer idDireccionEvento) {
		this.idDireccionEvento = idDireccionEvento;
	}

	public Integer getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

	public Integer getIdMotivo() {
		return idMotivo;
	}

	public void setIdMotivo(Integer idMotivo) {
		this.idMotivo = idMotivo;
	}

	public String getLugar() {
		return lugar;
	}

	public void setLugar(String lugar) {
		this.lugar = lugar;
	}

	public String getDetalleLugar() {
		return detalleLugar;
	}

	public void setDetalleLugar(String detalleLugar) {
		this.detalleLugar = detalleLugar;
	}

	public Integer getModificadoPor() {
		return modificadoPor;
	}

	public void setModificadoPor(Integer modificadoPor) {
		this.modificadoPor = modificadoPor;
	}

	public Integer getIdInstitucionAsignada() {
		return idInstitucionAsignada;
	}

	public void setIdInstitucionAsignada(Integer idInstitucionAsignada) {
		this.idInstitucionAsignada = idInstitucionAsignada;
	}

}
