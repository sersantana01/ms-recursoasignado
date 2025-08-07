package com.promad.recursoasignado.dto;

public class JsonResponseIncidenteNoAtendidoDTO {

	private String CANCELADO;
	private String MENSAJE;
	private String FOLIO;
	private String CUENTA;
	private String ID_INSTITUCION_ASIGNADA;

	public String getID_INSTITUCION_ASIGNADA() {
		return ID_INSTITUCION_ASIGNADA;
	}

	public void setID_INSTITUCION_ASIGNADA(String iD_INSTITUCION_ASIGNADA) {
		ID_INSTITUCION_ASIGNADA = iD_INSTITUCION_ASIGNADA;
	}

	public String getFOLIO() {
		return FOLIO;
	}

	public void setFOLIO(String fOLIO) {
		FOLIO = fOLIO;
	}

	public String getCUENTA() {
		return CUENTA;
	}

	public void setCUENTA(String cUENTA) {
		CUENTA = cUENTA;
	}

	public String getCANCELADO() {
		return CANCELADO;
	}

	public void setCANCELADO(String cANCELADO) {
		CANCELADO = cANCELADO;
	}

	public String getMENSAJE() {
		return MENSAJE;
	}

	public void setMENSAJE(String mENSAJE) {
		MENSAJE = mENSAJE;
	}

}
