package com.promad.recursoasignado.dto;

/**
 * Luis Casas Transferir
 */

public class RecursoTrasladoDTO {

	private Integer id_tipo_movimiento;
	private String descripcion;
	private Integer id_recurso_asignado;
	private String codigo_color;
	private Integer id_institucion;
	private Integer id_recurso;
	private String nombre_recurso;
	private String zps;

	/* para pruebas */
	private String  mensaje;
	private String  nombre;
	private Integer id_tipo_persona_inv;
	private Integer id_recurso_traslado;
	private Integer id_detenido_lesionado;
	private String estatus_transferido;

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

	public Integer getId_recurso_asignado() {
		return id_recurso_asignado;
	}

	public void setId_recurso_asignado(Integer id_recurso_asignado) {
		this.id_recurso_asignado = id_recurso_asignado;
	}

	public String getCodigo_color() {
		return codigo_color;
	}

	public void setCodigo_color(String codigo_color) {
		this.codigo_color = codigo_color;
	}

	public Integer getId_institucion() {
		return id_institucion;
	}

	public void setId_institucion(Integer id_institucion) {
		this.id_institucion = id_institucion;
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

	public String getZps() {
		return zps;
	}

	public void setZps(String zps) {
		this.zps = zps;
	}

	/* para pruebas */
	
	
	
	public Integer getId_tipo_persona_inv() {
		return id_tipo_persona_inv;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public void setId_tipo_persona_inv(Integer id_tipo_persona_inv) {
		this.id_tipo_persona_inv = id_tipo_persona_inv;
	}

	public Integer getId_recurso_traslado() {
		return id_recurso_traslado;
	}

	public void setId_recurso_traslado(Integer id_recurso_traslado) {
		this.id_recurso_traslado = id_recurso_traslado;
	}

	public Integer getId_detenido_lesionado() {
		return id_detenido_lesionado;
	}

	public void setId_detenido_lesionado(Integer id_detenido_lesionado) {
		this.id_detenido_lesionado = id_detenido_lesionado;
	}

	public String getEstatus_transferido() {
		return estatus_transferido;
	}

	public void setEstatus_transferido(String estatus_transferido) {
		this.estatus_transferido = estatus_transferido;
	}

}
