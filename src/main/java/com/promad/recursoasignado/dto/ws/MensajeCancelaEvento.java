package com.promad.recursoasignado.dto.ws;

import java.util.List;

public class MensajeCancelaEvento {

	private String name;
	private String nombreUsuario;
	private String uuid;
	private String folio;
	private String puerto;
	private String endPoint;
	private String tipoOperacion;
	
	private MensajeCancelaEventoWs mensaje;

	private List<Integer> listaInstitucion;
	private List<Integer> listaZp;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public String getPuerto() {
		return puerto;
	}

	public void setPuerto(String puerto) {
		this.puerto = puerto;
	}

	public String getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(String endPoint) {
		this.endPoint = endPoint;
	}

	public String getTipoOperacion() {
		return tipoOperacion;
	}

	public void setTipoOperacion(String tipoOperacion) {
		this.tipoOperacion = tipoOperacion;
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

	public MensajeCancelaEventoWs getMensaje() {
		return mensaje;
	}

	public void setMensaje(MensajeCancelaEventoWs mensaje) {
		this.mensaje = mensaje;
	}

}
