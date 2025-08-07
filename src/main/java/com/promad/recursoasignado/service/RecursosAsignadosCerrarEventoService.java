
package com.promad.recursoasignado.service;

import com.promad.recursoasignado.form.FormCerrarEvento;

import reactor.core.publisher.Mono;

public interface RecursosAsignadosCerrarEventoService {

	public Mono<String> cerrarEvento(FormCerrarEvento parametrosDataDto);

}
