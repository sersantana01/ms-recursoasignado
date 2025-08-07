package com.promad.recursoasignado.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.annotations.AnnotationService;
import com.promad.recursoasignado.annotations.ResultadoDTO;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.CompartirIncidenteDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.service.ICompartirIncidenteService;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class CompartirIncidenteServiceImpl implements ICompartirIncidenteService {

	private Logger logger = LoggerFactory.getLogger(CompartirIncidenteServiceImpl.class);

	@Autowired
	ClienteWeb clienteWeb;

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${spring.application.name}")
	private String nombreMS;
	@Value("${nombre.store.procedure.usuarios_conectados_zp}")
	private String usuarios_conectados_zp;
	@Value("${nombre.store.procedure.zp_evento}")
	private String zp_evento;

	@Override
	public Mono<String> obtenerUsuariosConectadosZp(CompartirIncidenteDTO dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(usuarios_conectados_zp);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "Integer", dto.getUuid()));
			listaParametros.add(getParametro("id_rol_usuario", "Integer", dto.getIdRolUsuario()));
			parametrosData.setParam(listaParametros);
			Gson gs = new Gson();
			logger.info("Lo que se le envia al cliente: " + gs.toJson(parametrosData));
			json = clienteWeb.getRequestDataQ(parametrosData);

			ResultadoDTO resultado = new ResultadoDTO(AnnotationService.getListData(json, CompartirIncidenteDTO.class));
			json = new Gson().toJson(resultado).toString();

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", "004");
		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> compartirIncidente(CompartirIncidenteDTO dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(zp_evento);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "Integer", dto.getUuid()));
			listaParametros.add(getParametro("id_evento", "Integer", dto.getIdEvento()));
			listaParametros.add(getParametro("id_institucion", "Integer", dto.getIdInstitucion()));
			listaParametros.add(getParametro("id_zona_patrullaje", "Integer", dto.getIdZonaPatrullaje()));
			listaParametros.add(getParametro("creado_por", "Integer", dto.getCreadoPor()));
			parametrosData.setParam(listaParametros);
			Gson gs = new Gson();
			logger.info("Lo que se le envia al cliente: " + gs.toJson(parametrosData));
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", "004");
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
