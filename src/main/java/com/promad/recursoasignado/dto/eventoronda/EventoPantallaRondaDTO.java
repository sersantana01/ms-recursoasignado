package com.promad.recursoasignado.dto.eventoronda;

public class EventoPantallaRondaDTO {

	Evento evento;

	public Evento getEvento() {
		return evento;
	}

	public void setEvento(Evento evento) {
		this.evento = evento;
	}

	public EventoPantallaRondaDTO(Evento evento) {
		this.evento = evento;
	}

}
