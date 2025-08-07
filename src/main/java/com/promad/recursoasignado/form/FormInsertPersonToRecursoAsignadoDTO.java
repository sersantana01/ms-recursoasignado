package com.promad.recursoasignado.form;

import java.util.List;

public class FormInsertPersonToRecursoAsignadoDTO {

	private String folio;
	private String nombreRecurso;
	private String descripcion;
	private String codigoColor;
	private Integer uuid;
	private Integer idEvento;
	private Integer idInstAsignada;
	private Integer idTipoMovimiento;
	private Integer idRecurso;
	private Boolean liberado;
	private String zps;

	private String mensajeWS_rectransfer;
	private String mensajeWS_rectraslad;

	List<FormPersonasTransferidasDTO> detenidosLesionados;

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public String getNombreRecurso() {
		return nombreRecurso;
	}

	public void setNombreRecurso(String nombreRecurso) {
		this.nombreRecurso = nombreRecurso;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getCodigoColor() {
		return codigoColor;
	}

	public void setCodigoColor(String codigoColor) {
		this.codigoColor = codigoColor;
	}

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

	public Integer getIdInstAsignada() {
		return idInstAsignada;
	}

	public void setIdInstAsignada(Integer idInstAsignada) {
		this.idInstAsignada = idInstAsignada;
	}

	public Integer getIdTipoMovimiento() {
		return idTipoMovimiento;
	}

	public void setIdTipoMovimiento(Integer idTipoMovimiento) {
		this.idTipoMovimiento = idTipoMovimiento;
	}

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

	public Boolean getLiberado() {
		return liberado;
	}

	public void setLiberado(Boolean liberado) {
		this.liberado = liberado;
	}

	public String getZps() {
		return zps;
	}

	public void setZps(String zps) {
		this.zps = zps;
	}

	public String getMensajeWS_rectransfer() {
		return mensajeWS_rectransfer;
	}

	public void setMensajeWS_rectransfer(String mensajeWS_rectransfer) {
		this.mensajeWS_rectransfer = mensajeWS_rectransfer;
	}

	public String getMensajeWS_rectraslad() {
		return mensajeWS_rectraslad;
	}

	public void setMensajeWS_rectraslad(String mensajeWS_rectraslad) {
		this.mensajeWS_rectraslad = mensajeWS_rectraslad;
	}

	public List<FormPersonasTransferidasDTO> getDetenidosLesionados() {
		return detenidosLesionados;
	}

	public void setDetenidosLesionados(List<FormPersonasTransferidasDTO> detenidosLesionados) {
		this.detenidosLesionados = detenidosLesionados;
	}

}