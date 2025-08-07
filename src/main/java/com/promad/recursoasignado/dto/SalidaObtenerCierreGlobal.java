package com.promad.recursoasignado.dto;

import java.util.List;

public class SalidaObtenerCierreGlobal {

	private int id_tipo_cierre;
	private String nombre_tipo;
	private String cierre_global;
	private List<InstitucionesCierreGlobalDTO> instituciones;

	public int getId_tipo_cierre() {
		return id_tipo_cierre;
	}

	public void setId_tipo_cierre(int id_tipo_cierre) {
		this.id_tipo_cierre = id_tipo_cierre;
	}

	public String getNombre_tipo() {
		return nombre_tipo;
	}

	public void setNombre_tipo(String nombre_tipo) {
		this.nombre_tipo = nombre_tipo;
	}

	public String getCierre_global() {
		return cierre_global;
	}

	public void setCierre_global(String cierre_global) {
		this.cierre_global = cierre_global;
	}

	public List<InstitucionesCierreGlobalDTO> getInstituciones() {
		return instituciones;
	}

	public void setInstituciones(List<InstitucionesCierreGlobalDTO> instituciones) {
		this.instituciones = instituciones;
	}

}
