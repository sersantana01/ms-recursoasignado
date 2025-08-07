package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.MonitoreoAsignacionIncidenteDTO;

import reactor.core.publisher.Mono;

public interface IMonitoreoAsignacionIncidenteService {

	public Mono<String> obtenerUsuariosConectadosZp(MonitoreoAsignacionIncidenteDTO dto);
}
