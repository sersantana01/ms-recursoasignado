
package com.promad.recursoasignado.utils;

import com.promad.recursoasignado.form.FormActualizaBitacoraDTO;

import reactor.core.publisher.Mono;

public interface BitacoraService {

	public Mono<String> insertBitacora(FormActualizaBitacoraDTO parametrosDataDto);

	public String getDescripcion(BitacoraParamsDto params);

	public String getDescripcionCodigo(BitacoraParamsDto params);

}
