package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.SalidaRecursoPuntoFijoDTO;

import reactor.core.publisher.Mono;

public interface ISalidaRecursoPuntoFijoService {

	public Mono<String> liberarRecursoPuntoFijo(SalidaRecursoPuntoFijoDTO dto);

	public Mono<String> movimientoEnInstitucion(SalidaRecursoPuntoFijoDTO dto);

	Mono<String> enviaMensajeWS(String mensaje, ResponseMovimientosRecursoDto resp);
}
