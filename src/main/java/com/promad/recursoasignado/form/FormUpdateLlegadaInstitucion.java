package com.promad.recursoasignado.form;

public class FormUpdateLlegadaInstitucion {

	private String uuid;
	private String idUsuario;
	private String idInstitucion;
	private String idRecurso;
	private String idTipoMovimiento; // movimiento que ya tiene la unidad

	private Boolean trasladandoPersonas;
	private String numeroPersonasEntregadas;
	private String idDetenidoLesionadoInst;
	private String modificadoPor;
	private String idEvento;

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

	public String getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(String idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(String idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getIdTipoMovimiento() {
		return idTipoMovimiento;
	}

	public void setIdTipoMovimiento(String idTipoMovimiento) {
		this.idTipoMovimiento = idTipoMovimiento;
	}

	public Boolean getTrasladandoPersonas() {
		return trasladandoPersonas;
	}

	public void setTrasladandoPersonas(Boolean trasladandoPersonas) {
		this.trasladandoPersonas = trasladandoPersonas;
	}

	public String getNumeroPersonasEntregadas() {
		return numeroPersonasEntregadas;
	}

	public void setNumeroPersonasEntregadas(String numeroPersonasEntregadas) {
		this.numeroPersonasEntregadas = numeroPersonasEntregadas;
	}

	public String getIdDetenidoLesionadoInst() {
		return idDetenidoLesionadoInst;
	}

	public void setIdDetenidoLesionadoInst(String idDetenidoLesionadoInst) {
		this.idDetenidoLesionadoInst = idDetenidoLesionadoInst;
	}

	public String getModificadoPor() {
		return modificadoPor;
	}

	public void setModificadoPor(String modificadoPor) {
		this.modificadoPor = modificadoPor;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

}
