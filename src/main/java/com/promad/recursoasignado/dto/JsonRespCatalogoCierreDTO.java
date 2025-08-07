package com.promad.recursoasignado.dto;

public class JsonRespCatalogoCierreDTO {

	private Integer id_tipo_cierre;
	private String nombre_tipo;
	private String lesionados;
	private String detenidos;
	private String muertos;

	public Integer getId_tipo_cierre() {
		return id_tipo_cierre;
	}

	public void setId_tipo_cierre(Integer id_tipo_cierre) {
		this.id_tipo_cierre = id_tipo_cierre;
	}

	public String getNombre_tipo() {
		return nombre_tipo;
	}

	public void setNombre_tipo(String nombre_tipo) {
		this.nombre_tipo = nombre_tipo;
	}

	public String getLesionados() {
		return lesionados;
	}

	public void setLesionados(String lesionados) {
		this.lesionados = lesionados;
	}

	public String getDetenidos() {
		return detenidos;
	}

	public void setDetenidos(String detenidos) {
		this.detenidos = detenidos;
	}

	public String getMuertos() {
		return muertos;
	}

	public void setMuertos(String muertos) {
		this.muertos = muertos;
	}

}
