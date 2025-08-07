package com.promad.recursoasignado.service;

import org.springframework.http.ResponseEntity;

import com.promad.recursoasignado.dto.EventoLlamadaRondaControllerDTO;
import com.promad.recursoasignado.dto.FormClaveOperativaDTO;
import com.promad.recursoasignado.dto.FormColoniasDTO;
import com.promad.recursoasignado.dto.FormInstitucionesDTO;
import com.promad.recursoasignado.dto.FormMunicipiosDTO;
import com.promad.recursoasignado.dto.FormSaveEvento;
import com.promad.recursoasignado.dto.FormUuidDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.RespuestaLlamadaDeRondaDTO;

import reactor.core.publisher.Mono;

public interface ILlamadaRondaService {

	public Mono<String> obtenerCatalogoMotivosRonda(FormUuidDTO form);

	public Mono<String> obtenerCatalogoEstados(FormUuidDTO form);

	public Mono<String> obtenerCatalogoMunicipios(FormMunicipiosDTO form);

	public Mono<String> obtenerCatalogoColonias(FormColoniasDTO form);

	public Mono<String> obtenerCatalogoInstituciones(FormInstitucionesDTO form);

	public Mono<String> obtenerClaveOperativa(FormClaveOperativaDTO form);

	public Mono<String> saveLlamadaRonda(FormSaveEvento form);

	public Mono<String> insertarLlamadaRonda(EventoLlamadaRondaControllerDTO dto);

	public  ResponseEntity<String>  insertarMovAtendidoEvento(EventoLlamadaRondaControllerDTO dto);

	public Mono<String> obtenerRecurso(EventoLlamadaRondaControllerDTO dto);

	public Mono<String> obtenerRecursosDisponibles(EventoLlamadaRondaControllerDTO dto);
	
	public Mono<String> enviaMensajeLlamadaRondaMRWS(String mensaje, ResponseMovimientosRecursoDto resp);
	
	public Mono<String> enviaMensajeLlamadaRondaRAWS(String mensaje, ResponseMovimientosRecursoDto resp);
	
	public Mono<String> enviaMensajeSaveEventoceoWS(String mensaje, RespuestaLlamadaDeRondaDTO resp);
	
	public EventoLlamadaRondaControllerDTO createMovRecursoEvento(EventoLlamadaRondaControllerDTO dto , String idEvento, String folio, String v_institucionAsign);
}
