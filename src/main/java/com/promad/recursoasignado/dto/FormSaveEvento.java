package com.promad.recursoasignado.dto;

public class FormSaveEvento {

	private String uuid;
	private EventoDto evento;
	private String name;
	private Integer idRol;



	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getIdRol() {
		return idRol;
	}

	public void setIdRol(Integer idRol) {
		this.idRol = idRol;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public EventoDto getEvento() {
		return evento;
	}

	public void setEvento(EventoDto evento) {
		this.evento = evento;
	}

}
