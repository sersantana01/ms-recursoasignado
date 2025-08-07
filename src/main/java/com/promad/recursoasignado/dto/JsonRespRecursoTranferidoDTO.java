package com.promad.recursoasignado.dto;

/**
 * Luis Casas Transferir
 */

import java.util.List;

public class JsonRespRecursoTranferidoDTO {

	private String mensaje;
	private List<RecursoTransfiereDTO> recurso;
	private List<RecursoTrasladoDTO> recursos_traslado;

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public List<RecursoTransfiereDTO> getRecurso() {
		return recurso;
	}

	public void setRecurso(List<RecursoTransfiereDTO> recurso) {
		this.recurso = recurso;
	}

	public List<RecursoTrasladoDTO> getRecursos_traslado() {
		return recursos_traslado;
	}

	public void setRecursos_traslado(List<RecursoTrasladoDTO> recursos_traslado) {
		this.recursos_traslado = recursos_traslado;
	}

}
