package com.promad.recursoasignado.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ActualizaCierreGlobalDTO;
import com.promad.recursoasignado.dto.InstitucionesCierreGlobalDTO;
import com.promad.recursoasignado.dto.ItemsCierreGlobalDTO;
import com.promad.recursoasignado.dto.ObtenerCierreGlobalDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.SalidaItemsCierreGlobal;
import com.promad.recursoasignado.dto.SalidaObtenerCierreGlobal;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.service.CierreGlobalService;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class CierreGlobalServiceImpl implements CierreGlobalService {

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.store.procedure.cierre_global}")
	private String cierreGlobal;

	@Value("${nombre.paquete.tactico}")
	private String tactico;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> getInfoCierreGlobal(ObtenerCierreGlobalDTO dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(tactico);
			parametrosData.setNombreStoreProcedure(cierreGlobal);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("GET");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			if (dto.getUuid() != null) {
				listParametro.add(getParametro("uuid", "string", dto.getUuid()));
			}
			if (dto.getIdEvento() != null) {
				listParametro.add(getParametro("id_evento", "string", dto.getIdEvento()));
			}
			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", e.getCause());
		}

		if (json == null) {
			return null;
		} else {
			Gson gsbd = new Gson();

			ItemsCierreGlobalDTO respuestaItems = gsbd.fromJson(json, ItemsCierreGlobalDTO.class);

			SalidaItemsCierreGlobal respuestaItems2 = gsbd.fromJson(json, SalidaItemsCierreGlobal.class);

			List<SalidaObtenerCierreGlobal> items = new ArrayList<>();

			for (int i = 0; i < respuestaItems.getItems().size(); i++) {

				SalidaObtenerCierreGlobal cGlobal = new SalidaObtenerCierreGlobal();

				List<InstitucionesCierreGlobalDTO> inst = new ArrayList<>();

				cGlobal.setCierre_global(respuestaItems.getItems().get(i).getCierre_global());
				cGlobal.setId_tipo_cierre(Integer.parseInt(respuestaItems.getItems().get(i).getId_tipo_cierre()));
				cGlobal.setNombre_tipo(respuestaItems.getItems().get(i).getNombre_tipo());

				for (int j = 0; j < respuestaItems2.getItems2().size(); j++) {

					InstitucionesCierreGlobalDTO sInst = new InstitucionesCierreGlobalDTO();

					if (respuestaItems.getItems().get(i).getId_tipo_cierre()
							.equals(respuestaItems2.getItems2().get(j).getId_tipo_cierre())) {

						sInst.setNombre_institucion(respuestaItems2.getItems2().get(j).getNombre_institucion());
						sInst.setIcono(respuestaItems2.getItems2().get(j).getIcono());
						inst.add(sInst);

					}

				}

				cGlobal.setInstituciones(inst);
				items.add(cGlobal);
			}

			json = gsbd.toJson(items);
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> updateInfoCierreGlobal(ActualizaCierreGlobalDTO dto) {
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(tactico);
			parametrosData.setNombreStoreProcedure(cierreGlobal);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listaParametros = new ArrayList<>();

			if (dto.getUuid() != null) {
				listaParametros.add(getParametro("uuid", "int", dto.getUuid()));
			}
			if (dto.getIdEvento() != null) {
				listaParametros.add(getParametro("id_evento", "int", dto.getIdEvento()));
			}
			if (dto.getModificadoPor() != null) {
				listaParametros.add(getParametro("modificado_por", "int", dto.getModificadoPor()));
			}
			if (dto.getIdTipoCierre() != null) {
				listaParametros.add(getParametro("id_tipo_cierre", "int", dto.getIdTipoCierre()));
			}

			parametrosData.setParam(listaParametros);
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", e.getCause());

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
