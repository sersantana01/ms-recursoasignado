package com.promad.recursoasignado.dto;

import com.promad.recursoasignado.annotations.Element;

public class SalidaRecursoPuntoFijoDTO {

	@Element("uuid")
	private String uuid;
	@Element("observaciones")
	private String observaciones;
	@Element("id_recurso_asignado")
	private Integer idRecursoAsignado;
	@Element("fecha_fin")
	private String fechaFin;
	@Element("direccion_ip")
	private String direccionIp;
	@Element("modificado_por")
	private String modificadoPor;
	@Element("fecha_inicio")
	private String fechaInicio;
	@Element("id_evento")
	private Integer idEvento;
	@Element("id_inst_asignad")
	private Integer idInstitucionAsignada;
	@Element("id_recurso")
	private Integer idRecurso;
	@Element("id_usuario")
	private Integer idUsuario;
	@Element("v_estatus_actual")
	private Integer estatusActualRecurso;
	private String uuidOrigen;
	private String guidItop;

	private String mensajeWS;

	public String getMensajeWS() {
		return mensajeWS;
	}

	public void setMensajeWS(String mensajeWS) {
		this.mensajeWS = mensajeWS;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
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

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getDireccionIp() {
		return direccionIp;
	}

	public void setDireccionIp(String direccionIp) {
		this.direccionIp = direccionIp;
	}

	public String getModificadoPor() {
		return modificadoPor;
	}

	public void setModificadoPor(String modificadoPor) {
		this.modificadoPor = modificadoPor;
	}

	public Integer getIdRecursoAsignado() {
		return idRecursoAsignado;
	}

	public void setIdRecursoAsignado(Integer idRecursoAsignado) {
		this.idRecursoAsignado = idRecursoAsignado;
	}

	public Integer getIdInstitucionAsignada() {
		return idInstitucionAsignada;
	}

	public void setIdInstitucionAsignada(Integer idInstitucionAsignada) {
		this.idInstitucionAsignada = idInstitucionAsignada;
	}

	public Integer getEstatusActualRecurso() {
		return estatusActualRecurso;
	}

	public void setEstatusActualRecurso(Integer estatusActualRecurso) {
		this.estatusActualRecurso = estatusActualRecurso;
	}

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

	public String getGuidItop() {
		return guidItop;
	}

	public void setGuidItop(String guidItop) {
		this.guidItop = guidItop;
	}

}
