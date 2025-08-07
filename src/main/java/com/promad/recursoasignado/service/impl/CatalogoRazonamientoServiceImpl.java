package com.promad.recursoasignado.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.annotations.AnnotationService;
import com.promad.recursoasignado.annotations.BaseService;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ProgramasEspecialesRazonamientoDTO;
import com.promad.recursoasignado.service.ICatalogoRazonamientoService;

@Service
@PropertySource("classpath:application.properties")
public class CatalogoRazonamientoServiceImpl extends BaseService implements ICatalogoRazonamientoService {

	private Logger logger = LoggerFactory.getLogger(CatalogoRazonamientoServiceImpl.class);

	@Value("${nombre.paquete.catalogo}")
	private String catalogo;
	@Value("${spring.application.name}")
	private String nombreMS;
	@Value("${nombre.store.procedure.cat_tipo_cierre}")
	private String catalogoRazonamiento;

	@Override
	public String obtenerCatRazonamiento(ProgramasEspecialesRazonamientoDTO dto) {
		ParametrosDataDto parametrosDataDTO = createParametrosData(catalogo, catalogoRazonamiento);

		List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
		listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
		listaParametros.add(getParametro("tipo", "String", dto.getTipo()));
		parametrosDataDTO.setParam(listaParametros);
		return consulta(parametrosDataDTO, ProgramasEspecialesRazonamientoDTO.class);
	}

	@Override
	public String insertarCatRazonamiento(ProgramasEspecialesRazonamientoDTO dto) {
		ParametrosDataDto parametrosDataDTO = createParametrosData(catalogo, catalogoRazonamiento);

		List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
		listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
		listaParametros.add(getParametro("creado_por", "int", dto.getCreadoPor()));
		listaParametros.add(getParametro("nombre_tipo", "String", dto.getNombreTipo()));
		listaParametros.add(getParametro("tipo", "String", dto.getTipo()));
		listaParametros.add(getParametro("no_atendido", "String", dto.getNoAtendido()));
		listaParametros.add(getParametro("lleva_personas", "String", dto.getLlevaPersonas()));

		parametrosDataDTO.setParam(listaParametros);
		return inserta(parametrosDataDTO);
	}

	@Override
	public String actualizarCatRazonamiento(ProgramasEspecialesRazonamientoDTO dto) {
		ParametrosDataDto parametrosDataDTO = createParametrosData(catalogo, catalogoRazonamiento);

		List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
		listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
		listaParametros.add(getParametro("modificado_por", "int", dto.getModificadoPor()));
		listaParametros.add(getParametro("nombre_tipo", "String", dto.getNombreTipo()));
		listaParametros.add(getParametro("tipo", "String", dto.getTipo()));
		listaParametros.add(getParametro("no_atendido", "String", dto.getNoAtendido()));
		listaParametros.add(getParametro("lleva_personas", "String", dto.getLlevaPersonas()));
		listaParametros.add(getParametro("id_tipo_cierre", "int", dto.getIdTipoCierre()));
		parametrosDataDTO.setParam(listaParametros);
		return actualiza(parametrosDataDTO);
	}

	@Override
	public String eliminarCatRazonamiento(ProgramasEspecialesRazonamientoDTO dto) {
		ParametrosDataDto parametrosDataDTO = createParametrosData(catalogo, catalogoRazonamiento);
		List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
		listaParametros.add(getParametro("uuid", "Integer", dto.getUuid()));
		listaParametros.add(getParametro("id_tipo_cierre", "int", dto.getIdTipoCierre()));
		listaParametros.add(getParametro("modificado_por", "int", dto.getModificadoPor()));

		parametrosDataDTO.setParam(listaParametros);
		return elimina(parametrosDataDTO);
	}

	public String idBusquedaCatRazonamiento(ProgramasEspecialesRazonamientoDTO dto) {

		ParametrosDataDto parametrosDataDTO = createParametrosData(catalogo, catalogoRazonamiento);
		List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
		listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
		parametrosDataDTO.setParam(listaParametros);
		String json = consulta(parametrosDataDTO);
		List<ProgramasEspecialesRazonamientoDTO> lista = AnnotationService.getListData(json,
				ProgramasEspecialesRazonamientoDTO.class);

		for (ProgramasEspecialesRazonamientoDTO item : lista) {
			logger.info(""+item.getIdTipoCierre());
			if (item.getIdTipoCierre().equals(dto.getIdTipoCierre())) {
				return new Gson().toJson(item);
			}
		}
		return ("No se encontro el id Accion Lista Negra " + dto.getIdTipoCierre());
	}

	@Override
	protected String getNombreMS() {
		return null;
	}

}
