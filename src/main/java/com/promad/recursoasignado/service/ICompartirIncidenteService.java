package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.CompartirIncidenteDTO;

import reactor.core.publisher.Mono;

public interface ICompartirIncidenteService {

	public Mono<String> obtenerUsuariosConectadosZp(CompartirIncidenteDTO dto);

	public Mono<String> compartirIncidente(CompartirIncidenteDTO dto);
}
