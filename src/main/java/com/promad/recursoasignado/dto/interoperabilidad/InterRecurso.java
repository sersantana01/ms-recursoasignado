package com.promad.recursoasignado.dto.interoperabilidad;

public class InterRecurso {

	private String idRecurso;
	private String idEvento;
	private String idInstitucionAsignada;
	private String uuid;
	private String uuidOrigen;
	private String idDetenidoLesionadoInst;
	private String idRecursoAsignado;
	private String observacion;
	private String id;
	private String idTipoCierre;
	private Boolean deleteIncidente;
	private String idpersonaorigensalida; 
	private String parteInformativo;
	private String fecha;
	
		public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getParteInformativo() {
		return parteInformativo;
	}

	public void setParteInformativo(String parteInformativo) {
		this.parteInformativo = parteInformativo;
	}

	public String getIdpersonaorigensalida() {
		return idpersonaorigensalida;
	}

	public void setIdpersonaorigensalida(String idpersonaorigensalida) {
		this.idpersonaorigensalida = idpersonaorigensalida;
	}

	public Boolean getDeleteIncidente() {
		return deleteIncidente;
	}

	public void setDeleteIncidente(Boolean deleteIncidente) {
		this.deleteIncidente = deleteIncidente;
	}

	public String getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(String idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

	public String getIdInstitucionAsignada() {
		return idInstitucionAsignada;
	}

	public void setIdInstitucionAsignada(String idInstitucionAsignada) {
		this.idInstitucionAsignada = idInstitucionAsignada;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

	public String getIdDetenidoLesionadoInst() {
		return idDetenidoLesionadoInst;
	}

	public void setIdDetenidoLesionadoInst(String idDetenidoLesionadoInst) {
		this.idDetenidoLesionadoInst = idDetenidoLesionadoInst;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getIdRecursoAsignado() {
		return idRecursoAsignado;
	}

	public void setIdRecursoAsignado(String idRecursoAsignado) {
		this.idRecursoAsignado = idRecursoAsignado;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public String getIdTipoCierre() {
		return idTipoCierre;
	}

	public void setIdTipoCierre(String idTipoCierre) {
		this.idTipoCierre = idTipoCierre;
	}
}
