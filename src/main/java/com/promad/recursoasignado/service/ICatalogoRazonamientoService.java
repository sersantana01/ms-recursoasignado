
package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.ProgramasEspecialesRazonamientoDTO;

public interface ICatalogoRazonamientoService {

	public String obtenerCatRazonamiento(ProgramasEspecialesRazonamientoDTO dto);

	public String insertarCatRazonamiento(ProgramasEspecialesRazonamientoDTO dto);

	public String actualizarCatRazonamiento(ProgramasEspecialesRazonamientoDTO dto);

	public String eliminarCatRazonamiento(ProgramasEspecialesRazonamientoDTO dto);

	public String idBusquedaCatRazonamiento(ProgramasEspecialesRazonamientoDTO dto);
}
