package com.promad.recursoasignado.service;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.InactivoTemporalmenteDTO;
import com.promad.recursoasignado.dto.NotificacionEstatusUnidadSiga;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoEventoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormInactivoRecurso;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosInactivoImpl implements RecursosAsignadosInactivoService {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosInactivoImpl.class);

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${spring.application.name}")
	private String nombreMS;
	@Value("${nombre.store.procedure.mov_inactivo}")
	private String mov_inactivo;

	@Value("${catinactivo.paquete}")
	private String nombrePaqueteCatInactivo;
	@Value("${catinactivo.store.getcatinactivo}")
	private String nombreStoreProcedureCatInactivo;
	
	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;


	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> ponerInactivoRecurso(FormInactivoRecurso parametrosDataDto) {

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(mov_inactivo);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			listParametro.add(getParametro("uuid", "Integer", parametrosDataDto.getUuid().toString()));
			listParametro.add(getParametro("id_recurso", "Integer", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("id_usuario", "Integer", parametrosDataDto.getIdUsuario()));
			listParametro.add(getParametro("id_municipio", "Integer", parametrosDataDto.getIdMunicipio()));
			if (parametrosDataDto.getIdActividadInhabilitado() != null)
				listParametro.add(getParametro("id_actividad_inhabilitado", "Integer",
						parametrosDataDto.getIdActividadInhabilitado()));
			if (parametrosDataDto.getLatitud() != null)
				listParametro.add(getParametro("latitud", "String", parametrosDataDto.getLatitud()));
			if (parametrosDataDto.getLonguitud() != null)
				listParametro.add(getParametro("longuitud", "String", parametrosDataDto.getLonguitud()));
			if (parametrosDataDto.getIdEvento() != null)
				listParametro.add(getParametro("id_evento", "String", parametrosDataDto.getIdEvento()));
			if (parametrosDataDto.getFechaInicio() != null) {
				listParametro.add(getParametros("fecha_inicio", parametrosDataDto.getFechaInicio()));
			}
			listParametro.add(getParametro("observacion", "String", parametrosDataDto.getObservacion()));
			listParametro.add(getParametro("lugar", "String", parametrosDataDto.getLugar()));

			listParametro.add(getParametro("uuid_origen", "String",
					parametrosDataDto.getUuidOrigen() == null ? parametrosDataDto.getUuid()
							: parametrosDataDto.getUuidOrigen()));

			listParametro.add(getParametro("V_ESTATUS_ACTUAL", "String", parametrosDataDto.getEstatusActualRecurso()));

			parametrosData.setParam(listParametro);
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

	@Override
	public Mono<String> obtieneCatActividadInactivo(FormInactivoRecurso parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteCatInactivo);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureCatInactivo);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			parametrosData.setParam(listParametro);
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

	@Override
	public Mono<String> actualizarInactivoTemporalmente(InactivoTemporalmenteDTO dto) {

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(mov_inactivo);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("PUT");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("id_recurso", "Integer", dto.getIdRecurso()));
			listParametro.add(getParametro("modificado_por", "Integer", dto.getModificadoPor()));
			if (dto.getFechaInicio() != null) {
				listParametro.add(getParametros("fecha", dto.getFechaInicio()));
			}
			listParametro.add(getParametro("v_estatus_actual", "Integer", dto.getEstatusActualRecurso()));
			listParametro.add(getParametro("uuid", "Integer", dto.getUuid()));
			listParametro.add(getParametro("uuid_origen", "String",
					dto.getUuidOrigen() == null ? dto.getUuid() : dto.getUuidOrigen()));

			parametrosData.setParam(listParametro);
			logger.info(new Gson().toJson(parametrosData));
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {
			ResponseMovimientosRecursoDto rm = new ResponseMovimientosRecursoDto();
			rm.setERROR("EBA667");
			rm.setMENSAJE(e.getMessage());

			json = new Gson().toJson(rm);
		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	private ParametrosDto getParametros(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;

	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;

	}
	
	 public void notificarSigaEstusUnidad(String uudi, String idRecurso , String idEvento  ) {
	    	try {
	    		
	    		
	    		ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
				parametrosDataDTO.setNombrePaquete(despacho);
				parametrosDataDTO.setNombreStoreProcedure(detalle_recurso_evento);
				parametrosDataDTO.setNombreMs(nombreMS);
				List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
				listaParametros.add(getParametro("uuid", uudi));

				if (idRecurso!= null) {
					listaParametros.add(getParametro("id_evento",idEvento ));
				}
				if (idRecurso != null) {
					listaParametros.add(getParametro("id_recurso", idRecurso));
				}

				parametrosDataDTO.setParam(listaParametros);
				String jsonRespDetalleRecuEvento = clienteWeb.getRequestDataQ(parametrosDataDTO);

				ResponseDetalleRecursoEventoDTO respDetalleEventoDTO = new Gson()
						.fromJson(jsonRespDetalleRecuEvento, ResponseDetalleRecursoEventoDTO.class);

				String nombreRecurso=respDetalleEventoDTO.getRecurso().get(0).getNombre_recurso();
				String nombreTipoRecurso=respDetalleEventoDTO.getRecurso().get(0).getId_tipo_recurso()+"";
	    		
	    		NotificacionEstatusUnidadSiga notificacionEstatusUnidadSiga = new NotificacionEstatusUnidadSiga
						(uudi, 
						 idRecurso, 
						 nombreRecurso, 
						 "PICKUP", 
						 nombreTipoRecurso,
						 "INACTIVO TEMPORALMENTE");
	    		
	    		//gger.info("PARA NOTIF PUSH Estaus EN SIGA : "+new Gson().toJson(notificacionEstatusUnidadSiga));
	    		clienteWeb.notificarSigaEstatusUnidad (notificacionEstatusUnidadSiga);
				
			}catch(Exception e) {
				
			}

	    }
	 
	    private ParametrosDto getParametro(String nombreParametro, String valor) {
			ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
			return parametro;

		}

	

}
