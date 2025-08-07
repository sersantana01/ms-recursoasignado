
package com.promad.recursoasignado.service;

import org.springframework.http.ResponseEntity;

import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.form.FormGetEstatusRecurso;
import com.promad.recursoasignado.form.FormUpdateLlegadaInstitucion;
import com.promad.recursoasignado.form.FormUpdateLlegadaRecAsignado;
import com.promad.recursoasignado.form.FormUpdateSiguienteEstatusRecursoAsignado;

import reactor.core.publisher.Mono;

public interface RecursosAsignadosAccionesService {

	public  ResponseEntity<String> llegaRecursoEvento(FormUpdateLlegadaRecAsignado parametrosDataDto);

	public Mono<String> getUltimoEstatusRecurso(FormGetEstatusRecurso parametrosDataDto);

	public Mono<String> setEstatusSiguiente(FormUpdateSiguienteEstatusRecursoAsignado parametrosDataDto);

	public Mono<String> llegadaAInstitucion(FormUpdateLlegadaInstitucion parametrosDataDto);

	public Mono<String> enviaMensajeWS(String salidaRecurso, ResponseMovimientosRecursoDto resp);
	
	public Mono<String> insertaLogTemporales(String idUsuario, String request, String response, String uuidOrigen,
			String idTipoLog, String url);

}
