package com.promad.recursoasignado.form;

public class FormPersonasTransferidasDTO {

	private String nombre;
	private Integer idTipoPersonaInv;
	private String nombreTipoPersona;
	private Integer idDetenidoLesionado;
	private String estatusTransferido;
	private Integer idInstitucionDestino;
	private String institucionDestino;
	private String nombreRecurso;
	private Integer idRecursoTraslado;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getIdTipoPersonaInv() {
		return idTipoPersonaInv;
	}

	public void setIdTipoPersonaInv(Integer idTipoPersonaInv) {
		this.idTipoPersonaInv = idTipoPersonaInv;
	}

	public String getNombreTipoPersona() {
		return nombreTipoPersona;
	}

	public void setNombreTipoPersona(String nombreTipoPersona) {
		this.nombreTipoPersona = nombreTipoPersona;
	}

	public Integer getIdDetenidoLesionado() {
		return idDetenidoLesionado;
	}

	public void setIdDetenidoLesionado(Integer idDetenidoLesionado) {
		this.idDetenidoLesionado = idDetenidoLesionado;
	}

	public String getEstatusTransferido() {
		return estatusTransferido;
	}

	public void setEstatusTransferido(String estatusTransferido) {
		this.estatusTransferido = estatusTransferido;
	}

	public Integer getIdInstitucionDestino() {
		return idInstitucionDestino;
	}

	public void setIdInstitucionDestino(Integer idInstitucionDestino) {
		this.idInstitucionDestino = idInstitucionDestino;
	}

	public String getInstitucionDestino() {
		return institucionDestino;
	}

	public void setInstitucionDestino(String institucionDestino) {
		this.institucionDestino = institucionDestino;
	}

	public String getNombreRecurso() {
		return nombreRecurso;
	}

	public void setNombreRecurso(String nombreRecurso) {
		this.nombreRecurso = nombreRecurso;
	}

	public Integer getIdRecursoTraslado() {
		return idRecursoTraslado;
	}

	public void setIdRecursoTraslado(Integer idRecursoTraslado) {
		this.idRecursoTraslado = idRecursoTraslado;
	}

}