package com.promad.recursoasignado.dto.ws;

public class InstitucionAsignadasNuevasSaveEWs {

	private String icono;
	private int id_inst_asignada;
	private int id_institucion;
	private String nombre_institucion;
	private String sector;
	private String zp;

	public String getIcono() {
		return icono;
	}

	public void setIcono(String icono) {
		this.icono = icono;
	}

	public int getId_inst_asignada() {
		return id_inst_asignada;
	}

	public void setId_inst_asignada(int id_inst_asignada) {
		this.id_inst_asignada = id_inst_asignada;
	}

	public int getId_institucion() {
		return id_institucion;
	}

	public void setId_institucion(int id_institucion) {
		this.id_institucion = id_institucion;
	}

	public String getNombre_institucion() {
		return nombre_institucion;
	}

	public void setNombre_institucion(String nombre_institucion) {
		this.nombre_institucion = nombre_institucion;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getZp() {
		return zp;
	}

	public void setZp(String zp) {
		this.zp = zp;
	}
}
