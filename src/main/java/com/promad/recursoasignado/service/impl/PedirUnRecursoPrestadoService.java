package com.promad.recursoasignado.service.impl;

import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

import com.promad.recursoasignado.dto.recurso.PedirUnRecursoPrestadoDTO;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.service.IPedirUnRecursoPrestadoService;

import reactor.core.publisher.Mono;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;

import java.util.ArrayList;
import java.util.List;

@Service
@PropertySource("classpath:application.properties")
public class PedirUnRecursoPrestadoService implements IPedirUnRecursoPrestadoService {

	private Logger logger = LoggerFactory.getLogger(PedirUnRecursoPrestadoService.class);

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${spring.application.name}")
	private String nombreMS;
	@Value("${nombre.store.procedure.prestamo_recurso}")
	private String prestamo_recurso;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> obtenerRecursoPrestado(PedirUnRecursoPrestadoDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(prestamo_recurso);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", "String", dto.getUuid().toString()));
			listParametro.add(getParametro("id_institucion", "Integer", dto.getIdInstitucion()));
			listParametro.add(getParametro("id_rol_usuario", "Integer", dto.getIdRolUsuario()));
			listParametro.add(getParametro("id_usuario", "Integer", dto.getIdUsuario()));

			parametrosData.setParam(listParametro);
			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
			json = clienteWeb.getRequestDataQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> insertarRecursoPrestado(PedirUnRecursoPrestadoDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(prestamo_recurso);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", "String", dto.getUuid().toString()));
			listParametro.add(getParametro("ID_RECURSO", "Integer", dto.getIdRecurso()));
			listParametro.add(getParametro("ID_INST_ZP", "Int", dto.getIdInstitucionZp()));
			listParametro.add(getParametro("ID_USUARIO", "Int", dto.getIdUsuario()));

			parametrosData.setParam(listParametro);
			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	@Override
	public Mono<String> eliminarRecursoPrestado(PedirUnRecursoPrestadoDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(prestamo_recurso);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("DELETE");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", "Integer", dto.getUuid()));
			listParametro.add(getParametro("ID_RECURSO", "Integer", dto.getIdRecurso()));
			listParametro.add(getParametro("ID_USUARIO", "Int", dto.getIdUsuario()));

			parametrosData.setParam(listParametro);
			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");

		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);

		return parametro;

	}
}
