package com.promad.recursoasignado.dto;

public class ResponseConfirmaMovRecursoDTO {
	 
	private String ID_INSTITUCION;
	private String ID_RECURSO_ASG;
	private String MENSAJE;
	private String NOM_MOVIMIENTO;
	private String NOM_RECURSO;
	private String ULTIMO_ESTATUS;
	private String CODIGO_COLOR;

	private String  DESC_MOVIMIENTO;
	
	
	
	public String getDESC_MOVIMIENTO() {
		return DESC_MOVIMIENTO;
	}
	public void setDESC_MOVIMIENTO(String dESC_MOVIMIENTO) {
		DESC_MOVIMIENTO = dESC_MOVIMIENTO;
	}
	public String getID_INSTITUCION() {
		return ID_INSTITUCION;
	}
	public void setID_INSTITUCION(String iD_INSTITUCION) {
		ID_INSTITUCION = iD_INSTITUCION;
	}
	public String getID_RECURSO_ASG() {
		return ID_RECURSO_ASG;
	}
	public void setID_RECURSO_ASG(String iD_RECURSO_ASG) {
		ID_RECURSO_ASG = iD_RECURSO_ASG;
	}
	public String getMENSAJE() {
		return MENSAJE;
	}
	public void setMENSAJE(String mENSAJE) {
		MENSAJE = mENSAJE;
	}
	public String getNOM_MOVIMIENTO() {
		return NOM_MOVIMIENTO;
	}
	public void setNOM_MOVIMIENTO(String nOM_MOVIMIENTO) {
		NOM_MOVIMIENTO = nOM_MOVIMIENTO;
	}
	public String getNOM_RECURSO() {
		return NOM_RECURSO;
	}
	public void setNOM_RECURSO(String nOM_RECURSO) {
		NOM_RECURSO = nOM_RECURSO;
	}
	public String getULTIMO_ESTATUS() {
		return ULTIMO_ESTATUS;
	}
	public void setULTIMO_ESTATUS(String uLTIMO_ESTATUS) {
		ULTIMO_ESTATUS = uLTIMO_ESTATUS;
	}
	public String getCODIGO_COLOR() {
		return CODIGO_COLOR;
	}
	public void setCODIGO_COLOR(String cODIGO_COLOR) {
		CODIGO_COLOR = cODIGO_COLOR;
	}
	
	
	
	
	 
}
