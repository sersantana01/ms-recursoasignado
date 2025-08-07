package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.RecursoEnTranferirPersonasDTO;

import reactor.core.publisher.Mono;

public interface IRecursoTranferirPersonaService {

	public Mono<String> obtenerRecursoDestino(RecursoEnTranferirPersonasDTO dto);

	public Mono<String> obtenerRecursoOrigen(RecursoEnTranferirPersonasDTO dto);

	public Mono<String> obtenerDetenidosTransferidos(RecursoEnTranferirPersonasDTO dto);

	public Mono<String> obtenerContadores(RecursoEnTranferirPersonasDTO dto);

	public Mono<String> insertarTranferirPersona(RecursoEnTranferirPersonasDTO dto);

	public Mono<String> actualizarTranferirPersona(RecursoEnTranferirPersonasDTO dto);

	public Mono<String> eliminarTranferirPersona(RecursoEnTranferirPersonasDTO dto);

}
