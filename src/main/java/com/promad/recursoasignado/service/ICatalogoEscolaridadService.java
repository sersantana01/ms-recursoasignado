package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.recurso.CatalogoEscolaridadDTO;

public interface ICatalogoEscolaridadService {

	public String insertarCatalogoEscolaridad(CatalogoEscolaridadDTO dto);

	public String actualizarCatalogoEscolaridad(CatalogoEscolaridadDTO dto);

	public String obtenerCatalogoEscolaridad(CatalogoEscolaridadDTO dto);

	public String eliminarCatalogoEscolaridad(CatalogoEscolaridadDTO dto);

	public String obtenerEscolaridad(CatalogoEscolaridadDTO dto);

}
