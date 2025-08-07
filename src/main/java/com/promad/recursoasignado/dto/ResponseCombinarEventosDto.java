package com.promad.recursoasignado.dto;

public class ResponseCombinarEventosDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA
											// HOMOLOGAR RESPUESTAS

	private String codigo_error;
	private String estatus;
	private String mensaje;
	private String folio_asociado;
	private String motivo_asociado;
	private String folio_duplicado;
	private String motivo_duplicado;

	// setERROR_FRONT
	private String errorFront;

	public String getFolio_asociado() {
		return folio_asociado;
	}

	public void setFolio_asociado(String folio_asociado) {
		this.folio_asociado = folio_asociado;
	}

	public String getMotivo_asociado() {
		return motivo_asociado;
	}

	public void setMotivo_asociado(String motivo_asociado) {
		this.motivo_asociado = motivo_asociado;
	}

	public String getFolio_duplicado() {
		return folio_duplicado;
	}

	public void setFolio_duplicado(String folio_duplicado) {
		this.folio_duplicado = folio_duplicado;
	}

	public String getMotivo_duplicado() {
		return motivo_duplicado;
	}

	public void setMotivo_duplicado(String motivo_duplicado) {
		this.motivo_duplicado = motivo_duplicado;
	}

	public String getErrorFront() {
		return errorFront;
	}

	public void setErrorFront(String errorFront) {
		this.errorFront = errorFront;
	}

	public String getCodigo_error() {
		return codigo_error;
	}

	public void setCodigo_error(String codigo_error) {
		this.codigo_error = codigo_error;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

}
