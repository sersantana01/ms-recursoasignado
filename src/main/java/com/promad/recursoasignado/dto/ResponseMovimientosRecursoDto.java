package com.promad.recursoasignado.dto;

public class ResponseMovimientosRecursoDto { // CLASE PARA LLENAR EN LA RESPUESTA DE CADA SERVICIO PARA
												// HOMOLOGAR RESPUESTAS

	private String INSERTADO;
	private String ERROR;
	private String ID_RECURSO_ASG;
	private String MENSAJE;
	private String ULTIMO_ESTATUS;
	private String ID_MOVIMIENTO;
	private String ERROR_FRONT;
	private String id_det_les_inst_transferido;
	private String razonamientos_faltantes;
	private String NOM_MOVIMIENTO;
	private String NOM_RECURSO;
	private String INST_ASIGNADA;

	private String NOMBRE_RECURSO;
	private String CODIGO_COLOR;
	private String ICONO;
	private String FOLIO;
	private String INTEROPERA_RECURSO;
	private String CONFIRMADO;
	

	private String codigoORDS;
	private String codigoInternoORDS;
	private String estatusORDS;
	private Boolean hasReplicacion;
	private String mensajeORDS;
	private String tipoRespuesta;
	private String NUM_INSTITUCION;
	

	private String ID_RECURSO_ASG_12;
	
	private String FECHA_MOVIMIENTO;
	
	
	
	public String getFECHA_MOVIMIENTO() {
		return FECHA_MOVIMIENTO;
	}

	public void setFECHA_MOVIMIENTO(String fECHA_MOVIMIENTO) {
		FECHA_MOVIMIENTO = fECHA_MOVIMIENTO;
	}

	public String getNUM_INSTITUCION() {
		return NUM_INSTITUCION;
	}

	public void setNUM_INSTITUCION(String nUM_INSTITUCION) {
		NUM_INSTITUCION = nUM_INSTITUCION;
	}

	public String getID_RECURSO_ASG_12() {
		return ID_RECURSO_ASG_12;
	}

	public void setID_RECURSO_ASG_12(String iD_RECURSO_ASG_12) {
		ID_RECURSO_ASG_12 = iD_RECURSO_ASG_12;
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

	public String getINTEROPERA_RECURSO() {
		return INTEROPERA_RECURSO;
	}

	public void setINTEROPERA_RECURSO(String iNTEROPERA_RECURSO) {
		INTEROPERA_RECURSO = iNTEROPERA_RECURSO;
	}

	public String getCONFIRMADO() {
		return CONFIRMADO;
	}

	public void setCONFIRMADO(String cONFIRMADO) {
		CONFIRMADO = cONFIRMADO;
	}

	public String getFOLIO() {
		return FOLIO;
	}

	public void setFOLIO(String fOLIO) {
		FOLIO = fOLIO;
	}

	public String getNOMBRE_RECURSO() {
		return NOMBRE_RECURSO;
	}

	public void setNOMBRE_RECURSO(String nOMBRE_RECURSO) {
		NOMBRE_RECURSO = nOMBRE_RECURSO;
	}

	public String getCODIGO_COLOR() {
		return CODIGO_COLOR;
	}

	public void setCODIGO_COLOR(String cODIGO_COLOR) {
		CODIGO_COLOR = cODIGO_COLOR;
	}

	public String getINST_ASIGNADA() {
		return INST_ASIGNADA;
	}

	public void setINST_ASIGNADA(String iNST_ASIGNADA) {
		INST_ASIGNADA = iNST_ASIGNADA;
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

	public String getRazonamientos_faltantes() {
		return razonamientos_faltantes;
	}

	public void setRazonamientos_faltantes(String razonamientos_faltantes) {
		this.razonamientos_faltantes = razonamientos_faltantes;
	}

	public String getId_det_les_inst_transferido() {
		return id_det_les_inst_transferido;
	}

	public void setId_det_les_inst_transferido(String id_det_les_inst_transferido) {
		this.id_det_les_inst_transferido = id_det_les_inst_transferido;
	}

	public String getID_MOVIMIENTO() {
		return ID_MOVIMIENTO;
	}

	public void setID_MOVIMIENTO(String iD_MOVIMIENTO) {
		ID_MOVIMIENTO = iD_MOVIMIENTO;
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

	public String getULTIMO_ESTATUS() {
		return ULTIMO_ESTATUS;
	}

	public void setULTIMO_ESTATUS(String uLTIMO_ESTATUS) {
		ULTIMO_ESTATUS = uLTIMO_ESTATUS;
	}

	public String getERROR_FRONT() {
		return ERROR_FRONT;
	}

	public void setERROR_FRONT(String eRROR_FRONT) {
		ERROR_FRONT = eRROR_FRONT;
	}

	public String getERROR() {
		return ERROR;
	}

	public void setERROR(String eRROR) {
		ERROR = eRROR;
	}

	public String getINSERTADO() {
		return INSERTADO;
	}

	public void setINSERTADO(String iNSERTADO) {
		INSERTADO = iNSERTADO;
	}

	public String getICONO() {
		return ICONO;
	}

	public void setICONO(String iCONO) {
		ICONO = iCONO;
	}

}
