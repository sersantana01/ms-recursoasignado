package com.promad.recursoasignado.dto.recurso;

public class RespuestaRazonInstDTO {

	private String INSERTADO;
	private String INST_PENDIENTES_CIERRE;
	private String MENSAJE;
	private String FECHA_RAZONAMIENTO;
	private String ID_INSTITUCION_RAZONAMIENTO;
	
	private String codigoORDS;
	private String codigoInternoORDS;
	private String estatusORDS;
	private Boolean hasReplicacion;
	private String mensajeORDS;
	private String tipoRespuesta;
	

	public String getID_INSTITUCION_RAZONAMIENTO() {
		return ID_INSTITUCION_RAZONAMIENTO;
	}

	public void setID_INSTITUCION_RAZONAMIENTO(String iD_INSTITUCION_RAZONAMIENTO) {
		ID_INSTITUCION_RAZONAMIENTO = iD_INSTITUCION_RAZONAMIENTO;
	}

	public String getINSERTADO() {
		return INSERTADO;
	}

	public void setINSERTADO(String iNSERTADO) {
		INSERTADO = iNSERTADO;
	}

	public String getINST_PENDIENTES_CIERRE() {
		return INST_PENDIENTES_CIERRE;
	}

	public void setINST_PENDIENTES_CIERRE(String iNST_PENDIENTES_CIERRE) {
		INST_PENDIENTES_CIERRE = iNST_PENDIENTES_CIERRE;
	}

	public String getMENSAJE() {
		return MENSAJE;
	}

	public void setMENSAJE(String mENSAJE) {
		MENSAJE = mENSAJE;
	}

	public String getFECHA_RAZONAMIENTO() {
		return FECHA_RAZONAMIENTO;
	}

	public void setFECHA_RAZONAMIENTO(String fECHA_RAZONAMIENTO) {
		FECHA_RAZONAMIENTO = fECHA_RAZONAMIENTO;
	}

	public String getCodigoORDS() {
		return codigoORDS;
	}

	public void setCodigoORDS(String codigoORDS) {
		this.codigoORDS = codigoORDS;
	}

	public String getCodigoInternoORDS() {
		return codigoInternoORDS;
	}

	public void setCodigoInternoORDS(String codigoInternoORDS) {
		this.codigoInternoORDS = codigoInternoORDS;
	}

	public String getEstatusORDS() {
		return estatusORDS;
	}

	public void setEstatusORDS(String estatusORDS) {
		this.estatusORDS = estatusORDS;
	}

	public Boolean getHasReplicacion() {
		return hasReplicacion;
	}

	public void setHasReplicacion(Boolean hasReplicacion) {
		this.hasReplicacion = hasReplicacion;
	}

	public String getMensajeORDS() {
		return mensajeORDS;
	}

	public void setMensajeORDS(String mensajeORDS) {
		this.mensajeORDS = mensajeORDS;
	}

	public String getTipoRespuesta() {
		return tipoRespuesta;
	}

	public void setTipoRespuesta(String tipoRespuesta) {
		this.tipoRespuesta = tipoRespuesta;
	}

}
