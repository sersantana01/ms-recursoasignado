package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.recurso.PedirUnRecursoPrestadoDTO;

import reactor.core.publisher.Mono;

public interface IPedirUnRecursoPrestadoService {

	public Mono<String> obtenerRecursoPrestado(PedirUnRecursoPrestadoDTO dto);

	public Mono<String> insertarRecursoPrestado(PedirUnRecursoPrestadoDTO dto);

	public Mono<String> eliminarRecursoPrestado(PedirUnRecursoPrestadoDTO dto);

}
