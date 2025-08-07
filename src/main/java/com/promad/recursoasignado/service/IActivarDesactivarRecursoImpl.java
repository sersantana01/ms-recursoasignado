package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.ActivarDesactivarRecurso;

import reactor.core.publisher.Mono;

public interface IActivarDesactivarRecursoImpl {

	public Mono<String> obtenerGrupoRecurso(ActivarDesactivarRecurso activarDesactivarRecurso);

	public Mono<String> obtenerInstituciones(ActivarDesactivarRecurso dto);

	public Mono<String> obtenerRecursosInactivos(ActivarDesactivarRecurso dto);

	public Mono<String> obtenerZps(ActivarDesactivarRecurso dto);

	public Mono<String> obtenerRecursosActivos(ActivarDesactivarRecurso dto);

	public Mono<String> obtenerZpRecurso(ActivarDesactivarRecurso dto);

	public Mono<String> desactivarRecurso(ActivarDesactivarRecurso dto);

	public Mono<String> activarRecurso(ActivarDesactivarRecurso dto);

	public Mono<String> obtenerElementosAsignados(ActivarDesactivarRecurso dto);

	public Mono<String> eliminarTripulante(ActivarDesactivarRecurso dto);

	public Mono<String> insertarTripulante(ActivarDesactivarRecurso dto);

}
