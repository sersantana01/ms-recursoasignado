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
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.MonitoreoAsignacionIncidenteDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.service.IMonitoreoAsignacionIncidenteService;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class MonitoreoAsignacionIncidenteServiceImpl implements IMonitoreoAsignacionIncidenteService {

	private Logger logger = LoggerFactory.getLogger(MonitoreoAsignacionIncidenteServiceImpl.class);

	@Autowired
	ClienteWeb clienteWeb;

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${spring.application.name}")
	private String nombreMS;
	@Value("${nombre.store.procedure.monitoreo_asig_incidente}")
	private String monitoreo_asig_incidente;

	@Override
	public Mono<String> obtenerUsuariosConectadosZp(MonitoreoAsignacionIncidenteDTO dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(monitoreo_asig_incidente);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "Integer", dto.getUuid()));
			if (dto.getIdEstado() != null) {
				listaParametros.add(getParametro("id_estado", "Integer", dto.getIdEstado()));
			}
			if (dto.getIdMunicipio() != null) {
				listaParametros.add(getParametro("id_municipio", "Integer", dto.getIdMunicipio()));
			}
			if (dto.getIdRolUsuario() != null) {
				listaParametros.add(getParametro("id_rol_usuario", "Integer", dto.getIdRolUsuario()));
			}
			parametrosData.setParam(listaParametros);
			Gson gs = new Gson();
			logger.info(gs.toJson(parametrosData));
			json = clienteWeb.getRequestDataQ(parametrosData);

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
