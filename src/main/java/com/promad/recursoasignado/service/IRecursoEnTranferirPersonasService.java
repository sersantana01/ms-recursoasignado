package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.RecursoEnTranferirPersonaDTO;

import reactor.core.publisher.Mono;

public interface IRecursoEnTranferirPersonasService {

	public Mono<String> obtenerRecursoDestino(RecursoEnTranferirPersonaDTO dto);

	public Mono<String> obtenerRecursoOrigen(RecursoEnTranferirPersonaDTO dto);

	public Mono<String> obtenerDetenidosTransferidos(RecursoEnTranferirPersonaDTO dto);

	public Mono<String> obtenerContadores(RecursoEnTranferirPersonaDTO dto);

	public Mono<String> insertarTransferirPersona(RecursoEnTranferirPersonaDTO dto);

	public Mono<String> actualizarTransferirPersona(RecursoEnTranferirPersonaDTO dto);

	public Mono<String> eliminarTransferirPersona(RecursoEnTranferirPersonaDTO dto);

	public Mono<String> obtenerCatalogoInstituciones(RecursoEnTranferirPersonaDTO dto);
	
	public Mono<String> actualizarEstatusRecurso(RecursoEnTranferirPersonaDTO dto);

}
