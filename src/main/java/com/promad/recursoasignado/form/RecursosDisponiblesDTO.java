package com.promad.recursoasignado.form;

public class RecursosDisponiblesDTO {

	private Integer uuid;
	private Integer idInstitucion;
	private Integer idTipoMovimiento;
	private Integer idRecursoTraslado;
	private Integer idRecurso;

	public Integer getIdRecursoTraslado() {
		return idRecursoTraslado;
	}

	public void setIdRecursoTraslado(Integer idRecursoTraslado) {
		this.idRecursoTraslado = idRecursoTraslado;
	}

	public Integer getUuid() {
		return uuid;
	}

	public void setUuid(Integer uuid) {
		this.uuid = uuid;
	}

	public Integer getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public Integer getIdTipoMovimiento() {
		return idTipoMovimiento;
	}

	public void setIdTipoMovimiento(Integer idTipoMovimiento) {
		this.idTipoMovimiento = idTipoMovimiento;
	}

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

}
