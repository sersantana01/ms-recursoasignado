package com.promad.recursoasignado.dto;

import java.util.List;

public class ResponseDetalleRecursoEventoDTO {

	private List<RecursoDTO> Recurso;
	private List<SectorDTO> Sector;

	public List<RecursoDTO> getRecurso() {
		return Recurso;
	}

	public void setRecurso(List<RecursoDTO> recurso) {
		Recurso = recurso;
	}

	public List<SectorDTO> getSector() {
		return Sector;
	}

	public void setSector(List<SectorDTO> sector) {
		Sector = sector;
	}

}
