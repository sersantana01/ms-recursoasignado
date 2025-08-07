package com.promad.recursoasignado.dto.ws;

public class Mensaje {

	private String codigoColor;
	private String descripcion;
	private String folio;
	private Integer idEvento;
	private Integer idInstAsignada;
	private Integer idRecurso;
	private Integer idTipoMovimiento;
	private Integer idRecursoAsignado;
	private Integer idInstitucion;

	private String nombreMovimiento;
	private String nombreRecurso;
	private String icono;

	private String estatus;
	private String tipoAccion;
	private Integer idInsAsignada;
	private String deleteIncidente;
	private Integer uuid;

	private Boolean banderaConfirmado;
	private Boolean confirmado;

	private String descripcionMensajeError;
	private String codigoInternoError;

	public String getDescripcionMensajeError() {
		return descripcionMensajeError;
	}

	public void setDescripcionMensajeError(String descripcionMensajeError) {
		this.descripcionMensajeError = descripcionMensajeError;
	}

	public String getCodigoInternoError() {
		return codigoInternoError;
	}

	public void setCodigoInternoError(String codigoInternoError) {
		this.codigoInternoError = codigoInternoError;
	}

	public Boolean getBanderaConfirmado() {
		return banderaConfirmado;
	}

	public void setBanderaConfirmado(Boolean banderaConfirmado) {
		this.banderaConfirmado = banderaConfirmado;
	}

	public Boolean getConfirmado() {
		return confirmado;
	}

	public void setConfirmado(Boolean confirmado) {
		this.confirmado = confirmado;
	}

	public Integer getUuid() {
		return uuid;
	}

	public void setUuid(Integer uuid) {
		this.uuid = uuid;
	}

	public Integer getIdInsAsignada() {
		return idInsAsignada;
	}

	public void setIdInsAsignada(Integer idInsAsignada) {
		this.idInsAsignada = idInsAsignada;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getTipoAccion() {
		return tipoAccion;
	}

	public void setTipoAccion(String tipoAccion) {
		this.tipoAccion = tipoAccion;
	}

	public String getDeleteIncidente() {
		return deleteIncidente;
	}

	public void setDeleteIncidente(String deleteIncidente) {
		this.deleteIncidente = deleteIncidente;
	}

	public String getNombreMovimiento() {
		return nombreMovimiento;
	}

	public void setNombreMovimiento(String nombreMovimiento) {
		this.nombreMovimiento = nombreMovimiento;
	}

	public String getNombreRecurso() {
		return nombreRecurso;
	}

	public void setNombreRecurso(String nombreRecurso) {
		this.nombreRecurso = nombreRecurso;
	}

	public String getIcono() {
		return icono;
	}

	public void setIcono(String icono) {
		this.icono = icono;
	}

	public String getCodigoColor() {
		return codigoColor;
	}

	public void setCodigoColor(String codigoColor) {
		this.codigoColor = codigoColor;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public Integer getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}

	public Integer getIdInstAsignada() {
		return idInstAsignada;
	}

	public void setIdInstAsignada(Integer idInstAsignada) {
		this.idInstAsignada = idInstAsignada;
	}

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

	public Integer getIdTipoMovimiento() {
		return idTipoMovimiento;
	}

	public void setIdTipoMovimiento(Integer idTipoMovimiento) {
		this.idTipoMovimiento = idTipoMovimiento;
	}

	public Integer getIdRecursoAsignado() {
		return idRecursoAsignado;
	}

	public void setIdRecursoAsignado(Integer idRecursoAsignado) {
		this.idRecursoAsignado = idRecursoAsignado;
	}

	public Integer getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

}
