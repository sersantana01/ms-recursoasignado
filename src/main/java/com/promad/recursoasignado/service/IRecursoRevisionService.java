package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.RecursoRevisionDTO;
import com.promad.recursoasignado.form.FormGetRecursoInfo;

import reactor.core.publisher.Mono;

public interface IRecursoRevisionService {

	public Mono<String> insertarRecursoRevision(RecursoRevisionDTO dto);

	public Mono<String> asociarRecursoRevision(RecursoRevisionDTO dto);

	public Mono<String> getInfoRecurso(FormGetRecursoInfo dto);
}
