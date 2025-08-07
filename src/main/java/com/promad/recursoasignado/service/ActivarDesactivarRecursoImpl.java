package com.promad.recursoasignado.service;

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
import com.promad.recursoasignado.dto.ActivarDesactivarRecurso;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class ActivarDesactivarRecursoImpl implements IActivarDesactivarRecursoImpl {
	
	private Logger logger = LoggerFactory.getLogger(ActivarDesactivarRecursoImpl.class);

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.paquete.catalogo}")
	private String catalogo;

	@Value("${nombre.paquete.despacho}")
	private String despacho;

	@Value("${nombre.paquete.telefonista}")
	private String telefonista;

	@Value("${nombre.store.procedure.cat_grupo_recurso}")
	private String cat_grupo_recurso;

	@Value("${nombre.store.procedure.cat_instituciones_filtro}")
	private String cat_instituciones_filtro;

	@Value("${nombre.store.procedure.recurso_inactivo}")
	private String recurso_inactivo;

	@Value("${nombre.store.procedure.cat_zp_institucion}")
	private String catZpInstitucion;

	@Value("${nombre.store.procedure.recurso_activo}")
	private String recursosActivos;

	@Value("${nombre.store.procedure.cat_zp_recurso_activo}")
	private String catZpRecursoActivo;

	@Value("${nombre.store.procedure.elementos_asignados}")
	private String elementosAsignados;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> obtenerGrupoRecurso(ActivarDesactivarRecurso activarDesactivarRecurso) {
		
		String json = null;
		
		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(catalogo);
			parametrosDataDTO.setNombreStoreProcedure(cat_grupo_recurso);
			parametrosDataDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "int", activarDesactivarRecurso.getUuid()));
			listaParametros.add(getParametro("id_institucion", "int", activarDesactivarRecurso.getIdInstitucion()));
			parametrosDataDTO.setParam(listaParametros);
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", e.getCause());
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

	@Override
	public Mono<String> obtenerInstituciones(ActivarDesactivarRecurso dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(catalogo);
			parametrosDataDTO.setNombreStoreProcedure(cat_instituciones_filtro);
			parametrosDataDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "int", dto.getUuid()));
			if (dto.getIdEstado() != null) {
				listaParametros.add(getParametro("id_estado", "int", dto.getIdEstado()));
			}
			if (dto.getIdMunicipio() != null) {
				listaParametros.add(getParametro("id_municipio", "int", dto.getIdMunicipio()));
			}
			parametrosDataDTO.setParam(listaParametros);
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", e.getCause());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> obtenerRecursosInactivos(ActivarDesactivarRecurso dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(despacho);
			parametrosDataDTO.setNombreStoreProcedure(recurso_inactivo);
			parametrosDataDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "int", dto.getUuid()));
			listaParametros.add(getParametro("id_institucion", "int", dto.getIdInstitucion()));
			if (dto.getIdGrupoRecurso() != null) {
				listaParametros.add(getParametro("id_grupo_recurso", "int", dto.getIdGrupoRecurso()));
			}
			parametrosDataDTO.setParam(listaParametros);
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", e.getCause());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> obtenerZps(ActivarDesactivarRecurso dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosDTO = new ParametrosDataDto();
			parametrosDTO.setNombrePaquete(catalogo);
			parametrosDTO.setNombreStoreProcedure(catZpInstitucion);
			parametrosDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("id_institucion", "Integer", dto.getIdInstitucion()));
			parametrosDTO.setParam(listaParametros);
			logger.info(new Gson().toJson(parametrosDTO));
			json = clienteWeb.getRequestDataQ(parametrosDTO);
			System.out.println(json);
		} catch (Exception ex) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", ex.getMessage());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> obtenerRecursosActivos(ActivarDesactivarRecurso dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosDTO = new ParametrosDataDto();
			parametrosDTO.setNombreMs(nombreMS);
			parametrosDTO.setNombrePaquete(despacho);
			parametrosDTO.setNombreStoreProcedure(recursosActivos);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("id_institucion", "Integer", dto.getIdInstitucion()));
			if (dto.getIdGrupoRecurso() != null) {
				listaParametros.add(getParametro("id_grupo_recurso", "Integer", dto.getIdGrupoRecurso()));
			}
			parametrosDTO.setParam(listaParametros);
			json = clienteWeb.getRequestDataQ(parametrosDTO);
		} catch (Exception ex) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", ex.getMessage());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> obtenerZpRecurso(ActivarDesactivarRecurso dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosDTO = new ParametrosDataDto();
			parametrosDTO.setNombrePaquete(catalogo);
			parametrosDTO.setNombreStoreProcedure(catZpRecursoActivo);
			parametrosDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "Integer", dto.getUuid()));
			listaParametros.add(getParametro("id_recurso", "String", dto.getIdRecurso()));
			listaParametros.add(getParametro("id_institucion", "Integer", dto.getIdInstitucion()));
			parametrosDTO.setParam(listaParametros);
			json = clienteWeb.getRequestDataQ(parametrosDTO);
		} catch (Exception ex) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", ex.getMessage());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> desactivarRecurso(ActivarDesactivarRecurso dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosDTO = new ParametrosDataDto();
			parametrosDTO.setNombrePaquete(despacho);
			parametrosDTO.setNombreStoreProcedure(recurso_inactivo);
			parametrosDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("id_recurso", "String", dto.getIdRecurso()));
			listaParametros.add(getParametro("modificado_por", "Integer", dto.getModificadoPor()));
			parametrosDTO.setParam(listaParametros);
			logger.info(new Gson().toJson(parametrosDTO));
			json = clienteWeb.getRequestDataCQ(parametrosDTO);
			logger.info(json);
		} catch (Exception ex) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", ex.getMessage());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> activarRecurso(ActivarDesactivarRecurso dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosDTO = new ParametrosDataDto();
			parametrosDTO.setNombrePaquete(despacho);
			parametrosDTO.setNombreStoreProcedure(recursosActivos);
			parametrosDTO.setNombreMs(nombreMS);
			parametrosDTO.setTipo("POST");
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("id_recurso", "String", dto.getIdRecurso()));
			listaParametros.add(getParametro("creado_por", "integer", dto.getCreadoPor()));
			listaParametros.add(getParametro("izp", "String", dto.getIzp()));
			parametrosDTO.setParam(listaParametros);
			logger.info(new Gson().toJson(parametrosDTO));
			json = clienteWeb.getRequestDataCQ(parametrosDTO);
			logger.info(json);
		} catch (Exception ex) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", ex.getMessage());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> obtenerElementosAsignados(ActivarDesactivarRecurso dto) {
		
		String json = null;
		
		try {
			ParametrosDataDto parametrosDTO = new ParametrosDataDto();
			parametrosDTO.setNombrePaquete(despacho);
			parametrosDTO.setNombreStoreProcedure(elementosAsignados);
			parametrosDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<>();
			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("id_recurso", "String", dto.getIdRecurso()));
			listaParametros.add(getParametro("id_institucion", "Integer", dto.getIdInstitucion()));
			parametrosDTO.setParam(listaParametros);
			json = clienteWeb.getRequestDataQ(parametrosDTO);
		} catch (Exception ex) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", ex.getMessage());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> eliminarTripulante(ActivarDesactivarRecurso dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosDTO = new ParametrosDataDto();
			parametrosDTO.setNombrePaquete(despacho);
			parametrosDTO.setNombreStoreProcedure(elementosAsignados);
			parametrosDTO.setNombreMs(nombreMS);
			parametrosDTO.setTipo("DELETE");
			List<ParametrosDto> listaParametros = new ArrayList<>();
			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("id_elementos", "String", dto.getIdElementos()));
			parametrosDTO.setParam(listaParametros);
			logger.info(new Gson().toJson(parametrosDTO));
			json = clienteWeb.getRequestDataCQ(parametrosDTO);
			logger.info(json);
		} catch (Exception ex) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", ex.getMessage());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> insertarTripulante(ActivarDesactivarRecurso dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosDTO = new ParametrosDataDto();
			parametrosDTO.setNombrePaquete(despacho);
			parametrosDTO.setNombreStoreProcedure(elementosAsignados);
			parametrosDTO.setNombreMs(nombreMS);
			parametrosDTO.setTipo("POST");
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("id_recurso", "integer", dto.getIdRecurso()));
			listaParametros.add(getParametro("json_elem", "integer", dto.getJson()));
			parametrosDTO.setParam(listaParametros);
			logger.info(new Gson().toJson(parametrosDTO));
			json = clienteWeb.getRequestDataCQ(parametrosDTO);
			logger.info(json);
		} catch (Exception ex) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", ex.getMessage());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

}
