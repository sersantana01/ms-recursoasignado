package com.promad.recursoasignado.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormInsertReasignarLesionadoDetenido;
import com.promad.recursoasignado.form.FormInsertTransferenciaLesionadoDetenido;
import com.promad.recursoasignado.repository.RepositoryServiceDO;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosTransferenciaPersonasServiceImpl implements RecursosAsignadosTransferenciaPersonasService {

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${reasignapersonas.paquete}")
	private String nombrePaqueteReasignaDetenidosLesionados;
	@Value("${reasignapersonas.store.reasignapersonas}")
	private String nombreStoreProcedureReasignaDetenidosLesionados;

	@Value("${transferenciapersonas.paquete}")
	private String nombrePaqueteMovimientoTransferencia;
	@Value("${transferenciapersonas.store.transferenciapersonas}")
	private String nombreStoreProcedureMovimientoTransferencia;

	@Autowired
	RepositoryServiceDO repositoryServiceDO;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> reasignarPersonas(FormInsertReasignarLesionadoDetenido parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteReasignaDetenidosLesionados);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureReasignaDetenidosLesionados);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro
					.add(getParametro("id_detenido_lesionado_inst", parametrosDataDto.getIdDetenidoLesionadoInst()));
			listParametro.add(getParametro("cantidad", parametrosDataDto.getCantidad()));
			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecursoReceptor()));
			listParametro.add(getParametro("creado_por", parametrosDataDto.getCreadoPor()));
			listParametro.add(getParametro("id_detalles", parametrosDataDto.getIdDetallesLista()));

			parametrosData.setParam(listParametro);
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
	public Mono<String> transfiereDetenidosLesionados(FormInsertTransferenciaLesionadoDetenido parametrosDataDto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteMovimientoTransferencia);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureMovimientoTransferencia);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro
					.add(getParametro("id_detenido_lesionado_inst", parametrosDataDto.getIdDetenidoLesionadoInst()));
			listParametro.add(
					getParametro("observaciones_transferencia", parametrosDataDto.getObservacionesTransferencia()));
			listParametro.add(getParametro("modificado_por", parametrosDataDto.getModificadoPor()));

			parametrosData.setParam(listParametro);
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

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;

	}

}
