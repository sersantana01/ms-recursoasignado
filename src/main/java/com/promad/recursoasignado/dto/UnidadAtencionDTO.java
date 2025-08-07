package com.promad.recursoasignado.dto;

public class UnidadAtencionDTO {

	private String estatusUnidad;
	private String fecha;
	private String folio;
	private Integer idEvento;
	private Integer idInstitucionAsignada;
	private Integer idRecurso;
	private String motivo;
	private String nombreRecurso;
	private String prioridad;
	private Integer idInstitucion;
	
	public Integer getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getEstatusUnidad() {
		return estatusUnidad;
	}

	public void setEstatusUnidad(String estatusUnidad) {
		this.estatusUnidad = estatusUnidad;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public Integer getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}

	public Integer getIdInstitucionAsignada() {
		return idInstitucionAsignada;
	}

	public void setIdInstitucionAsignada(Integer idInstitucionAsignada) {
		this.idInstitucionAsignada = idInstitucionAsignada;
	}

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public String getNombreRecurso() {
		return nombreRecurso;
	}

	public void setNombreRecurso(String nombreRecurso) {
		this.nombreRecurso = nombreRecurso;
	}

	public String getPrioridad() {
		return prioridad;
	}

	public void setPrioridad(String prioridad) {
		this.prioridad = prioridad;
	}

}
