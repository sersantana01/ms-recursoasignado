package com.promad.recursoasignado.dto;

import java.util.List;

public class RecursoJson {

	private String folio;
	private Integer id_evento;
	private int id_institucion;
	private String nombre_institucion;
	private String id_zona_patrullaje;
	private String nombre_grupo;
	private int id_recurso;
	private String nombre_recurso;
	private int id_recurso_asignado;
	private int id_tipo_movimiento;
	private int id_elemento;
	private String nombre_elemento;
	private String apellido_p;
	private String apellido_m;
	private String descripcion;
	private String nombre_zp;
	private String list_zp;
	private String list_cuadrantes;
	private String list_sectores;
	private Integer id_tipo_recurso;
	private String nombre_tipo_recurso;
	private String icono;
	private String codigo_color;

	public String getCodigo_color() {
		return codigo_color;
	}

	public void setCodigo_color(String codigo_color) {
		this.codigo_color = codigo_color;
	}

	public Integer getId_tipo_recurso() {
		return id_tipo_recurso;
	}

	public void setId_tipo_recurso(Integer id_tipo_recurso) {
		this.id_tipo_recurso = id_tipo_recurso;
	}

	public String getNombre_tipo_recurso() {
		return nombre_tipo_recurso;
	}

	public void setNombre_tipo_recurso(String nombre_tipo_recurso) {
		this.nombre_tipo_recurso = nombre_tipo_recurso;
	}

	public String getIcono() {
		return icono;
	}

	public void setIcono(String icono) {
		this.icono = icono;
	}

	// private List<SectorJson> sectores;

	public String getList_sectores() {
		return list_sectores;
	}

	public void setList_sectores(String list_sectores) {
		this.list_sectores = list_sectores;
	}

	public String getList_zp() {
		return list_zp;
	}

	public void setList_zp(String list_zp) {
		this.list_zp = list_zp;
	}

	public String getList_cuadrantes() {
		return list_cuadrantes;
	}

	public void setList_cuadrantes(String list_cuadrantes) {
		this.list_cuadrantes = list_cuadrantes;
	}

	/*
	 * public List<SectorJson> getSectores() { return sectores; }
	 * 
	 * public void setSectores(List<SectorJson> sectores) { this.sectores =
	 * sectores; }
	 */

	public String getNombre_zp() {
		return nombre_zp;
	}

	public void setNombre_zp(String nombre_zp) {
		this.nombre_zp = nombre_zp;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	private List<ElementoRecurso> elementosAsignados;

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public Integer getId_evento() {
		return id_evento;
	}

	public void setId_evento(Integer id_evento) {
		this.id_evento = id_evento;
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

	public String getId_zona_patrullaje() {
		return id_zona_patrullaje;
	}

	public void setId_zona_patrullaje(String id_zona_patrullaje) {
		this.id_zona_patrullaje = id_zona_patrullaje;
	}

	public String getNombre_grupo() {
		return nombre_grupo;
	}

	public void setNombre_grupo(String nombre_grupo) {
		this.nombre_grupo = nombre_grupo;
	}

	public int getId_recurso() {
		return id_recurso;
	}

	public void setId_recurso(int id_recurso) {
		this.id_recurso = id_recurso;
	}

	public String getNombre_recurso() {
		return nombre_recurso;
	}

	public void setNombre_recurso(String nombre_recurso) {
		this.nombre_recurso = nombre_recurso;
	}

	public int getId_recurso_asignado() {
		return id_recurso_asignado;
	}

	public void setId_recurso_asignado(int id_recurso_asignado) {
		this.id_recurso_asignado = id_recurso_asignado;
	}

	public int getId_tipo_movimiento() {
		return id_tipo_movimiento;
	}

	public void setId_tipo_movimiento(int id_tipo_movimiento) {
		this.id_tipo_movimiento = id_tipo_movimiento;
	}

	/*
	 * public String getNombre_movimiento() { return nombre_movimiento; }
	 * 
	 * public void setNombre_movimiento(String nombre_movimiento) {
	 * this.nombre_movimiento = nombre_movimiento; }
	 */

	public int getId_elemento() {
		return id_elemento;
	}

	public void setId_elemento(int id_elemento) {
		this.id_elemento = id_elemento;
	}

	public String getNombre_elemento() {
		return nombre_elemento;
	}

	public void setNombre_elemento(String nombre_elemento) {
		this.nombre_elemento = nombre_elemento;
	}

	public String getApellido_p() {
		return apellido_p;
	}

	public void setApellido_p(String apellido_p) {
		this.apellido_p = apellido_p;
	}

	public String getApellido_m() {
		return apellido_m;
	}

	public void setApellido_m(String apellido_m) {
		this.apellido_m = apellido_m;
	}

	public List<ElementoRecurso> getElementosAsignados() {
		return elementosAsignados;
	}

	public void setElementosAsignados(List<ElementoRecurso> elementosAsignados) {
		this.elementosAsignados = elementosAsignados;
	}

}
