
package com.promad.recursoasignado.service;

import com.promad.recursoasignado.form.FormRegresoZPRecurso;
import reactor.core.publisher.Mono;

public interface RecursosAsignadosRegresoZpService {

	public Mono<String> entradaEnRegresoZp(FormRegresoZPRecurso dto);

	public Mono<String> salidaEnRegresoZp(FormRegresoZPRecurso dto);
}
