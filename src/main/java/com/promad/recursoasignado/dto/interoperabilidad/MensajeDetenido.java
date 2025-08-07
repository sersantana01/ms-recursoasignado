package com.promad.recursoasignado.dto.interoperabilidad;

public class MensajeDetenido {

	private String id_detenido;
	private String id_lesionado;
	private String id_detenido_lesionado_inst;
	private String idpersonaorigensalida;
	private String id_muerto;
	private String mensaje;
	
	
	public String getIdpersonaorigensalida() {
		return idpersonaorigensalida;
	}

	public void setIdpersonaorigensalida(String idpersonaorigensalida) {
		this.idpersonaorigensalida = idpersonaorigensalida;
	}


	public String getId_detenido() {
		return id_detenido;
	}

	public void setId_detenido(String id_detenido) {
		this.id_detenido = id_detenido;
	}

	public String getId_lesionado() {
		return id_lesionado;
	}

	public void setId_lesionado(String id_lesionado) {
		this.id_lesionado = id_lesionado;
	}

	public String getId_detenido_lesionado_inst() {
		return id_detenido_lesionado_inst;
	}

	public void setId_detenido_lesionado_inst(String id_detenido_lesionado_inst) {
		this.id_detenido_lesionado_inst = id_detenido_lesionado_inst;
	}

	public String getId_muerto() {
		return id_muerto;
	}

	public void setId_muerto(String id_muerto) {
		this.id_muerto = id_muerto;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	@Override
	public String toString() {
		return "MensajeDetenido [id_detenido=" + id_detenido + ", id_lesionado=" + id_lesionado
				+ ", id_detenido_lesionado_inst=" + id_detenido_lesionado_inst + ", idpersonaorigensalida="
				+ idpersonaorigensalida + ", id_muerto=" + id_muerto + ", mensaje=" + mensaje + "]";
	}
	
	
}
