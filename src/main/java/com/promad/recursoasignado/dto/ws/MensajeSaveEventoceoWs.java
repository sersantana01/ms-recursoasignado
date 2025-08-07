package com.promad.recursoasignado.dto.ws;

import java.util.List;

public class MensajeSaveEventoceoWs {

	private String uuid;
	private List<Integer> listaInstitucion;
	private List<Integer> listaZp;
	private String endPoint;
	private String folio;
	private String nombreUsuario;
	private String puerto;
	private String tipoOperacion;
	private String name;
	private MensajeSaveEventoceo mensaje;

	private String idInstitucion;
	
	public String getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(String idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public List<Integer> getListaInstitucion() {
		return listaInstitucion;
	}

	public void setListaInstitucion(List<Integer> listaInstitucion) {
		this.listaInstitucion = listaInstitucion;
	}

	public List<Integer> getListaZp() {
		return listaZp;
	}

	public void setListaZp(List<Integer> listaZp) {
		this.listaZp = listaZp;
	}

	public String getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(String endPoint) {
		this.endPoint = endPoint;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getPuerto() {
		return puerto;
	}

	public void setPuerto(String puerto) {
		this.puerto = puerto;
	}

	public String getTipoOperacion() {
		return tipoOperacion;
	}

	public void setTipoOperacion(String tipoOperacion) {
		this.tipoOperacion = tipoOperacion;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public MensajeSaveEventoceo getMensaje() {
		return mensaje;
	}

	public void setMensaje(MensajeSaveEventoceo mensaje) {
		this.mensaje = mensaje;
	}

}
