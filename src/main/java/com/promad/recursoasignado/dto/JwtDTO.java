package com.promad.recursoasignado.dto;

public class JwtDTO {

	private String extension;
	private String sessionSocketAnterior;
	private String user_name;
	private String nombreUsuario;
	private String uuid;
	private String sessionSocket;
	private String extCarbyne;
	private String id_usuario;
	private Integer exp;
	private String jti;

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

	public String getSessionSocketAnterior() {
		return sessionSocketAnterior;
	}

	public void setSessionSocketAnterior(String sessionSocketAnterior) {
		this.sessionSocketAnterior = sessionSocketAnterior;
	}

	public String getUser_name() {
		return user_name;
	}

	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getSessionSocket() {
		return sessionSocket;
	}

	public void setSessionSocket(String sessionSocket) {
		this.sessionSocket = sessionSocket;
	}

	public String getExtCarbyne() {
		return extCarbyne;
	}

	public void setExtCarbyne(String extCarbyne) {
		this.extCarbyne = extCarbyne;
	}

	public String getId_usuario() {
		return id_usuario;
	}

	public void setId_usuario(String id_usuario) {
		this.id_usuario = id_usuario;
	}

	public Integer getExp() {
		return exp;
	}

	public void setExp(Integer exp) {
		this.exp = exp;
	}

	public String getJti() {
		return jti;
	}

	public void setJti(String jti) {
		this.jti = jti;
	}

}
