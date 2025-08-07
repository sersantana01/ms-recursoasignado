package com.promad.recursoasignado.form;

public class FormInsertDetalleLesionado {

	private String uuid;
	private String idRecurso;
	private String idEvento;
	private String fechaHora;
	private String creadoPor;
	private String nombreCompletoPersona;
	private String domicilio;
	private String sexo;
	private String edad;
	private String tipoAtencion;// no es catalogo
	private String tipoPaciente; // catalogo
	private String tipoLesionado;
	private String idInstitucionDestino; // catalogo
	private Boolean atendidaEnLugar;
	private Boolean requiereTraslado;
	private String idRegistroLesionados;

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(String idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

	public String getFechaHora() {
		return fechaHora;
	}

	public void setFechaHora(String fechaHora) {
		this.fechaHora = fechaHora;
	}

	public String getCreadoPor() {
		return creadoPor;
	}

	public void setCreadoPor(String creadoPor) {
		this.creadoPor = creadoPor;
	}

	public String getNombreCompletoPersona() {
		return nombreCompletoPersona;
	}

	public void setNombreCompletoPersona(String nombreCompletoPersona) {
		this.nombreCompletoPersona = nombreCompletoPersona;
	}

	public String getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getEdad() {
		return edad;
	}

	public void setEdad(String edad) {
		this.edad = edad;
	}

	public String getTipoAtencion() {
		return tipoAtencion;
	}

	public void setTipoAtencion(String tipoAtencion) {
		this.tipoAtencion = tipoAtencion;
	}

	public String getTipoPaciente() {
		return tipoPaciente;
	}

	public void setTipoPaciente(String tipoPaciente) {
		this.tipoPaciente = tipoPaciente;
	}

	public String getTipoLesionado() {
		return tipoLesionado;
	}

	public void setTipoLesionado(String tipoLesionado) {
		this.tipoLesionado = tipoLesionado;
	}

	public String getIdInstitucionDestino() {
		return idInstitucionDestino;
	}

	public void setIdInstitucionDestino(String idInstitucionDestino) {
		this.idInstitucionDestino = idInstitucionDestino;
	}

	public Boolean getAtendidaEnLugar() {
		return atendidaEnLugar;
	}

	public void setAtendidaEnLugar(Boolean atendidaEnLugar) {
		this.atendidaEnLugar = atendidaEnLugar;
	}

	public Boolean getRequiereTraslado() {
		return requiereTraslado;
	}

	public void setRequiereTraslado(Boolean requiereTraslado) {
		this.requiereTraslado = requiereTraslado;
	}

	public String getIdRegistroLesionados() {
		return idRegistroLesionados;
	}

	public void setIdRegistroLesionados(String idRegistroLesionados) {
		this.idRegistroLesionados = idRegistroLesionados;
	}

}
