
package com.promad.recursoasignado.service;

import com.promad.recursoasignado.form.FormInsertReporteRecurso;
import reactor.core.publisher.Mono;

public interface RecursosAsignadosReporteService {

	public Mono<String> insertReporteRecurso(FormInsertReporteRecurso parametrosDataDto);

}
