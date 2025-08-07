package com.promad.recursoasignado.dto;

import java.util.List;

public class ResponseDetalleRecursoDTO {

	private List<RecursoDetalleDTO> Recurso;
	private List<SectorDetalleDTO> Sector;

	public List<RecursoDetalleDTO> getRecurso() {
		return Recurso;
	}

	public void setRecurso(List<RecursoDetalleDTO> recurso) {
		Recurso = recurso;
	}

	public List<SectorDetalleDTO> getSector() {
		return Sector;
	}

	public void setSector(List<SectorDetalleDTO> sector) {
		Sector = sector;
	}

}
