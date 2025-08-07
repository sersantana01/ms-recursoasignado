package com.promad.recursoasignado.form;

import com.promad.recursoasignado.annotations.Element;

public class FormLiberarRecursoAntes {

	private String uuid;
	private String uuidOrigen;
	private String idEvento;
	// Es el motivo
	private String idTipoCierre;
	private String idRecursoAsignado;
	private String observaciones;
	private String creadoPor;
	private String fechaInicio;
	private String direccionIp;
	private Integer idRecurso;
	private String name;

	private String mensajeEREWs;
	private String mensajeMRWs;

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

	@Element("v_estatus_actual")
	private Integer estatusActualRecurso;

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

	public String getDireccionIp() {
		return direccionIp;
	}

	public void setDireccionIp(String direccionIp) {
		this.direccionIp = direccionIp;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getIdTipoCierre() {
		return idTipoCierre;
	}

	public void setIdTipoCierre(String idTipoCierre) {
		this.idTipoCierre = idTipoCierre;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getCreadoPor() {
		return creadoPor;
	}

	public void setCreadoPor(String creadoPor) {
		this.creadoPor = creadoPor;
	}

	public String getIdRecursoAsignado() {
		return idRecursoAsignado;
	}

	public void setIdRecursoAsignado(String idRecursoAsignado) {
		this.idRecursoAsignado = idRecursoAsignado;
	}

	public Integer getEstatusActualRecurso() {
		return estatusActualRecurso;
	}

	public void setEstatusActualRecurso(Integer estatusActualRecurso) {
		this.estatusActualRecurso = estatusActualRecurso;
	}

	public String getMensajeEREWs() {
		return mensajeEREWs;
	}

	public void setMensajeEREWs(String mensajeEREWs) {
		this.mensajeEREWs = mensajeEREWs;
	}

	public String getMensajeMRWs() {
		return mensajeMRWs;
	}

	public void setMensajeMRWs(String mensajeMRWs) {
		this.mensajeMRWs = mensajeMRWs;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
