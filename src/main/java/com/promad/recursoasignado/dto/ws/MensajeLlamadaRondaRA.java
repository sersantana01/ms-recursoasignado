package com.promad.recursoasignado.dto.ws;

public class MensajeLlamadaRondaRA {
	
	private Integer idEvento;
	private Integer idRecurso;
	private String nombreMovimiento;
	private String nombreRecurso;
	private Integer idInstitucion;
	private Integer idInstAsignada;
	private String icono;
	
	private Integer idTipoMov;
	private String tipoAccion;
	private Boolean deleteIncidente;
	
	
	
	public Integer getIdTipoMov() {
		return idTipoMov;
	}
	public void setIdTipoMov(Integer idTipoMov) {
		this.idTipoMov = idTipoMov;
	}
	public String getTipoAccion() {
		return tipoAccion;
	}
	public void setTipoAccion(String tipoAccion) {
		this.tipoAccion = tipoAccion;
	}
	public Boolean getDeleteIncidente() {
		return deleteIncidente;
	}
	public void setDeleteIncidente(Boolean deleteIncidente) {
		this.deleteIncidente = deleteIncidente;
	}
	public Integer getIdEvento() {
		return idEvento;
	}
	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}
	public Integer getIdRecurso() {
		return idRecurso;
	}
	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}
	public String getNombreMovimiento() {
		return nombreMovimiento;
	}
	public void setNombreMovimiento(String nombreMovimiento) {
		this.nombreMovimiento = nombreMovimiento;
	}
	public String getNombreRecurso() {
		return nombreRecurso;
	}
	public void setNombreRecurso(String nombreRecurso) {
		this.nombreRecurso = nombreRecurso;
	}
	public Integer getIdInstitucion() {
		return idInstitucion;
	}
	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}
	public Integer getIdInstAsignada() {
		return idInstAsignada;
	}
	public void setIdInstAsignada(Integer idInstAsignada) {
		this.idInstAsignada = idInstAsignada;
	}
	public String getIcono() {
		return icono;
	}
	public void setIcono(String icono) {
		this.icono = icono;
	}

}
