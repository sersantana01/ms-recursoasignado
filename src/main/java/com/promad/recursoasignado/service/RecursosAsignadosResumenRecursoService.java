
package com.promad.recursoasignado.service;

import com.promad.recursoasignado.form.FormResumenRecurso;

import reactor.core.publisher.Mono;

public interface RecursosAsignadosResumenRecursoService {

	public Mono<String> getAllEstatus(FormResumenRecurso parametrosDataDto);

	public Mono<String> getAllZp(FormResumenRecurso parametrosDataDto);

	public Mono<String> getAllReportes(FormResumenRecurso parametrosDataDto);

	public Mono<String> getAllElementos(FormResumenRecurso parametrosDataDto);

	public Mono<String> getAllEventos(FormResumenRecurso parametrosDataDto);

	public Mono<String> getBitacoraRecurso(FormResumenRecurso parametrosDataDto);

	public Mono<String> getDetalleMovimiento(FormResumenRecurso parametrosDataDto);

}
