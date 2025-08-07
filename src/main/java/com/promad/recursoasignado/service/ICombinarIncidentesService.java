package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.CombinarIncidentesDTO;

import reactor.core.publisher.Mono;

public interface ICombinarIncidentesService {
	
	public Mono<String> combinarIncidente(CombinarIncidentesDTO dto);
}
