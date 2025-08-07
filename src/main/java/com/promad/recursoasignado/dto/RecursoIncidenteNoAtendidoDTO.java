package com.promad.recursoasignado.dto;

import com.promad.recursoasignado.dto.recurso.BaseDTO;

public class RecursoIncidenteNoAtendidoDTO extends BaseDTO {

	private Integer idInstitucionAsignada;
	private String direccionIp;
	private String descripcionCierreNoAtendida;
	private Integer idCierreNoAtendida;
	private Integer idMotivoCancelacion;
	private String motivoNoCancelacion;
	private Integer idUsuario;
	private Integer idRolUsuario;
	private String prioridad;
	private String estatus;
	private String folio;
	private Integer idEstatus;
	private Integer idInstitucion;
	private Integer uuidCierre;
	private String uuidOrigen;
	private String guidItop;
	private String mensajeWS;

	public String getMensajeWS() {
		return mensajeWS;
	}

	public void setMensajeWS(String mensajeWS) {
		this.mensajeWS = mensajeWS;
	}

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

	public Integer getUuidCierre() {
		return uuidCierre;
	}

	public void setUuidCierre(Integer uuidCierre) {
		this.uuidCierre = uuidCierre;
	}

	public Integer getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public Integer getIdEstatus() {
		return idEstatus;
	}

	public void setIdEstatus(Integer idEstatus) {
		this.idEstatus = idEstatus;
	}

	public Integer getIdInstitucionAsignada() {
		return idInstitucionAsignada;
	}

	public void setIdInstitucionAsignada(Integer idInstitucionAsignada) {
		this.idInstitucionAsignada = idInstitucionAsignada;
	}

	public String getDireccionIp() {
		return direccionIp;
	}

	public void setDireccionIp(String direccionIp) {
		this.direccionIp = direccionIp;
	}

	public String getDescripcionCierreNoAtendida() {
		return descripcionCierreNoAtendida;
	}

	public void setDescripcionCierreNoAtendida(String descripcionCierreNoAtendida) {
		this.descripcionCierreNoAtendida = descripcionCierreNoAtendida;
	}

	public Integer getIdCierreNoAtendida() {
		return idCierreNoAtendida;
	}

	public void setIdCierreNoAtendida(Integer idCierreNoAtendida) {
		this.idCierreNoAtendida = idCierreNoAtendida;
	}

	public Integer getIdMotivoCancelacion() {
		return idMotivoCancelacion;
	}

	public void setIdMotivoCancelacion(Integer idMotivoCancelacion) {
		this.idMotivoCancelacion = idMotivoCancelacion;
	}

	public String getMotivoNoCancelacion() {
		return motivoNoCancelacion;
	}

	public void setMotivoNoCancelacion(String motivoNoCancelacion) {
		this.motivoNoCancelacion = motivoNoCancelacion;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Integer getIdRolUsuario() {
		return idRolUsuario;
	}

	public void setIdRolUsuario(Integer idRolUsuario) {
		this.idRolUsuario = idRolUsuario;
	}

	public String getPrioridad() {
		return prioridad;
	}

	public void setPrioridad(String prioridad) {
		this.prioridad = prioridad;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getGuidItop() {
		return guidItop;
	}

	public void setGuidItop(String guidItop) {
		this.guidItop = guidItop;
	}

}
