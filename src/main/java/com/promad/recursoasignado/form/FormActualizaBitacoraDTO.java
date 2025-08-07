package com.promad.recursoasignado.form;

public class FormActualizaBitacoraDTO {
	
	private String uuid;
	private String idFolio;
	private Integer idMotivo;
	private Integer idTipoMovimiento;
	private Integer idUsuario;
	private String descripcion;
	private String corporacion;
	private String fechaInsercion;
	private String direccionIP;
	private Integer idEvento;
	private String idMovimientoRecurso;

	private Integer idInstAsignada;
	private Integer idInstitucion;

	private Integer idRol;
	private Integer idRecurso;

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

	public Integer getIdRol() {
		return idRol;
	}

	public void setIdRol(Integer idRol) {
		this.idRol = idRol;
	}

	public Integer getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getIdFolio() {
		return idFolio;
	}

	public void setIdFolio(String idFolio) {
		this.idFolio = idFolio;
	}

	public Integer getIdMotivo() {
		return idMotivo;
	}

	public void setIdMotivo(Integer idMotivo) {
		this.idMotivo = idMotivo;
	}

	public Integer getIdTipoMovimiento() {
		return idTipoMovimiento;
	}

	public void setIdTipoMovimiento(Integer idTipoMovimiento) {
		this.idTipoMovimiento = idTipoMovimiento;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getCorporacion() {
		return corporacion;
	}

	public void setCorporacion(String corporacion) {
		this.corporacion = corporacion;
	}

	public String getFechaInsercion() {
		return fechaInsercion;
	}

	public void setFechaInsercion(String fechaInsercion) {
		this.fechaInsercion = fechaInsercion;
	}

	public String getDireccionIP() {
		return direccionIP;
	}

	public void setDireccionIP(String direccionIP) {
		this.direccionIP = direccionIP;
	}

	public Integer getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}

	public String getIdMovimientoRecurso() {
		return idMovimientoRecurso;
	}

	public void setIdMovimientoRecurso(String idMovimientoRecurso) {
		this.idMovimientoRecurso = idMovimientoRecurso;
	}

	public Integer getIdInstAsignada() {
		return idInstAsignada;
	}

	public void setIdInstAsignada(Integer idInstAsignada) {
		this.idInstAsignada = idInstAsignada;
	}

}
