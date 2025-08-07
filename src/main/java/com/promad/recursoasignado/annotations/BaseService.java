package com.promad.recursoasignado.annotations;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public abstract class BaseService {

	Logger logger = LoggerFactory.getLogger(BaseService.class);

	@Autowired
	ClienteWeb clienteWeb;

	protected static final String POST = "POST";
	protected static final String PUT = "PUT";
	protected static final String DELETE = "DELETE";
	protected static final String GET = "GET";
	protected static final String INTEGER = "Integer";
	protected static final String STRING = "String";

	protected ParametrosDataDto createParametrosData(String paquete, String storeProcedure) {
		ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
		parametrosDataDTO.setNombrePaquete(paquete);
		parametrosDataDTO.setNombreStoreProcedure(storeProcedure);
		parametrosDataDTO.setNombreMs(getNombreMS());
		return parametrosDataDTO;
	}

	protected ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;
	}

	protected String getNombreMS() {
		return "MS-Catalogos";
	}

	protected String consulta(ParametrosDataDto parametrosDataDTO) {
		logger.info(new Gson().toJson(parametrosDataDTO));
		try {
			return clienteWeb.getRequestDataQ(parametrosDataDTO);
		} catch (Exception e) {
			logger.error("Error al consultar: \n", e);
			throw new ExceptionRecursosAsignados("Ocurrio un Error Inesperado", e);
		}
	}

	protected String consulta(ParametrosDataDto parametrosDataDTO, Class<?> clazz) {
		logger.info(new Gson().toJson(parametrosDataDTO));
		try {
			String consulta = clienteWeb.getRequestDataQ(parametrosDataDTO);
			ResultadoDTO resultado = new ResultadoDTO(AnnotationService.getListData(consulta, clazz));
			return new Gson().toJson(resultado);
		} catch (Exception e) {
			logger.error("Error al consultar: \n", e);
			throw new ExceptionRecursosAsignados("Ocurrio un Error Inesperado. " + e.getMessage(), e);
		}
	}

	protected String inserta(ParametrosDataDto parametrosDataDTO) {
		parametrosDataDTO.setTipo(POST);
		logger.info(new Gson().toJson(parametrosDataDTO));
		try {
			return clienteWeb.getRequestDataCQ(parametrosDataDTO);
		} catch (Exception e) {
			logger.error("Error al insertar: \n", e);
			throw new ExceptionRecursosAsignados("Ocurrio un Error Inesperado", e);
		}
	}

	protected String actualiza(ParametrosDataDto parametrosDataDTO) {
		parametrosDataDTO.setTipo(PUT);
		logger.info(new Gson().toJson(parametrosDataDTO));
		try {
			return clienteWeb.getRequestDataCQ(parametrosDataDTO);
		} catch (Exception e) {
			logger.error("Error al actualizar: \n", e);
			throw new ExceptionRecursosAsignados("Ocurrio un Error Inesperado", e);
		}
	}

	protected String elimina(ParametrosDataDto parametrosDataDTO) {
		parametrosDataDTO.setTipo(DELETE);
		logger.info(new Gson().toJson(parametrosDataDTO));
		try {
			return clienteWeb.getRequestDataCQ(parametrosDataDTO);
		} catch (Exception e) {
			logger.error("Error al eliminar: \n", e);
			throw new ExceptionRecursosAsignados("Ocurrio un Error Inesperado", e);
		}
	}

	protected String convertToResultado(List<?> items) {
		ResultadoDTO resultado = new ResultadoDTO(items);
		return new Gson().toJson(resultado);
	}
}
