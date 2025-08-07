package com.promad.recursoasignado.dto;

public class RecursosDisponiblesDetalleDTO {

	private Integer uuid;
	private Integer id_recurso_traslado;
	private String  nombre_recurso;
	private Integer id_tipo_recurso;
	private Integer id_grupo_recurso;
	private String  grupo;
	private Integer id_institucion;
	private Integer id_zona_patrullaje;
	private String  clave_zona_patrullaje;

	public Integer getUuid() {
		return uuid;
	}

	public void setUuid(Integer uuid) {
		this.uuid = uuid;
	}

	public Integer getId_recurso_traslado() {
		return id_recurso_traslado;
	}

	public void setId_recurso_traslado(Integer id_recurso_traslado) {
		this.id_recurso_traslado = id_recurso_traslado;
	}

	public String getNombre_recurso() {
		return nombre_recurso;
	}

	public void setNombre_recurso(String nombre_recurso) {
		this.nombre_recurso = nombre_recurso;
	}

	public Integer getId_tipo_recurso() {
		return id_tipo_recurso;
	}

	public void setId_tipo_recurso(Integer id_tipo_recurso) {
		this.id_tipo_recurso = id_tipo_recurso;
	}

	public Integer getId_grupo_recurso() {
		return id_grupo_recurso;
	}

	public void setId_grupo_recurso(Integer id_grupo_recurso) {
		this.id_grupo_recurso = id_grupo_recurso;
	}

	public String getGrupo() {
		return grupo;
	}

	public void setGrupo(String grupo) {
		this.grupo = grupo;
	}

	public Integer getId_institucion() {
		return id_institucion;
	}

	public void setId_institucion(Integer id_institucion) {
		this.id_institucion = id_institucion;
	}

	public Integer getId_zona_patrullaje() {
		return id_zona_patrullaje;
	}

	public void setId_zona_patrullaje(Integer id_zona_patrullaje) {
		this.id_zona_patrullaje = id_zona_patrullaje;
	}

	public String getClave_zona_patrullaje() {
		return clave_zona_patrullaje;
	}

	public void setClave_zona_patrullaje(String clave_zona_patrullaje) {
		this.clave_zona_patrullaje = clave_zona_patrullaje;
	}

}
