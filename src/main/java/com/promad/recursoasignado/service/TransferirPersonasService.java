package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.JsonRespRecursoTranferidoDTO;
import com.promad.recursoasignado.form.FormInsertPersonToRecursoAsignadoDTO;
import com.promad.recursoasignado.form.FormRecursoTransferirDTO;
import com.promad.recursoasignado.form.RecursosDisponiblesDTO;

import reactor.core.publisher.Mono;

public interface TransferirPersonasService {

	public Mono<String> obtenerDatosDelRecursoPorTransferir(FormRecursoTransferirDTO formRecursoTransferirDTO);

	public Mono<String> obtenerRecursosDisponibles(RecursosDisponiblesDTO recursosDisponibles);

	public Mono<String> insertarRecursosTransferidos(FormInsertPersonToRecursoAsignadoDTO personasTransferidas);
	
	public Mono<String> enviaMensajeWS(String mensaje, JsonRespRecursoTranferidoDTO resp);

}
