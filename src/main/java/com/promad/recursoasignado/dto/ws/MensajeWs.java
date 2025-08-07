package com.promad.recursoasignado.dto.ws;

import java.util.List;

public class MensajeWs {

	private Mensaje mensaje;

	private String uuid;
	private String folio;
	private String tipoOperacion;
	private String idInsAsignada;
	private String idInstitucion;
	private String name;
	private String idRecurso;
	private String nombreUsuario;
	private String idEvento;

	private List<Integer> listaInstitucion;
	private List<String> listaZp;

	public Mensaje getMensaje() {
		return mensaje;
	}

	public void setMensaje(Mensaje mensaje) {
		this.mensaje = mensaje;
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

	public String getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(String idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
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

	public String getIdInsAsignada() {
		return idInsAsignada;
	}

	public void setIdInsAsignada(String idInsAsignada) {
		this.idInsAsignada = idInsAsignada;
	}

	public String getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(String idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

}
