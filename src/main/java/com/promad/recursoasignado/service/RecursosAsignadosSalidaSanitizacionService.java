
package com.promad.recursoasignado.service;

import com.promad.recursoasignado.form.FormInsertRazonamientoInstitucion;
import com.promad.recursoasignado.form.FormSalidaSanitizacion;

import reactor.core.publisher.Mono;

public interface RecursosAsignadosSalidaSanitizacionService {

	public Mono<String> salidaSanitizacion(FormSalidaSanitizacion parametrosDataDto);


}
