
package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.ResponseAntesDeLiberarDTO;
import com.promad.recursoasignado.form.FormLiberarRecursoAntes;

import reactor.core.publisher.Mono;

public interface RecursosAsignadosLiberarAntesService {

	public Mono<String> liberarRecursoAntes(FormLiberarRecursoAntes parametrosDataDto);

	public Mono<String> enviaMensajeWSERE(String mensaje, ResponseAntesDeLiberarDTO resp);

	public Mono<String> enviaMensajeWSMR(String mensaje, ResponseAntesDeLiberarDTO resp);

}
