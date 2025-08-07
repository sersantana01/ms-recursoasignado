
package com.promad.recursoasignado.service;

import org.springframework.http.ResponseEntity;

import com.promad.recursoasignado.form.FormInsertRazonamientoInstitucion;

import reactor.core.publisher.Mono;

public interface RecursosAsignadosRetiroInstitucionService {

	public ResponseEntity<String> insertRazonamientoInstitucion(FormInsertRazonamientoInstitucion parametrosDataDto);

	public Mono<String> getResumenRazonamientosRecursos(FormInsertRazonamientoInstitucion parametrosDataDto);

}
