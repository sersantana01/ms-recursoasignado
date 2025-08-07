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
import com.promad.recursoasignado.dto.CombinarIncidentesDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.service.ICombinarIncidentesService;
import com.promad.recursoasignado.utils.BitacoraService;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class CombinarIncidentesServiceImpl implements ICombinarIncidentesService {

	private Logger logger = LoggerFactory.getLogger(CombinarIncidentesServiceImpl.class);

	@Autowired
	ClienteWeb clienteWeb;

	@Autowired
	BitacoraService bitacora;

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${spring.application.name}")
	private String nombreMS;
	@Value("${nombre.store.procedure.evento_asociado}")
	private String evento_asociado;

	@Override
	public Mono<String> combinarIncidente(CombinarIncidentesDTO dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(evento_asociado);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "Integer", dto.getUuid()));
			listaParametros.add(getParametro("direccion_ip", "String", dto.getDireccionIp()));
			listaParametros.add(getParametro("id_evento_asociado", "Integer", dto.getIdEventoAsociado()));
			listaParametros.add(getParametro("id_primer_evento", "Integer", dto.getIdPrimerEvento()));
			listaParametros.add(getParametro("inst_asignada_asociado", "Integer", dto.getInstAsignadaAsociado()));
			listaParametros.add(getParametro("inst_asignada_primera", "Integer", dto.getInstAsignadaPrimera()));
			listaParametros.add(getParametro("tipo_recurrente", "Integer", dto.getTipoRecurrente()));
			listaParametros.add(getParametro("creado_por", "Integer", dto.getCreadoPor()));
			listaParametros.add(getParametro("id_institucion", "String", dto.getIdInstitucion()));
			if(dto.getGuidItop() != null)
				listaParametros.add(getParametro("guid_itop", "String", dto.getGuidItop()));
			parametrosData.setParam(listaParametros);
			Gson gs = new Gson();
			logger.info(gs.toJson(parametrosData));
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", "004");

		}

		return Mono.just(json);

	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;

	}

}
