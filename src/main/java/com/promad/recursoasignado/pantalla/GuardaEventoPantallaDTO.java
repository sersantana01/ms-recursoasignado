package com.promad.recursoasignado.pantalla;

public class GuardaEventoPantallaDTO {

	Evento Evento;

	public Evento getEvento() {
		return Evento;
	}

	public void setEvento(Evento evento) {
		Evento = evento;
	}

	public GuardaEventoPantallaDTO(Evento evento) {
		this.Evento = evento;
	}

}
