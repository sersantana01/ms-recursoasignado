
package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.InactivoTemporalmenteDTO;
import com.promad.recursoasignado.form.FormInactivoRecurso;

import reactor.core.publisher.Mono;

public interface RecursosAsignadosInactivoService {

	public Mono<String> ponerInactivoRecurso(FormInactivoRecurso parametrosDataDto);

	public Mono<String> obtieneCatActividadInactivo(FormInactivoRecurso parametrosDataDto);

	public Mono<String> actualizarInactivoTemporalmente(InactivoTemporalmenteDTO dto);
	
	public void notificarSigaEstusUnidad(String uudi, String idRecurso , String idEvento  ) ;

}
