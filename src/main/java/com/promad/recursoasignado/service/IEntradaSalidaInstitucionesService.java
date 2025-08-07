package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.EntradaSalidaInstitucionesDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;

import reactor.core.publisher.Mono;

public interface IEntradaSalidaInstitucionesService {

	public Mono<String> obtenerEntradaSalidaInstituciones(EntradaSalidaInstitucionesDTO dto);

	public Mono<String> actualizarEntradaSalidaInstituciones(EntradaSalidaInstitucionesDTO dto);

	public Mono<String> actualizarRecursoEstatusTraslados(EntradaSalidaInstitucionesDTO dto);

	public Mono<String> enviaMensajeWS(String mensaje, ResponseMovimientosRecursoDto resp);

}
