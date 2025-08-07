
package com.promad.recursoasignado.service;

import com.promad.recursoasignado.form.FormInsertReasignarLesionadoDetenido;
import com.promad.recursoasignado.form.FormInsertTransferenciaLesionadoDetenido;

import reactor.core.publisher.Mono;

public interface RecursosAsignadosTransferenciaPersonasService {

	public Mono<String> reasignarPersonas(FormInsertReasignarLesionadoDetenido parametrosDataDto);

	public Mono<String> transfiereDetenidosLesionados(FormInsertTransferenciaLesionadoDetenido parametrosDataDto);

}
