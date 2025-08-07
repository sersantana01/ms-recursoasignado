package com.promad.recursoasignado.dto;

import com.promad.recursoasignado.annotations.Element;

public class RecursoPuntoFijo {

	private Integer uuid;
	private String uuidOrigen;
	private Integer idRecurso;
	private Integer idUsuario;
	private Integer idEstado;
	private Integer idMunicipio;
	private Integer idColonia;
	private String lugar;
	private String objetivo;
	private String latitud;
	private String longitud;
	private Integer idRecursoAsignado;
	private String fechaInicio;

	@Element("v_estatus_actual")
	private Integer estatusActualRecurso;

	
	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public Integer getUuid() {
		return uuid;
	}

	public void setUuid(Integer uuid) {
		this.uuid = uuid;
	}

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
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

	public Integer getIdEstado() {
		return idEstado;
	}

	public void setIdEstado(Integer idEstado) {
		this.idEstado = idEstado;
	}

	public Integer getIdMunicipio() {
		return idMunicipio;
	}

	public void setIdMunicipio(Integer idMunicipio) {
		this.idMunicipio = idMunicipio;
	}

	public Integer getIdColonia() {
		return idColonia;
	}

	public void setIdColonia(Integer idColonia) {
		this.idColonia = idColonia;
	}

	public String getLugar() {
		return lugar;
	}

	public void setLugar(String lugar) {
		this.lugar = lugar;
	}

	public String getObjetivo() {
		return objetivo;
	}

	public void setObjetivo(String objetivo) {
		this.objetivo = objetivo;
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

	public Integer getIdRecursoAsignado() {
		return idRecursoAsignado;
	}

	public void setIdRecursoAsignado(Integer idRecursoAsignado) {
		this.idRecursoAsignado = idRecursoAsignado;
	}

	public Integer getEstatusActualRecurso() {
		return estatusActualRecurso;
	}

	public void setEstatusActualRecurso(Integer estatusActualRecurso) {
		this.estatusActualRecurso = estatusActualRecurso;
	}

}
