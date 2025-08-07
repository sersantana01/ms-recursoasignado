package com.promad.recursoasignado.dto;

public class ResponseAntesDeLiberarDTO {
	
	private String INSERTADO;
	private String ID_RECURSO_ASG;
	private String ULTIMO_ESTATUS;
	private String CUENTA;
	private String FOLIO;
	private String INSTITUCION_ASIGNADA;
	
	public String getINSERTADO() {
		return INSERTADO;
	}
	public void setINSERTADO(String iNSERTADO) {
		INSERTADO = iNSERTADO;
	}
	public String getID_RECURSO_ASG() {
		return ID_RECURSO_ASG;
	}
	public void setID_RECURSO_ASG(String iD_RECURSO_ASG) {
		ID_RECURSO_ASG = iD_RECURSO_ASG;
	}
	public String getULTIMO_ESTATUS() {
		return ULTIMO_ESTATUS;
	}
	public void setULTIMO_ESTATUS(String uLTIMO_ESTATUS) {
		ULTIMO_ESTATUS = uLTIMO_ESTATUS;
	}
	public String getCUENTA() {
		return CUENTA;
	}
	public void setCUENTA(String cUENTA) {
		CUENTA = cUENTA;
	}
	public String getFOLIO() {
		return FOLIO;
	}
	public void setFOLIO(String fOLIO) {
		FOLIO = fOLIO;
	}
	public String getINSTITUCION_ASIGNADA() {
		return INSTITUCION_ASIGNADA;
	}
	public void setINSTITUCION_ASIGNADA(String iNSTITUCION_ASIGNADA) {
		INSTITUCION_ASIGNADA = iNSTITUCION_ASIGNADA;
	}
}
