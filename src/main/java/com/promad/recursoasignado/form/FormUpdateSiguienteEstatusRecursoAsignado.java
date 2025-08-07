package com.promad.recursoasignado.form;

public class FormUpdateSiguienteEstatusRecursoAsignado {

	private String uuid;
	private String idUsuario;
	private String idInstitucionAsignada;
	private String idRecurso;
	private String idTipoMovimientoActual; // movimiento que ya tiene la unidad
	private String tipoMovimientoActualTexto; // movimiento que ya tiene la unidad

	private Boolean enTrasladandoPersonas;
	private Boolean enZpOperativa;

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getIdInstitucionAsignada() {
		return idInstitucionAsignada;
	}

	public void setIdInstitucionAsignada(String idInstitucionAsignada) {
		this.idInstitucionAsignada = idInstitucionAsignada;
	}

	public String getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(String idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getIdTipoMovimientoActual() {
		return idTipoMovimientoActual;
	}

	public void setIdTipoMovimientoActual(String idTipoMovimientoActual) {
		this.idTipoMovimientoActual = idTipoMovimientoActual;
	}

	public Boolean getEnTrasladandoPersonas() {
		return enTrasladandoPersonas;
	}

	public void setEnTrasladandoPersonas(Boolean enTrasladandoPersonas) {
		this.enTrasladandoPersonas = enTrasladandoPersonas;
	}

	public Boolean getEnZpOperativa() {
		return enZpOperativa;
	}

	public void setEnZpOperativa(Boolean enZpOperativa) {
		this.enZpOperativa = enZpOperativa;
	}

	public String getTipoMovimientoActualTexto() {
		return tipoMovimientoActualTexto;
	}

	public void setTipoMovimientoActualTexto(String tipoMovimientoActualTexto) {
		this.tipoMovimientoActualTexto = tipoMovimientoActualTexto;
	}

}
