package com.promad.recursoasignado.dto.ws;

import java.util.List;

public class MensajeWsLlamadaRondaRA {
	
	private String uuid;
	private String folio;
	private String name;
	private String tipoOperacion;
	private List<Integer> listaInstitucion;
	private List<String> listaZp;
	private String idRecurso;
	private String nombreUsuario;
	private MensajeLlamadaRondaRA mensaje;
	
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
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public List<String> getListaZp() {
		return listaZp;
	}
	public void setListaZp(List<String> listaZp) {
		this.listaZp = listaZp;
	}
	public String getNombreUsuario() {
		return nombreUsuario;
	}
	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}
	public String getIdRecurso() {
		return idRecurso;
	}
	public void setIdRecurso(String idRecurso) {
		this.idRecurso = idRecurso;
	}
	public MensajeLlamadaRondaRA getMensaje() {
		return mensaje;
	}
	public void setMensaje(MensajeLlamadaRondaRA mensaje) {
		this.mensaje = mensaje;
	}

}
