package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.ActualizaCierreGlobalDTO;
import com.promad.recursoasignado.dto.ObtenerCierreGlobalDTO;

import reactor.core.publisher.Mono;

public interface CierreGlobalService {

	public Mono<String> getInfoCierreGlobal(ObtenerCierreGlobalDTO dto);
	public Mono<String> updateInfoCierreGlobal(ActualizaCierreGlobalDTO dto);

}
