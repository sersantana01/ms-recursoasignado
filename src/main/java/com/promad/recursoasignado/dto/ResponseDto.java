package com.promad.recursoasignado.dto;

public class ResponseDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA HOMOLOGAR LAS
							// RESPUESTAS

	private String responseData;
	private String ip;
	private String erroresValidacion;

	public ResponseDto() {

	}

	public String getResponseData() {
		return responseData;
	}

	public void setResponseData(String responseData) {
		this.responseData = responseData;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public String getErroresValidacion() {
		return erroresValidacion;
	}

	public void setErroresValidacion(String erroresValidacion) {
		this.erroresValidacion = erroresValidacion;
	}

}
