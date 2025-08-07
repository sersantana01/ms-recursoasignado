package com.promad.recursoasignado.dto;

import com.promad.recursoasignado.annotations.Element;
import com.promad.recursoasignado.annotations.Id;
import com.promad.recursoasignado.dto.recurso.BaseDTO;

public class RecursoRevisionDTO extends BaseDTO {

	private String calle;
	private String calle1;
	private String calle2;
	private String fechaInicio;
	private int numero;
	private Integer idColonia;
	private Integer idMotivoRevision;
	private Integer idMunicipio;
	private Integer idRecurso;
	private String lugar;
	private String observacion;
	private Integer idObjetoInvolucrado;
	private Integer idPersonaInvolucrada;
	private Integer idRecursoAsignado;
	private Integer idVehiculoInvolucrado;
	private String uuidOrigen;
	private Integer uuid;

	public Integer getUuid() {
		return uuid;
	}

	public void setUuid(Integer uuid) {
		this.uuid = uuid;
	}

	@Id
	@Element("id_recurso_revision")
	private Integer idRecursoRevicion;

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getCalle1() {
		return calle1;
	}

	public void setCalle1(String calle1) {
		this.calle1 = calle1;
	}

	public String getCalle2() {
		return calle2;
	}

	public void setCalle2(String calle2) {
		this.calle2 = calle2;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public Integer getIdColonia() {
		return idColonia;
	}

	public void setIdColonia(Integer idColonia) {
		this.idColonia = idColonia;
	}

	public Integer getIdMotivoRevision() {
		return idMotivoRevision;
	}

	public void setIdMotivoRevision(Integer idMotivoRevision) {
		this.idMotivoRevision = idMotivoRevision;
	}

	public Integer getIdMunicipio() {
		return idMunicipio;
	}

	public void setIdMunicipio(Integer idMunicipio) {
		this.idMunicipio = idMunicipio;
	}

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getLugar() {
		return lugar;
	}

	public void setLugar(String lugar) {
		this.lugar = lugar;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public Integer getIdRecursoRevicion() {
		return idRecursoRevicion;
	}

	public void setIdRecursoRevicion(Integer idRecursoRevicion) {
		this.idRecursoRevicion = idRecursoRevicion;
	}

	public Integer getIdObjetoInvolucrado() {
		return idObjetoInvolucrado;
	}

	public void setIdObjetoInvolucrado(Integer idObjetoInvolucrado) {
		this.idObjetoInvolucrado = idObjetoInvolucrado;
	}

	public Integer getIdPersonaInvolucrada() {
		return idPersonaInvolucrada;
	}

	public void setIdPersonaInvolucrada(Integer idPersonaInvolucrada) {
		this.idPersonaInvolucrada = idPersonaInvolucrada;
	}

	public Integer getIdRecursoAsignado() {
		return idRecursoAsignado;
	}

	public void setIdRecursoAsignado(Integer idRecursoAsignado) {
		this.idRecursoAsignado = idRecursoAsignado;
	}

	public Integer getIdVehiculoInvolucrado() {
		return idVehiculoInvolucrado;
	}

	public void setIdVehiculoInvolucrado(Integer idVehiculoInvolucrado) {
		this.idVehiculoInvolucrado = idVehiculoInvolucrado;
	}

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

}
