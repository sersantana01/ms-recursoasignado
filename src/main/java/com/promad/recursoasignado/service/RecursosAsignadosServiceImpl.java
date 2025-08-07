package com.promad.recursoasignado.service;

import java.io.IOException;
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
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser; 
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ElementoRecurso;
import com.promad.recursoasignado.dto.FormConfirmaMovimientoRecDTO;
import com.promad.recursoasignado.dto.InformacionIncidente;
import com.promad.recursoasignado.dto.Items;
import com.promad.recursoasignado.dto.JsonRespEventoFolioDTO;
import com.promad.recursoasignado.dto.UnidadAtencionDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.RecursoEstatus;
import com.promad.recursoasignado.dto.RecursoEstatusJSON;
import com.promad.recursoasignado.dto.RecursoJson;
import com.promad.recursoasignado.dto.RecursoPuntoFijo;
import com.promad.recursoasignado.dto.RespDetalleUnidad;
import com.promad.recursoasignado.dto.Response;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoEventoDTO;
import com.promad.recursoasignado.dto.ResponseErroresControladosBDDTO;
import com.promad.recursoasignado.dto.ResponseListaRecursosDto;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.ResponseRecursoDetalleDto;
import com.promad.recursoasignado.dto.RespuestaListaRecursosDTO;
import com.promad.recursoasignado.dto.SalidaRecursoPuntoFijo;
import com.promad.recursoasignado.dto.SectorInstitucionJson;
import com.promad.recursoasignado.dto.SectorJson;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormGetCatTipoMov;
import com.promad.recursoasignado.form.FormGetInstPlanMaestro;
import com.promad.recursoasignado.form.FormGetRecursosAsigEvento;
import com.promad.recursoasignado.form.FormGetRecursosByZp;
import com.promad.recursoasignado.form.FormGetRecursosDeInstituciones;
import com.promad.recursoasignado.form.FormInsertRecursoAsig;
import com.promad.recursoasignado.utils.BitacoraService;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosServiceImpl implements RecursosAsignadosService {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosServiceImpl.class);

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${movimientos.paquete}")
	private String nombrePaqueteMov;
	@Value("${movimientos.store.gettipomovimiento}")
	private String nombreStoreProcedureGetTiposMov;

	@Value("${recursoasignado.paquete}")
	private String nombrePaqueteRecAsign;
	@Value("${recursoasignado.store.insertrecasignado}") // mov_camino_evento
	private String nombreStoreProcedureInsertRecAsign;

	@Value("${instplanmaestro.paquete}")
	private String nombrePaqueteInstitucionesPlan;
	@Value("${instplanmaestro.store.getinstdespachador}")
	private String nombreStoreProcedureGetInstPlan;

	@Value("${recursosplanmaestro.paquete}")
	private String nombrePaqueteRecursosInst;
	@Value("${recursosplanmaestro.store.getinstrecursos}")
	private String nombreStoreProcedureGetRecursosInst;

	@Value("${getrecursosasignadosevento.paquete}")
	private String nombrePaqueteGetRecursosAsigEvento;
	@Value("${getrecursosasignadosevento.store.getrecursosasignadosevento}")
	private String nombreStoreProcedureGetRecursosAsigEvento;

	@Value("${institucionesrecibendetenidos.paquete}")
	private String nombrePaqueteListaInstitucionesDetenidos;
	@Value("${institucionesrecibendetenidos.store.institucionesrecibendetenidos}")
	private String nombreStoreProcedureListaInstitucionesDetenidos;

	@Value("${institucionesrecibenlesionados.paquete}")
	private String nombrePaqueteListaInstitucionesLesionados;
	@Value("${institucionesrecibenlesionados.store.institucionesrecibenlesionados}")
	private String nombreStoreProcedureListaInstitucionesLesionados;

	@Value("${nombre.paquete.despacho}")
	private String despacho;

	@Value("${nombre.store.procedure.cat_tipo_movimiento_recurso_detalle}")
	private String cat_tipo_movimiento_recurso_detalle;
	@Value("${nombre.store.procedure.recurso_asignado}")
	private String recurso_asignado;

	@Value("${getrecursosporzp.paquete}")
	private String nombrePaqueteGetRecursosZp;
	@Value("${getrecursosporzp.store.getrecursosporzp}")
	private String nombreStoreProcedureGetRecursosZp;

	@Value("${nombre.store.procedure.mov_punto_fijo}")
	private String mov_punto_fijo;

	@Value("${nombre.store.procedure.detalle_recurso}")
	private String detalle_recurso;

	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;

	@Value("${nombre.paquete.telefonista}")
	private String telefonista;

	@Value("${nombre.store.procedure.ultima_sesion}")
	private String ultima_sesion;

	@Value("${url.cad.estatusunidad}")
	private String cadEstatusUnidadUrl;

	@Autowired
	BitacoraService bitacora;
	@Autowired
	ClienteWeb clienteWeb;

	@Autowired
	public RecursosAsignadosServiceImpl() {

	}

	@Override
	public Mono<String> obtenerCatalogoTipoMovimientos(FormGetCatTipoMov parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteMov);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureGetTiposMov);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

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
	public String obtenerCatalogoTipoMovimientosJSON(FormGetCatTipoMov parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteMov);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureGetTiposMov);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");
		}
		return json;
	}

	@Override
	public  ResponseEntity<String>  insertRecursoAsignado(FormInsertRecursoAsig parametrosDataDto) {

		String json = null;
		 ResponseEntity<String>  responseFinal = null;

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteRecAsign);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureInsertRecAsign);
			/*parametrosData.setNombrePaquete("test");
			parametrosData.setNombreStoreProcedure("test_500");*/
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			listParametro.add(getParametro("uuid", parametrosDataDto.getUuid()));


			if (parametrosDataDto.getEstatusActualRecurso() != null)
			listParametro.add(getParametro("v_estatus_actual", parametrosDataDto.getEstatusActualRecurso()));

			if (parametrosDataDto.getIdInstAsignada() != null)
				listParametro.add(getParametro("id_inst_asignada", parametrosDataDto.getIdInstAsignada()));

			if (parametrosDataDto.getIdRecurso() != null)
				listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));

			if (parametrosDataDto.getFechaInicio() != null) {
				listParametro.add(getParametro("fecha_inicio", parametrosDataDto.getFechaInicio()));
			}

			if (parametrosDataDto.getIdUsuario() != null)
				listParametro.add(getParametro("id_usuario", parametrosDataDto.getIdUsuario()));

			if (parametrosDataDto.getIdEvento() != null)
				listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));

			if (parametrosDataDto.getCreadoPor() != null)
				listParametro.add(getParametro("creado_por", parametrosDataDto.getCreadoPor()));
			
			if (parametrosDataDto.getGuidItop() != null)
				listParametro.add(getParametro("guid_itop", parametrosDataDto.getGuidItop()));

			listParametro.add(
					getParametro("uuid_origen", parametrosDataDto.getUuidOrigen() == null ? parametrosDataDto.getUuid()
							: parametrosDataDto.getUuidOrigen()));

			parametrosData.setParam(listParametro);
			//json = clienteWeb.getRequestDataCQ(parametrosData);
	    	logger.info(new Gson().toJson(parametrosData));
			
		    responseFinal = (this.clienteWeb.getResponseEntity(this.clienteWeb.getRequestDataORDSCQ(parametrosData))).block();
			 

			logger.info(new Gson().toJson(responseFinal.getBody()));

			  return responseFinal;

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", "004");
			
		}

		 

	}

	@Override
	public Mono<String> asignarRecursoPuntoFijo(RecursoPuntoFijo unidadPuntoFijo) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
		String json = null;

		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteRecAsign);
			parametrosData.setNombreStoreProcedure(mov_punto_fijo);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listaParametros = new ArrayList<>();
			listaParametros.add(getParametro("uuid", "int", unidadPuntoFijo.getUuid()));
			listaParametros.add(getParametro("id_recurso", "int", unidadPuntoFijo.getIdRecurso()));
			listaParametros.add(getParametro("id_recurso_asg", "int", unidadPuntoFijo.getIdRecursoAsignado()));
			listaParametros.add(getParametro("lugar", "string", unidadPuntoFijo.getLugar()));
			listaParametros.add(getParametro("id_estado", "int", unidadPuntoFijo.getIdEstado()));
			listaParametros.add(getParametro("id_municipio", "int", unidadPuntoFijo.getIdMunicipio()));
			if (unidadPuntoFijo.getIdColonia() != null) {
				listaParametros.add(getParametro("id_colonia", "int", unidadPuntoFijo.getIdColonia()));
			}
			if (unidadPuntoFijo.getLatitud() != null) {
				listaParametros.add(getParametro("latitud", "string", unidadPuntoFijo.getLatitud()));
			}
			if (unidadPuntoFijo.getLongitud() != null) {
				listaParametros.add(getParametro("longitud", "string", unidadPuntoFijo.getLongitud()));
			}
			listaParametros.add(getParametro("objetivo", "string", unidadPuntoFijo.getObjetivo()));
			listaParametros.add(getParametro("id_usuario", "int", unidadPuntoFijo.getIdUsuario()));
			if (unidadPuntoFijo.getFechaInicio() != null) {
				listaParametros.add(getParametro("fecha_inicio", unidadPuntoFijo.getFechaInicio()));
			}
			listaParametros.add(getParametro("v_estatus_actual", "String", unidadPuntoFijo.getEstatusActualRecurso()));
			listaParametros.add(getParametro("uuid_origen", "Integer",
					unidadPuntoFijo.getUuidOrigen() == null ? unidadPuntoFijo.getUuid()
							: unidadPuntoFijo.getUuidOrigen()));

			parametrosData.setParam(listaParametros);
			logger.info("LO QUE MANDA ESTATUS PUNTO FIJO:::" + new Gson().toJson(parametrosData));
			json = clienteWeb.getRequestDataCQ(parametrosData);

			logger.info("LO QUE RECIBE ESTATUS PUNTO FIJO:::" + json);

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
	public Mono<String> salidaRecursoPuntoFijo(SalidaRecursoPuntoFijo salidaRecurso) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteRecAsign);
			parametrosData.setNombreStoreProcedure(mov_punto_fijo);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("PUT");

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "String", salidaRecurso.getUuid()));
			listaParametros.add(getParametro("observacion", "String", salidaRecurso.getObservacion()));
			listaParametros
					.add(getParametro("id_movimiento_recurso", "Integer", salidaRecurso.getIdMovimientoRecurso()));
			listaParametros.add(getParametro("fecha_fin", "String", salidaRecurso.getFechaFin()));
			listaParametros.add(getParametro("direccion_ip", "String", salidaRecurso.getDireccionIp()));
			listaParametros.add(getParametro("modificado_por", "Integer", salidaRecurso.getModificadoPor()));
			listaParametros.add(getParametro("id_recurso", "Integer", salidaRecurso.getIdRecurso()));
			listaParametros.add(getParametro("uuid_origen", "Integer",
					salidaRecurso.getUuidOrigen() == null ? salidaRecurso.getUuid() : salidaRecurso.getUuidOrigen()));

			parametrosData.setParam(listaParametros);
			json = clienteWeb.getRequestDataCQ(parametrosData);
		} catch (Exception ex) {
			throw new ExceptionRecursosAsignados("Error en la comunicacion con servicio", ex.getMessage());
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> obtenerInstAsignadasDespachador(FormGetInstPlanMaestro parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteInstitucionesPlan);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureGetInstPlan);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_usuario", parametrosDataDto.getIdUsuario()));
			listParametro.add(getParametro("id_rol_usuario", parametrosDataDto.getIdRol()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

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
	public Mono<String> getInstitucionesParaDetenidosLesionados(FormGetInstPlanMaestro parametrosDataDto) {

		logger.info(parametrosDataDto.getvOpcion());

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteListaInstitucionesDetenidos);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureListaInstitucionesDetenidos);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));

			if (parametrosDataDto.getvOpcion() != null) // DETENIDOS: 2 , LESIONADOS 1
				listParametro.add(getParametro("v_opcion", parametrosDataDto.getvOpcion()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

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
	public Mono<String> obtenerRecursosAsignadosEvento(FormGetRecursosAsigEvento parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteGetRecursosAsigEvento);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureGetRecursosAsigEvento);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("ID_EVENTO", parametrosDataDto.getIdEvento()));
			listParametro.add(getParametro("id_inst_asign", parametrosDataDto.getIdInstAsig()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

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
	public Mono<String> getRecursosByZp(FormGetRecursosByZp parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteGetRecursosZp);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureGetRecursosZp);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("ZP", parametrosDataDto.getZp()));
			listParametro.add(getParametro("ID_ROL_USUARIOS", parametrosDataDto.getIdRolUsuario()));
			listParametro.add(getParametro("ID_INSTITUCION", parametrosDataDto.getIdInstitucion()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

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
	public Mono<String> obtenerRecursosDeInstitucionesDespachador(FormGetRecursosDeInstituciones parametrosDataDto)
			throws JsonParseException, JsonMappingException, IOException {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteRecursosInst);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureGetRecursosInst);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));

			if (parametrosDataDto.getIdInstitucion() != null)
				listParametro.add(getParametro("ID_INSTITUCION", parametrosDataDto.getIdInstitucion()));

			if (parametrosDataDto.getIdUsuario() != null)
				listParametro.add(getParametro("ID_USUARIO", parametrosDataDto.getIdUsuario()));

			if (parametrosDataDto.getIdRolUsuario() != null)
				listParametro.add(getParametro("id_rol_usuario", parametrosDataDto.getIdRolUsuario()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataQ(parametrosData);

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");
		}

		if (json == null) {
			return null;
		} else {
			
			ResponseListaRecursosDto responseLista = new Gson().fromJson(json, ResponseListaRecursosDto.class);
			
			RespuestaListaRecursosDTO respuestaListaRecursosDTO = new RespuestaListaRecursosDTO();
			
			respuestaListaRecursosDTO.setRecursos(responseLista.getItems());
			
			return Mono.just(new Gson().toJson(respuestaListaRecursosDTO));

		}
	}

	@Override
	public Mono<String> descripcionUnidad(InformacionIncidente descripcionevento) {

		String json = null;
		RespDetalleUnidad resp = new RespDetalleUnidad();
		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(despacho);
			parametrosDataDTO.setNombreStoreProcedure(detalle_recurso);
			parametrosDataDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "int", descripcionevento.getUuid()));

			if (descripcionevento.getIdRecurso() != null) {
				listaParametros.add(getParametro("id_recurso", "int", descripcionevento.getIdRecurso()));
			}

			parametrosDataDTO.setParam(listaParametros);
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
			ObjectMapper objectMapper = new ObjectMapper();
			Gson gson = new GsonBuilder().serializeNulls().create();

			JsonParser parser = new JsonParser();
			JsonElement jsonTree = parser.parse(json);
			JsonObject jsonObject = jsonTree.getAsJsonObject();
			JsonElement jsonElement = jsonObject.get("Recurso");
			List<RecursoJson> recursoJsonList = objectMapper.readValue(gson.toJson(jsonElement),
					new TypeReference<List<RecursoJson>>() {
					});
			RecursoJson recursoJson = new RecursoJson();

			//////////////// NUEVO SECTORIZACION
			JsonParser parser2 = new JsonParser();
			JsonElement jsonTree2 = parser2.parse(json);
			JsonObject jsonObject2 = jsonTree2.getAsJsonObject();
			JsonElement jsonElement2 = jsonObject2.get("Sector");
			List<SectorJson> sectorJsonList = objectMapper.readValue(gson.toJson(jsonElement2),
					new TypeReference<List<SectorJson>>() {
					});

			String listZp = "";
			String listCuadrantes = "";
			String listSectores = "";

			for (SectorJson sector : sectorJsonList) {
				listZp += sector.getZps() + ",";
				listCuadrantes += sector.getCuadrante() + ",";
				listSectores += sector.getSector() + ",";

			}
			// SE QUITA LA ULTIMA COMA QUE SE PONE EN EL STRING
			if (listZp.length() > 0) {
				listZp = listZp.substring(0, listZp.length() - 1);
			} else {
				listZp = null;
			}
			recursoJson.setList_zp(listZp);

			// SE QUITA LA ULTIMA COMA QUE SE PONE EN EL STRING
			if (listCuadrantes.length() > 0) {
				listCuadrantes = listCuadrantes.substring(0, listCuadrantes.length() - 1);
			} else {
				listCuadrantes = null;
			}
			recursoJson.setList_cuadrantes(listCuadrantes);

			// SE QUITA LA ULTIMA COMA QUE SE PONE EN EL STRING
			if (listSectores.length() > 0) {
				listSectores = listSectores.substring(0, listSectores.length() - 1);
			} else {
				listSectores = null;
			}
			recursoJson.setList_sectores(listSectores);

			List<ElementoRecurso> elementoRecursoList = new ArrayList<ElementoRecurso>();
			for (RecursoJson recurso : recursoJsonList) {
				recursoJson.setId_evento(recurso.getId_evento());
				recursoJson.setFolio(recurso.getFolio());
				recursoJson.setId_institucion(recurso.getId_institucion());
				recursoJson.setNombre_institucion(recurso.getNombre_institucion());
				recursoJson.setId_zona_patrullaje(recurso.getId_zona_patrullaje());

				recursoJson.setNombre_grupo(recurso.getNombre_grupo());
				recursoJson.setId_recurso(recurso.getId_recurso());
				recursoJson.setNombre_recurso(recurso.getNombre_recurso());
				recursoJson.setId_recurso_asignado(recurso.getId_recurso_asignado());
				recursoJson.setId_tipo_movimiento(recurso.getId_tipo_movimiento());
				recursoJson.setDescripcion(recurso.getDescripcion());

				recursoJson.setIcono(recurso.getIcono());
				recursoJson.setId_tipo_recurso(recurso.getId_tipo_recurso());
				recursoJson.setNombre_tipo_recurso(recurso.getNombre_tipo_recurso());

				//////////// NUEVO SECTORES///////////////////////
				ElementoRecurso elementoRecurso = new ElementoRecurso();
				elementoRecurso.setId_elemento(recurso.getId_elemento());
				elementoRecurso.setNombre_elemento(recurso.getNombre_elemento());
				elementoRecurso.setApellido_p(recurso.getApellido_p());
				elementoRecurso.setApellido_m(recurso.getApellido_m());
				elementoRecursoList.add(elementoRecurso);
			}

			resp.setRecurso(recursoJson);
			json = gson.toJson(resp);

		} catch (ExceptionRecursosAsignados | IOException e) {
			throw new ExceptionRecursosAsignados(e);
		}
		return Mono.just(json);
	}

	@Override
	public Mono<String> descripcionUnidadEnEvento(InformacionIncidente descripcionevento) {

		String json = null;
		RespDetalleUnidad resp = new RespDetalleUnidad();
		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(despacho);
			parametrosDataDTO.setNombreStoreProcedure(detalle_recurso_evento);
			parametrosDataDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "int", descripcionevento.getUuid()));

			if (descripcionevento.getIdEvento() != null) {
				listaParametros.add(getParametro("id_evento", "int", descripcionevento.getIdEvento()));
			}
			if (descripcionevento.getIdRecurso() != null) {
				listaParametros.add(getParametro("id_recurso", "int", descripcionevento.getIdRecurso()));
			}

			parametrosDataDTO.setParam(listaParametros);

			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
			ObjectMapper objectMapper = new ObjectMapper();
			Gson gson = new GsonBuilder().serializeNulls().create();

			JsonParser parser = new JsonParser();
			JsonElement jsonTree = parser.parse(json);
			JsonObject jsonObject = jsonTree.getAsJsonObject();
			JsonElement jsonElement = jsonObject.get("Recurso");
			List<RecursoJson> recursoJsonList = objectMapper.readValue(gson.toJson(jsonElement),
					new TypeReference<List<RecursoJson>>() {
					});
			RecursoJson recursoJson = new RecursoJson();

			//////////////// NUEVO SECTORIZACION
			JsonParser parser2 = new JsonParser();
			JsonElement jsonTree2 = parser2.parse(json);
			JsonObject jsonObject2 = jsonTree2.getAsJsonObject();
			JsonElement jsonElement2 = jsonObject2.get("Sector");
			List<SectorJson> sectorJsonList = objectMapper.readValue(gson.toJson(jsonElement2),
					new TypeReference<List<SectorJson>>() {
					});

			String listZp = "";
			String listCuadrantes = "";
			String listSectores = "";
			for (SectorJson sector : sectorJsonList) {

				listZp += sector.getZps() + ",";
				listCuadrantes += sector.getCuadrante() + ",";
				listSectores += sector.getSector() + ",";
			}
			// SE QUITA LA ULTIMA COMA QUE SE PONE EN EL STRING
			if (listZp.length() > 0) {
				listZp = listZp.substring(0, listZp.length() - 1);
			} else {
				listZp = null;
			}
			recursoJson.setList_zp(listZp);

			// SE QUITA LA ULTIMA COMA QUE SE PONE EN EL STRING
			if (listCuadrantes.length() > 0) {
				listCuadrantes = listCuadrantes.substring(0, listCuadrantes.length() - 1);
			} else {
				listCuadrantes = null;
			}

			recursoJson.setList_cuadrantes(listCuadrantes);
			// SE QUITA LA ULTIMA COMA QUE SE PONE EN EL STRING
			if (listSectores.length() > 0) {
				listSectores = listSectores.substring(0, listSectores.length() - 1);
			} else {
				listSectores = null;
			}
			recursoJson.setList_sectores(listSectores);

			List<ElementoRecurso> elementoRecursoList = new ArrayList<ElementoRecurso>();
			for (RecursoJson recurso : recursoJsonList) {
				recursoJson.setId_evento(recurso.getId_evento());
				recursoJson.setFolio(recurso.getFolio());
				recursoJson.setId_institucion(recurso.getId_institucion());
				recursoJson.setNombre_institucion(recurso.getNombre_institucion());
				recursoJson.setId_zona_patrullaje(recurso.getId_zona_patrullaje());

				recursoJson.setNombre_grupo(recurso.getNombre_grupo());
				recursoJson.setId_recurso(recurso.getId_recurso());
				recursoJson.setNombre_recurso(recurso.getNombre_recurso());
				recursoJson.setId_recurso_asignado(recurso.getId_recurso_asignado());
				recursoJson.setId_tipo_movimiento(recurso.getId_tipo_movimiento());
				recursoJson.setDescripcion(recurso.getDescripcion());
				//////////// NUEVO SECTORES///////////////////////

				recursoJson.setIcono(recurso.getIcono());
				recursoJson.setId_tipo_recurso(recurso.getId_tipo_recurso());
				recursoJson.setNombre_tipo_recurso(recurso.getNombre_tipo_recurso());

				ElementoRecurso elementoRecurso = new ElementoRecurso();
				elementoRecurso.setId_elemento(recurso.getId_elemento());
				elementoRecurso.setNombre_elemento(recurso.getNombre_elemento());
				elementoRecurso.setApellido_p(recurso.getApellido_p());
				elementoRecurso.setApellido_m(recurso.getApellido_m());
				elementoRecursoList.add(elementoRecurso);
			}

			resp.setRecurso(recursoJson);
			json = gson.toJson(resp);

		} catch (ExceptionRecursosAsignados | IOException e) {
			throw new ExceptionRecursosAsignados(e);
		}
		return Mono.just(json);
	}

	@Override
	public Mono<String> descripcionEstatusRecurso(RecursoEstatus recursoEstatus) {
		String json = null;
		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(despacho);
			parametrosDataDTO.setNombreStoreProcedure(cat_tipo_movimiento_recurso_detalle);
			parametrosDataDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros
					.add(getParametro("id_estatus_recurso", String.valueOf(recursoEstatus.getIdEstatusRecurso())));
			parametrosDataDTO.setParam(listaParametros);
			String jsonInfo = clienteWeb.getRequestDataQ(parametrosDataDTO);

			Gson gson = new Gson();
			ObjectMapper objectMapper = new ObjectMapper();
			JsonParser parser = new JsonParser();
			JsonElement jsonTree = parser.parse(jsonInfo);
			JsonObject jsonObject = jsonTree.getAsJsonObject();
			JsonElement jsonElement = jsonObject.get("items");
			List<RecursoEstatusJSON> recursoJsonList = objectMapper.readValue(gson.toJson(jsonElement),
					new TypeReference<List<RecursoEstatusJSON>>() {
					});
			List<RecursoEstatus> recursoEstatusList = new ArrayList<RecursoEstatus>();
			for (RecursoEstatusJSON recurso : recursoJsonList) {
				RecursoEstatus recursoEstatusNuevo = new RecursoEstatus();
				recursoEstatusNuevo.setIdEstatusRecurso(recurso.getId_tipo_movimiento_det());
				recursoEstatusNuevo.setIdEstatus(recurso.getId_tipo_movimiento());
				recursoEstatusNuevo.setDescripcion(recurso.getDescripcion());
				recursoEstatusNuevo.setCodigoColor(recurso.getCodigo_color());
				recursoEstatusList.add(recursoEstatusNuevo);
			}
			Response response = new Response();
			response.setItems(recursoEstatusList);
			json = gson.toJson(response);
		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");
		}
		return Mono.just(json);
	}

	@Override
	public Mono<String> enviaMensajeWS(String mensaje, ResponseMovimientosRecursoDto resp) {

		String json = null;
		logger.info(mensaje);

		try {

			Gson gs = new Gson();
			MensajeWs mensajeWebSocket = gs.fromJson(mensaje, MensajeWs.class);

			if (resp != null) {
				Mensaje m = mensajeWebSocket.getMensaje();
				m.setIdTipoMovimiento(Integer.parseInt(resp.getULTIMO_ESTATUS()));
				m.setIdRecursoAsignado(Integer.parseInt(resp.getID_RECURSO_ASG()));

				mensajeWebSocket.setMensaje(m);
			}

			logger.info("################## MENSAJE A ENVIAR############ ");
			logger.info(gs.toJson(mensajeWebSocket));

			json = this.clienteWeb.enviaMensajeWS(mensajeWebSocket);

			logger.info("########### RESPUESTA WS############");
			logger.info(json);

		} catch (Exception e) {
			e.printStackTrace();
		}

		if (json == null)
			return null;

		return Mono.just(json);

	}

	@Override
	public Mono<String> insertaLogTemporales(String idUsuario, String request, String response, String uuidOrigen,
			String idTipoLog, String url) {
		String json = null;

		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete("integracion");
			parametrosDataDTO.setNombreStoreProcedure("cad_log");
			parametrosDataDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("id_tipo_log", idTipoLog));
			if (idUsuario != null)
				listaParametros.add(getParametro("id_usuario", idUsuario));
			if (uuidOrigen != null)
				listaParametros.add(getParametro("uuid_origen", uuidOrigen));
			if (request != null)
				listaParametros.add(getParametro("request", request));
			if (response != null)
				listaParametros.add(getParametro("response", response));
			if (url != null)
				listaParametros.add(getParametro("url", url));

			parametrosDataDTO.setParam(listaParametros);

			json = clienteWeb.getRequestDataCQ(parametrosDataDTO);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return Mono.just(json);
	}

	

	public Mono<ResponseEntity<String>> test(InformacionIncidente params ){
		
		try {

			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete("test");
			parametrosDataDTO.setNombreStoreProcedure("test_5006");
			parametrosDataDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();

			if(params.getIdEvento()!=null)
			listaParametros.add(getParametro("banderaeeror", 1+"")); 

			if(params.getUuid()==null)
			listaParametros.add(getParametro("bandera200", "FALSE")); 
			if(params.getUuid()!=null)
			listaParametros.add(getParametro("bandera200", "TRUE")); 

			parametrosDataDTO.setParam(listaParametros); 
			
			// SOLO RESPUESTA 
			//String json =this.clienteWeb.getResponseORDS(this.clienteWeb.getRequestDataORDSCQ(parametrosDataDTO)); 
	    	//	System.out.println(json);
			 
			
			//obtiene response entity en base a la respuesta original y si codigo de error
			 Mono<ResponseEntity<String>> responseFinal = this.clienteWeb.getResponseEntity(this.clienteWeb.getRequestDataORDSCQ(parametrosDataDTO));
			  

		 	return  (responseFinal);
		}
		catch (Exception e) {
			e.printStackTrace();
			
			return null;
			
		}
		
		
		
		
		
		
	}
	

	public  ResponseEntity<String> confirmaMovimiento(FormConfirmaMovimientoRecDTO params ){
		
		try {
			System.out.println("CONFIRMAR MOVIMIENTO");

			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(despacho);
			parametrosDataDTO.setNombreStoreProcedure("confirma_movimiento_recurso");
			parametrosDataDTO.setNombreMs(nombreMS);
			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
	 
			listaParametros.add(getParametro("confirma_recurso", params.getConfirmaRecurso())); 
	  
			listaParametros.add(getParametro("id_recurso_asignado", params.getIdRecursoAsignado())); 

			parametrosDataDTO.setParam(listaParametros); 
						
			Mono<ResponseEntity<String>> responseFinal = this.clienteWeb.getResponseEntity(this.clienteWeb.getRequestDataORDSCQ(parametrosDataDTO));
		    return responseFinal.block();
		}catch(Exception e) {
			e.printStackTrace();
			return null;
			
		}
		
	}
	
	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;

	}

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;

	}

}
