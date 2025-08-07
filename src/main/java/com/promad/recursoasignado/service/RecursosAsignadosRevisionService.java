
package com.promad.recursoasignado.service;

import com.promad.recursoasignado.form.FormGetCatMotivosRevision;
import com.promad.recursoasignado.form.FormGetRevisionRecurso;
import com.promad.recursoasignado.form.FormInsertRevisionRecurso;
import com.promad.recursoasignado.form.FormUpdateRevisionRecurso;

import reactor.core.publisher.Mono;

public interface RecursosAsignadosRevisionService {

	public Mono<String> getMotivosRevision(FormGetCatMotivosRevision parametrosDataDto);

	public Mono<String> insertRevisionRecurso(FormInsertRevisionRecurso parametrosDataDto);

	public Mono<String> getRevisionRecurso(FormGetRevisionRecurso parametrosDataDto);

	public Mono<String> updateRevisionRecurso(FormUpdateRevisionRecurso parametrosDataDto);

}
