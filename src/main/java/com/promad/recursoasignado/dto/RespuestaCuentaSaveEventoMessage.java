package com.promad.recursoasignado.dto;

public class RespuestaCuentaSaveEventoMessage {

	private Integer id_usuario_sesion;
	private String cuenta;
	private String nombre;
	private String apellido_paterno;
	private String apellido_materno;

	public Integer getId_usuario_sesion() {
		return id_usuario_sesion;
	}

	public void setId_usuario_sesion(Integer id_usuario_sesion) {
		this.id_usuario_sesion = id_usuario_sesion;
	}

	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido_paterno() {
		return apellido_paterno;
	}

	public void setApellido_paterno(String apellido_paterno) {
		this.apellido_paterno = apellido_paterno;
	}

	public String getApellido_materno() {
		return apellido_materno;
	}

	public void setApellido_materno(String apellido_materno) {
		this.apellido_materno = apellido_materno;
	}
}
