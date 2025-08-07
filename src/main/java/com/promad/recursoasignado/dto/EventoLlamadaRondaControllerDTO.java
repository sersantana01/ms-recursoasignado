package com.promad.recursoasignado.dto;

import com.promad.recursoasignado.annotations.Element;

public class EventoLlamadaRondaControllerDTO {

//	insertar una llamada de ronda
	private String uuid;
	private String creadoPor;
	private String json_doc;
	private String name;

//	insertar un Mov Atendido Evento
	private String idInstitucionAsignada;
	private String idRecurso;
	private String fechaInicio;
	private String fechaFin;
	private String idUsuario;
	private String idEvento;
	private String idSecion;
	private Integer idTipoMov;

//	Recursos por idUsuario y idInsitucion
	private Integer idInstitucion;
	private Integer idRolUsuario;
	private Integer idRol;
	private String latitud;
	private String longitud;
	private String listasZP;
	private String origen;

// Mensaje WS

	private String mensajeWS;
	private String MensajeWS2;
	private String estatus;
	private String tipoAccion;
	private String deleteIncidente;

	@Element("v_estatus_actual")
	private Integer estatusActualRecurso;

	public Integer getIdRol() {
		return idRol;
	}

	public void setIdRol(Integer idRol) {
		this.idRol = idRol;
	}

	public Integer getIdRolUsuario() {
		return idRolUsuario;
	}

	public void setIdRolUsuario(Integer idRolUsuario) {
		this.idRolUsuario = idRolUsuario;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getCreadoPor() {
		return creadoPor;
	}

	public void setCreadoPor(String creadoPor) {
		this.creadoPor = creadoPor;
	}

	public String getJson_doc() {
		return json_doc;
	}

	public void setJson_doc(String json_doc) {
		this.json_doc = json_doc;
	}

	public String getIdInstitucionAsignada() {
		return idInstitucionAsignada;
	}

	public void setIdInstitucionAsignada(String idInstitucionAsignada) {
		this.idInstitucionAsignada = idInstitucionAsignada;
	}

	public String getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(String idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

	public String getIdSecion() {
		return idSecion;
	}

	public void setIdSecion(String idSecion) {
		this.idSecion = idSecion;
	}
	
	public Integer getIdTipoMov() {
		return idTipoMov;
	}

	public void setIdTipoMov(Integer idTipoMov) {
		this.idTipoMov = idTipoMov;
	}

	public Integer getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public Integer getEstatusActualRecurso() {
		return estatusActualRecurso;
	}

	public void setEstatusActualRecurso(Integer estatusActualRecurso) {
		this.estatusActualRecurso = estatusActualRecurso;
	}

	public String getLatitud() {
		return latitud;
	}

	public void setLatitud(String latitud) {
		this.latitud = latitud;
	}

	public String getLongitud() {
		return longitud;
	}

	public void setLongitud(String longitud) {
		this.longitud = longitud;
	}

	public String getListasZP() {
		return listasZP;
	}

	public void setListasZP(String listasZP) {
		this.listasZP = listasZP;
	}

	public String getOrigen() {
		return origen;
	}

	public void setOrigen(String origen) {
		this.origen = origen;
	}

	public String getMensajeWS() {
		return mensajeWS;
	}

	public void setMensajeWS(String mensajeWS) {
		this.mensajeWS = mensajeWS;
	}

	public String getMensajeWS2() {
		return MensajeWS2;
	}

	public void setMensajeWS2(String mensajeWS2) {
		MensajeWS2 = mensajeWS2;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getTipoAccion() {
		return tipoAccion;
	}

	public void setTipoAccion(String tipoAccion) {
		this.tipoAccion = tipoAccion;
	}

	public String getDeleteIncidente() {
		return deleteIncidente;
	}

	public void setDeleteIncidente(String deleteIncidente) {
		this.deleteIncidente = deleteIncidente;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
 

	
}
