package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.JsonResponseIncidenteNoAtendidoDTO;
import com.promad.recursoasignado.dto.RecursoIncidenteNoAtendidoDTO;

import reactor.core.publisher.Mono;

public interface IRegistroDeIncidenteNoAtendidosService {

	public Mono<String> actualizarRecursoIncidenteNoAtendido(RecursoIncidenteNoAtendidoDTO dto);

	public Mono<String> obtenerIncidente(RecursoIncidenteNoAtendidoDTO dto);

	public Mono<String> obtenerMotivoCancelacion(RecursoIncidenteNoAtendidoDTO dto);

	public Mono<String> obtenerContadoresActivos(RecursoIncidenteNoAtendidoDTO dto);

	public Mono<String> obtenerContadoresEstatus(RecursoIncidenteNoAtendidoDTO dto);

	public Mono<String> obtenerContadores(RecursoIncidenteNoAtendidoDTO dto);

	public Mono<String> enviaMensajeCancelaEventWS(String mensaje, JsonResponseIncidenteNoAtendidoDTO responseBD);

	public Mono<String> obtenerZpsInst(Integer uuid, Integer idEvento);

}
