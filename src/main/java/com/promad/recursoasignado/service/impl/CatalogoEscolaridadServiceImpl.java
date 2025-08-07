package com.promad.recursoasignado.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.annotations.AnnotationService;
import com.promad.recursoasignado.annotations.BaseService;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.recurso.CatalogoEscolaridadDTO;
import com.promad.recursoasignado.service.ICatalogoEscolaridadService;

@Service
@PropertySource("classpath:application.properties")
public class CatalogoEscolaridadServiceImpl extends BaseService implements ICatalogoEscolaridadService {

	@Value("${nombre.paquete.catalogo}")
	private String catalogo;
	@Value("${spring.application.name}")
	private String nombreMS;
	@Value("${nombre.store.procedure.cat_escolaridad}")
	private String cat_escolaridad;

	@Override
	public String obtenerCatalogoEscolaridad(CatalogoEscolaridadDTO dto) {
		ParametrosDataDto parametrosDataDTO = createParametrosData(catalogo, cat_escolaridad);
		List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
		listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
		parametrosDataDTO.setParam(listaParametros);

		return consulta(parametrosDataDTO, CatalogoEscolaridadDTO.class);
	}

	@Override
	public String insertarCatalogoEscolaridad(CatalogoEscolaridadDTO dto) {
		ParametrosDataDto parametrosDataDTO = createParametrosData(catalogo, cat_escolaridad);

		List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
		listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
		listaParametros.add(getParametro("nombre_escolaridad", "String", dto.getNombreEscolaridad()));
		listaParametros.add(getParametro("creado_por", "int", dto.getCreadoPor()));
		parametrosDataDTO.setParam(listaParametros);

		return inserta(parametrosDataDTO);
	}

	@Override
	public String actualizarCatalogoEscolaridad(CatalogoEscolaridadDTO dto) {
		ParametrosDataDto parametrosDataDTO = createParametrosData(catalogo, cat_escolaridad);

		List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
		listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
		listaParametros.add(getParametro("id_escolaridad", "int", dto.getIdEscolaridad()));
		listaParametros.add(getParametro("nombre_escolaridad", "String", dto.getNombreEscolaridad()));
		listaParametros.add(getParametro("modificado_por", "int", dto.getModificadoPor()));
		parametrosDataDTO.setParam(listaParametros);

		return actualiza(parametrosDataDTO);
	}

	@Override
	public String eliminarCatalogoEscolaridad(CatalogoEscolaridadDTO dto) {
		ParametrosDataDto parametrosDataDTO = createParametrosData(catalogo, cat_escolaridad);

		List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
		listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
		listaParametros.add(getParametro("id_escolaridad", "int", dto.getIdEscolaridad()));
		parametrosDataDTO.setParam(listaParametros);

		return elimina(parametrosDataDTO);
	}

	@Override
	public String obtenerEscolaridad(CatalogoEscolaridadDTO dto) {

		ParametrosDataDto parametrosDataDTO = createParametrosData(catalogo, cat_escolaridad);
		List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
		listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
		parametrosDataDTO.setParam(listaParametros);
		String json = consulta(parametrosDataDTO);
		List<CatalogoEscolaridadDTO> lista = AnnotationService.getListData(json, CatalogoEscolaridadDTO.class);

		for (CatalogoEscolaridadDTO item : lista) {
			if (item.getIdEscolaridad() == (dto.getIdEscolaridad())) {
				return new Gson().toJson(item);
			}
		}
		return "No se encontro escolaridad con el Id: " + dto.getIdEscolaridad();
	}

	@Override
	protected String getNombreMS() {
		return null;
	}

}
