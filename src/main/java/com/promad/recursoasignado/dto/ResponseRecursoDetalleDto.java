package com.promad.recursoasignado.dto;

public class ResponseRecursoDetalleDto { 

	private Integer uuid;
	private String folio;
	private String id_evento;
	private Integer id_recurso;
	private String id_inst_asignada;
	private String nombre_recurso;
	private Integer id_tipo_recurso;
	private String nombre_tipo_recurso;
	private String icono;
	private Integer id_recurso_asignado;
	private Integer id_institucion;
	private String nombre_institucion;
	private Integer id_tipo_movimiento;
	private String descripcion;
	private String codigo_color;
	private String zps;
	private Boolean confirmado;
	
	
	public Boolean getConfirmado() {
		return confirmado;
	}

	public void setConfirmado(Boolean confirmado) {
		this.confirmado = confirmado;
	}

	public String getId_inst_asignada() {
		return id_inst_asignada;
	}

	public void setId_inst_asignada(String id_inst_asignada) {
		this.id_inst_asignada = id_inst_asignada;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public String getId_evento() {
		return id_evento;
	}

	public void setId_evento(String id_evento) {
		this.id_evento = id_evento;
	}

	public Integer getUuid() {
		return uuid;
	}

	public void setUuid(Integer uuid) {
		this.uuid = uuid;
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

	public Integer getId_recurso_asignado() {
		return id_recurso_asignado;
	}

	public void setId_recurso_asignado(Integer id_recurso_asignado) {
		this.id_recurso_asignado = id_recurso_asignado;
	}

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

	public Integer getId_institucion() {
		return id_institucion;
	}

	public void setId_institucion(Integer id_institucion) {
		this.id_institucion = id_institucion;
	}

	public String getNombre_institucion() {
		return nombre_institucion;
	}

	public void setNombre_institucion(String nombre_institucion) {
		this.nombre_institucion = nombre_institucion;
	}

	public Integer getId_tipo_movimiento() {
		return id_tipo_movimiento;
	}

	public void setId_tipo_movimiento(Integer id_tipo_movimiento) {
		this.id_tipo_movimiento = id_tipo_movimiento;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getCodigo_color() {
		return codigo_color;
	}

	public void setCodigo_color(String codigo_color) {
		this.codigo_color = codigo_color;
	}

	public String getZps() {
		return zps;
	}

	public void setZps(String zps) {
		this.zps = zps;
	}

}
