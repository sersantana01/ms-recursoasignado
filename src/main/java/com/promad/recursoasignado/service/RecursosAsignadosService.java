
package com.promad.recursoasignado.service;

import java.io.IOException;

import org.springframework.http.ResponseEntity;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.promad.recursoasignado.dto.FormConfirmaMovimientoRecDTO;
import com.promad.recursoasignado.dto.InformacionIncidente;
import com.promad.recursoasignado.dto.RecursoEstatus;
import com.promad.recursoasignado.dto.RecursoPuntoFijo;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.SalidaRecursoPuntoFijo;
import com.promad.recursoasignado.form.FormGetCatTipoMov;
import com.promad.recursoasignado.form.FormGetInstPlanMaestro;
import com.promad.recursoasignado.form.FormGetRecursosAsigEvento;
import com.promad.recursoasignado.form.FormGetRecursosByZp;
import com.promad.recursoasignado.form.FormGetRecursosDeInstituciones;
import com.promad.recursoasignado.form.FormInsertRecursoAsig;

import reactor.core.publisher.Mono;

public interface RecursosAsignadosService {

	public String obtenerCatalogoTipoMovimientosJSON(FormGetCatTipoMov parametrosDataDto);

	public Mono<String> obtenerCatalogoTipoMovimientos(FormGetCatTipoMov parametrosDataDto);

	public Mono<String> obtenerInstAsignadasDespachador(FormGetInstPlanMaestro parametrosDataDto);

	public Mono<String> obtenerRecursosDeInstitucionesDespachador(FormGetRecursosDeInstituciones parametrosDataDto)
			throws JsonParseException, JsonMappingException, IOException;

	public  ResponseEntity<String>  insertRecursoAsignado(FormInsertRecursoAsig parametrosDataDto);

	public Mono<String> obtenerRecursosAsignadosEvento(FormGetRecursosAsigEvento parametrosDataDto);

	public Mono<String> asignarRecursoPuntoFijo(RecursoPuntoFijo recursoPuntoFijo);

	public Mono<String> getRecursosByZp(FormGetRecursosByZp parametrosDataDto);

	public Mono<String> getInstitucionesParaDetenidosLesionados(FormGetInstPlanMaestro parametrosDataDto);

	public Mono<String> descripcionEstatusRecurso(RecursoEstatus recursoEstatus);

	public Mono<String> descripcionUnidad(InformacionIncidente informacionIncidente);

	public Mono<String> descripcionUnidadEnEvento(InformacionIncidente informacionIncidente);

	public Mono<String> salidaRecursoPuntoFijo(SalidaRecursoPuntoFijo salidaRecurso);

	public Mono<String> enviaMensajeWS(String salidaRecurso, ResponseMovimientosRecursoDto resp);
	
	public Mono<String> insertaLogTemporales(String idUsuario, String request, String response, String uuidOrigen,
			String idTipoLog, String url);

	public Mono<ResponseEntity<String>> test(InformacionIncidente params );
	public  ResponseEntity<String> confirmaMovimiento(FormConfirmaMovimientoRecDTO params );
	
	
}
