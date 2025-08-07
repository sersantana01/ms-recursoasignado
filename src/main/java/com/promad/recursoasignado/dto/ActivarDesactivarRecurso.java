package com.promad.recursoasignado.dto;

public class ActivarDesactivarRecurso {

	private Integer uuid;
	private Integer idInstitucion;
	private Integer idEstado;
	private Integer idMunicipio;
	private Integer idGrupoRecurso;
	private Integer creadoPor;
	private Integer modificadoPor;

	private String idRecurso;
	private String izp;
	private String idElementos;
	private String json;

	public Integer getUuid() {
		return uuid;
	}

	public void setUuid(Integer uuid) {
		this.uuid = uuid;
	}

	public Integer getIdGrupoRecurso() {
		return idGrupoRecurso;
	}

	public void setIdGrupoRecurso(Integer idGrupoRecurso) {
		this.idGrupoRecurso = idGrupoRecurso;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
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

	public int getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(int idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(String idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getIzp() {
		return izp;
	}

	public void setIzp(String izp) {
		this.izp = izp;
	}

	public Integer getCreadoPor() {
		return creadoPor;
	}

	public void setCreadoPor(Integer creadoPor) {
		this.creadoPor = creadoPor;
	}

	public Integer getModificadoPor() {
		return modificadoPor;
	}

	public void setModificadoPor(Integer modificadoPor) {
		this.modificadoPor = modificadoPor;
	}

	public String getIdElementos() {
		return idElementos;
	}

	public void setIdElementos(String idElementos) {
		this.idElementos = idElementos;
	}

	public String getJson() {
		return json;
	}

	public void setJson(String json) {
		this.json = json;
	}

}
