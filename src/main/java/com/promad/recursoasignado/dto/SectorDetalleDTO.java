package com.promad.recursoasignado.dto;

public class SectorDetalleDTO {

	private Integer id_recurso;
	private String nombre_recurso;
	private Integer id_centro;
	private String centro;
	private Integer id_alcaldia;
	private String alcaldia;
	private Integer id_sector;
	private String sector;
	private String zps;
	private String cuadrante;

	public Integer getId_recurso() {
		return id_recurso;
	}

	public void setId_recurso(Integer id_recurso) {
		this.id_recurso = id_recurso;
	}

	public String getNombre_recurso() {
		return nombre_recurso;
	}

	public void setNombre_recurso(String nombre_recurso) {
		this.nombre_recurso = nombre_recurso;
	}

	public Integer getId_centro() {
		return id_centro;
	}

	public void setId_centro(Integer id_centro) {
		this.id_centro = id_centro;
	}

	public String getCentro() {
		return centro;
	}

	public void setCentro(String centro) {
		this.centro = centro;
	}

	public Integer getId_alcaldia() {
		return id_alcaldia;
	}

	public void setId_alcaldia(Integer id_alcaldia) {
		this.id_alcaldia = id_alcaldia;
	}

	public String getAlcaldia() {
		return alcaldia;
	}

	public void setAlcaldia(String alcaldia) {
		this.alcaldia = alcaldia;
	}

	public Integer getId_sector() {
		return id_sector;
	}

	public void setId_sector(Integer id_sector) {
		this.id_sector = id_sector;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getZps() {
		return zps;
	}

	public void setZps(String zps) {
		this.zps = zps;
	}

	public String getCuadrante() {
		return cuadrante;
	}

	public void setCuadrante(String cuadrante) {
		this.cuadrante = cuadrante;
	}

}
