package com.promad.recursoasignado.dto;

public class SalidaRecursoPuntoFijo {

	private String uuidOrigen;
	private String uuid;
	private String observacion;
	private Integer idMovimientoRecurso;
	private String fechaFin;
	private String direccionIp;
	private Integer modificadoPor;
	private Integer idRecurso;

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public Integer getIdMovimientoRecurso() {
		return idMovimientoRecurso;
	}

	public void setIdMovimientoRecurso(Integer idMovimientoRecurso) {
		this.idMovimientoRecurso = idMovimientoRecurso;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getDireccionIp() {
		return direccionIp;
	}

	public void setDireccionIp(String direccionIp) {
		this.direccionIp = direccionIp;
	}

	public Integer getModificadoPor() {
		return modificadoPor;
	}

	public void setModificadoPor(Integer modificadoPor) {
		this.modificadoPor = modificadoPor;
	}

}
