package com.promad.recursoasignado.service;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ItemsCatalogoCierreDTO;
import com.promad.recursoasignado.dto.ItemsDetenidoLesionadoDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.RespItemsDto;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoDTO;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoEventoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosRetiroEventoServiceImpl implements RecursosAsignadosRetiroEventoService {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosRetiroEventoServiceImpl.class);

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${llegadarecasignado.paquete}")
	private String nombrePaqueteLlegadaRec;

	@Value("${retirorecasignado.paquete}")
	private String nombrePaqueteRetiroRec;
	@Value("${retirorecasignado.store.retirorecasignado}")
	private String nombreStoreProcedureRetiroRecAsignado;

	@Value("${retiroinstitucion.paquete}")
	private String nombrePaqueteRetiroInstitucion;
	@Value("${retiroinstitucion.store.retiroinstitucion}")
	private String nombreStoreProcedureRetiroInstitucion;

	@Value("${quitadetenidoslesionados.paquete}")
	private String nombrePaqueteQuitaDetenidosLesionados;
	@Value("${quitadetenidoslesionados.store.quitadetenidoslesionados}")
	private String nombreStoreProcedureQuitaDetenidosLesionados;

	@Value("${agregalesionados.paquete}")
	private String nombrePaqueteAddLesionados;
	@Value("${agregalesionados.store.agregalesionados}")
	private String nombreStoreProcedureAddLesionados;

	@Value("${agregadetenidos.paquete}")
	private String nombrePaqueteAddDetenidos;
	@Value("${agregadetenidos.store.agregadetenidos}")
	private String nombreStoreProcedureAddDetenidos;

	@Value("${agregamuertos.paquete}")
	private String nombrePaqueteAddMuertos;
	@Value("${agregamuertos.store.agregamuertos}")
	private String nombreStoreProcedureAddMuertos;

	@Value("${agregadetalledetenidolesionado.paquete}")
	private String nombrePaqueteAddDetenidosLesionadosDetalle;
	@Value("${agregadetalledetenidolesionado.store.agregadetalledetenidolesionado}")
	private String nombreStoreProcedureAddDetenidosLesionadosDetalle;

	@Value("${agregadetallemuerto.paquete}")
	private String nombrePaqueteAddMuertoDetalle;
	@Value("${agregadetallemuerto.store.agregadetallemuerto}")
	private String nombreStoreProcedureAddMuertoDetalle;

	@Value("${quitadetenidoslesionadosdetalle.paquete}")
	private String nombrePaqueteDeleteDetenidosLesionadosDetalle;
	@Value("${quitadetenidoslesionadosdetalle.store.quitadetenidoslesionadosdetalle}")
	private String nombreStoreProcedureDeleteDetenidosLesionadosDetalle;

	@Value("${cattiposrazonamiento.paquete}")
	private String nombrePaqueteCatRazonamientos;
	@Value("${cattiposrazonamiento.store.gettiposrazonamiento}")
	private String nombreStoreProcedureCatRazonamientos;

	@Value("${cat.store.getatencionlesionado}")
	private String nombreStoreProcedureCatAtencionLesionado;

	@Value("${cat.store.getlesionado}")
	private String nombreStoreProcedureCatLesionado;

	@Value("${cat.store.getpaciente}")
	private String nombreStoreProcedureCatPaciente;

	@Value("${cat.store.getinvolucrado}")
	private String nombreStoreProcedureCatInvolucrado;

	@Value("${listalesionadosrecurso.paquete}")
	private String nombrePaqueteConsultaLesionadosRecurso;
	@Value("${listalesionadosrecurso.store.listalesionadosrecurso}")
	private String nombreStoreProcedureConsultaLesionadosRecurso;

	@Value("${listamuertosrecurso.paquete}")
	private String nombrePaqueteConsultaMuertosRecurso;
	@Value("${listamuertosrecurso.store.listamuertosrecurso}")
	private String nombreStoreProcedureConsultaMuertosRecurso;

	@Value("${listadetenidosrecurso.paquete}")
	private String nombrePaqueteConsultaDetenidosRecurso;
	@Value("${listadetenidosrecurso.store.listadetenidosrecurso}")
	private String nombreStoreProcedureConsultaDetenidosRecurso;

	@Value("${nombre.store.procedure.cat_rol_persona_inv}")
	private String cat_rol_persona_inv;

	@Value("${nombre.store.procedure.cat_estatus_detenido_lesionado}")
	private String cat_estatus_detenido_lesionado;

	@Value("${nombre.paquete.despacho}")
	private String despacho;
	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;

	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> saveDetenidosDetalle(FormInsertDetalleLesionadoDetenido parametrosDataDto) {

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteAddDetenidosLesionadosDetalle);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureAddDetenidosLesionadosDetalle);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			
			if (parametrosDataDto.getCreadoPor() != null)
				listParametro.add(getParametro("creado_por", parametrosDataDto.getCreadoPor()));
			
			if (parametrosDataDto.getIdDetenidoOrigen() != null)
				listParametro.add(getParametro("id_detenido_origen", parametrosDataDto.getIdDetenidoOrigen()));

			if (parametrosDataDto.getNombrePersona() != null)
				listParametro.add(getParametro("nombre", parametrosDataDto.getNombrePersona()));

			if (parametrosDataDto.getSexo() != null)
				listParametro.add(getParametro("sexo", parametrosDataDto.getSexo()));

			if (parametrosDataDto.getIdInstitucionDestino() != null)
				listParametro.add(getParametro("id_institucion_destino", parametrosDataDto.getIdInstitucionDestino()));

			if (parametrosDataDto.getEdad() != null)
				listParametro.add(getParametro("edad", parametrosDataDto.getEdad()));

			if (parametrosDataDto.getDomicilio() != null)
				listParametro.add(getParametro("domicilio", parametrosDataDto.getDomicilio()));

			/* nuevo razonamiento */

			if (parametrosDataDto.getIdTipoInvolucrado() != null)
				listParametro.add(getParametro("id_rol_persona_inv", parametrosDataDto.getIdTipoInvolucrado()));

			if (parametrosDataDto.getIdEvento() != null)
				listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));

			if (parametrosDataDto.getIdRecurso() != null)
				listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));

			if (parametrosDataDto.getUuidOrigen() != null) {
				listParametro.add(getParametro("uuid_origen", parametrosDataDto.getUuidOrigen()));
			} else {
				listParametro.add(getParametro("uuid_origen", parametrosDataDto.getUuid()));
			}


			if (parametrosDataDto.getIdpersonaorigenentrada() != null)
			listParametro.add(getParametro("idpersonaorigenentrada",parametrosDataDto.getIdpersonaorigenentrada()));
			
			if (parametrosDataDto.getIdDetenidoLesionadoOrigen() != null)
				listParametro.add(
						getParametro("id_dete_lesi_inst_origen", parametrosDataDto.getIdDetenidoLesionadoOrigen()));

			parametrosData.setParam(listParametro);
			
			logger.info("LO QUE MANDA DETENIDOS"+ new Gson().toJson(parametrosData));
			
			json = clienteWeb.getRequestDataCQ(parametrosData);
			
			logger.info("LO QUE RECIBE DETENIDOS"+json);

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
	public Mono<String> saveLesionadosDetalle(FormInsertDetalleLesionadoDetenido parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteAddDetenidosLesionadosDetalle);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureAddLesionados);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			
			if (parametrosDataDto.getIdLesionadoOrigen() != null)
				listParametro.add(getParametro("id_lesionado_origen", parametrosDataDto.getIdLesionadoOrigen()));
			
			if (parametrosDataDto.getCreadoPor() != null)
				listParametro.add(getParametro("creado_por", parametrosDataDto.getCreadoPor()));

			if (parametrosDataDto.getNombrePersona() != null)
				listParametro.add(getParametro("nombre", parametrosDataDto.getNombrePersona()));

			if (parametrosDataDto.getSexo() != null)
				listParametro.add(getParametro("sexo", parametrosDataDto.getSexo()));

			if (parametrosDataDto.getIdInstitucionDestino() != null)
				listParametro.add(getParametro("id_institucion_destino", parametrosDataDto.getIdInstitucionDestino()));

			if (parametrosDataDto.getEdad() != null)
				listParametro.add(getParametro("edad", parametrosDataDto.getEdad()));

			if (parametrosDataDto.getIdTipoLesionado() != null)
				listParametro.add(getParametro("id_tipo_lesionado", parametrosDataDto.getIdTipoLesionado()));

			if (parametrosDataDto.getTipo() != null)
				listParametro.add(getParametro("tipo", parametrosDataDto.getTipo()));

			if (parametrosDataDto.getIdEstatusLesionado() != null)
				listParametro.add(getParametro("id_estatus_lesionado", "" + parametrosDataDto.getIdEstatusLesionado()));

			if (parametrosDataDto.getIdTipoAtencion() != null)
				listParametro.add(getParametro("id_tipo_atencion", parametrosDataDto.getIdTipoAtencion()));

			if (parametrosDataDto.getDomicilio() != null)
				listParametro.add(getParametro("domicilio", parametrosDataDto.getDomicilio()));

			/* nuevos razonamiento */

			if (parametrosDataDto.getIdTipoInvolucrado() != null)
				listParametro.add(getParametro("id_rol_persona_inv", parametrosDataDto.getIdTipoInvolucrado()));

			if (parametrosDataDto.getIdEvento() != null)
				listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));

			if (parametrosDataDto.getIdRecurso() != null)
				listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));

			if (parametrosDataDto.getUuidOrigen() != null) {
				listParametro.add(getParametro("uuid_origen", parametrosDataDto.getUuidOrigen()));
			} else {
				listParametro.add(getParametro("uuid_origen", parametrosDataDto.getUuid()));
			}

			if (parametrosDataDto.getIdDetenidoLesionadoOrigen() != null)
				listParametro.add(
						getParametro("id_dete_lesi_inst_origen", parametrosDataDto.getIdDetenidoLesionadoOrigen()));

			
			if (parametrosDataDto.getDerechohabiente() != null)
				listParametro.add(getParametro("DERECHOHABIENTE", parametrosDataDto.getDerechohabiente().toString().toUpperCase()));
			if (parametrosDataDto.getNombreInstitucion() != null)
				listParametro.add(getParametro("INSTITUCION", parametrosDataDto.getNombreInstitucion()));

			

			if (parametrosDataDto.getIdpersonaorigenentrada() != null)
			listParametro.add(getParametro("idpersonaorigenentrada",parametrosDataDto.getIdpersonaorigenentrada()));
			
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
	public Mono<String> saveMuertosDetalle(FormInsertDetalleMuerto parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteAddMuertoDetalle);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureAddMuertoDetalle);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));

			if (parametrosDataDto.getCreadoPor() != null)
				listParametro.add(getParametro("creado_por", parametrosDataDto.getCreadoPor()));

			if (parametrosDataDto.getSexo() != null)
				listParametro.add(getParametro("sexo", parametrosDataDto.getSexo()));

			if (parametrosDataDto.getNombrePersona() != null)// TODO SE AGREGA ESTE CAMPO YA QUE AUN FALTABA GUARDARSE
																// EN BASE, DESDE FRONT SI ESTA MANDANDO
				listParametro.add(getParametro("nombre", parametrosDataDto.getNombrePersona()));

			if (parametrosDataDto.getQuienIdentificaNombre() != null)
				listParametro.add(getParametro("quien", parametrosDataDto.getQuienIdentificaNombre()));

			if (parametrosDataDto.getEdad() != null)
				listParametro.add(getParametro("edad", parametrosDataDto.getEdad()));

			if (parametrosDataDto.getEstatura() != null)
				listParametro.add(getParametro("estatura", parametrosDataDto.getEstatura()));

			if (parametrosDataDto.getPosicionCadaver() != null)
				listParametro.add(getParametro("posicion_cadaver", parametrosDataDto.getPosicionCadaver()));

			if (parametrosDataDto.getEscenaCrimenAlterada() != null)
				listParametro.add(getParametro("escena_crimen", parametrosDataDto.getEscenaCrimenAlterada()));

			if (parametrosDataDto.getIndiciosContaminadosMovidos() != null)
				listParametro
						.add(getParametro("indicios_contaminados", parametrosDataDto.getIndiciosContaminadosMovidos()));

			/* nuevo razonamiento */

			if (parametrosDataDto.getIdTipoInvolucrado() != null)
				listParametro.add(getParametro("id_rol_persona_inv", "" + parametrosDataDto.getIdTipoInvolucrado()));

			if (parametrosDataDto.getIdEvento() != null)
				listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));

			if (parametrosDataDto.getIdRecurso() != null)
				listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));

			if (parametrosDataDto.getDomicilio() != null)
				listParametro.add(getParametro("domicilio", parametrosDataDto.getDomicilio()));

			if (parametrosDataDto.getUuidOrigen() != null) {
				listParametro.add(getParametro("uuid_origen", parametrosDataDto.getUuidOrigen()));
			} else {
				listParametro.add(getParametro("uuid_origen", parametrosDataDto.getUuid()));
			}

			if (parametrosDataDto.getIdDetenidoLesionadoOrigen() != null)
				listParametro.add(
						getParametro("id_dete_lesi_inst_origen", parametrosDataDto.getIdDetenidoLesionadoOrigen()));

			parametrosData.setParam(listParametro);

			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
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
	public Mono<String> sumaLesionadosEvento(FormInsertLesionadosEvento parametrosDataDto) {

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteAddLesionados);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureAddLesionados);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			listParametro.add(getParametro("uuid", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("cantidad", parametrosDataDto.getCantidadLesionados()));
			listParametro.add(getParametro("creado_por", parametrosDataDto.getCreadoPor()));

			listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));
			listParametro.add(getParametro("fecha_hora", simpleDateFormat.format((new Date()))));

			parametrosData.setParam(listParametro);

			logger.info(new Gson().toJson(parametrosData));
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
	public Mono<String> sumaMuertosEvento(FormInsertMuertosEvento parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteAddMuertos);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureAddMuertos);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("cantidad", parametrosDataDto.getCantidadMuertos()));
			listParametro.add(getParametro("creado_por", parametrosDataDto.getCreadoPor()));
			listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));

			listParametro.add(getParametro("fecha_hora", simpleDateFormat.format((new Date()))));

			parametrosData.setParam(listParametro);

			logger.info(new Gson().toJson(parametrosData));
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {
			e.printStackTrace();
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");
		}
		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	@Override
	public Mono<String> sumaDetenidosEvento(FormInsertDetenidosEvento parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteAddDetenidos);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureAddDetenidos);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();

			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("cantidad", parametrosDataDto.getCantidadDetenidos()));
			listParametro.add(getParametro("creado_por", parametrosDataDto.getCreadoPor()));
			listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));

			listParametro.add(getParametro("fecha_hora", simpleDateFormat.format((new Date()))));

			parametrosData.setParam(listParametro);

			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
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
	public Mono<String> quitaLesionadosEvento(FormQuitaLesionadosEvento parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteQuitaDetenidosLesionados);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureAddLesionados);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("DELETE");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));

			listParametro.add(getParametro("id_lesionado", parametrosDataDto.getIdLesionado()));
			listParametro.add(getParametro("modificado_por", parametrosDataDto.getModificadoPor()));

			listParametro.add(getParametro("fecha_hora", simpleDateFormat.format((new Date()))));

			parametrosData.setParam(listParametro);

			logger.info(new Gson().toJson(parametrosData));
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
	public Mono<String> quitaMuertosEvento(FormQuitaMuertosEvent parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteAddMuertos);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureAddMuertos);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("DELETE");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));

			listParametro.add(getParametro("id_muerto", parametrosDataDto.getIdMuerto()));
			listParametro.add(getParametro("modificado_por", parametrosDataDto.getModificadoPor()));

			listParametro.add(getParametro("fecha_hora", simpleDateFormat.format((new Date()))));

			parametrosData.setParam(listParametro);

			logger.info(new Gson().toJson(parametrosData));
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
	public Mono<String> quitaDetenidosEvento(FormQuitaDetenidosEvento parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteQuitaDetenidosLesionados);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureQuitaDetenidosLesionados);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("DELETE");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_detenido", parametrosDataDto.getIdDetenido()));
			listParametro.add(getParametro("modificado_por", parametrosDataDto.getModificadoPor()));
			listParametro.add(getParametro("fecha_hora", simpleDateFormat.format((new Date()))));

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
	public Mono<String> deleteLesionadosDetenidosDetalle(FormQuitaDetalleLesionadoDetenido parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteDeleteDetenidosLesionadosDetalle);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureDeleteDetenidosLesionadosDetalle);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("DELETE");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("ID_PERSONA", parametrosDataDto.getIdRegistro()));
			listParametro.add(getParametro("MODIFICADO_POR", parametrosDataDto.getModificadoPor()));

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
	public Mono<String> razonamientoRecurso(FormInsertRazonamientoRecurso parametrosDataDto) {

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteRetiroRec);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureRetiroRecAsignado);
			parametrosData.setNombreMs(nombreMS);
			parametrosData.setTipo("POST");

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_tipo_cierre", parametrosDataDto.getIdTipoCierre()));
			listParametro.add(getParametro("nota_cierre", parametrosDataDto.getObservaciones()));
			listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));
			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));
			listParametro.add(getParametro("modificado_por", parametrosDataDto.getModificadoPor()));
			if (parametrosDataDto.getGuidItop() != null)
				listParametro.add(getParametro("guid_itop", parametrosDataDto.getGuidItop()));
			if(parametrosDataDto.getFechaInicio() != null) {
				listParametro.add(getParametro("fecha_inicio_movimiento", parametrosDataDto.getFechaInicio()));	
			}
			listParametro.add(
					getParametro("uuid_origen", parametrosDataDto.getUuidOrigen() == null ? parametrosDataDto.getUuid()
							: parametrosDataDto.getUuidOrigen()));

			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataCQBody(parametrosData);

		} catch (Exception e) {

			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", "004");

		}

		if (json == null) {
			return null;
		} else {

			return Mono.just(json);
		} // fin del if (json)

	}

	@Override
	public Mono<String> getListaLesionados(FormGetListaDetenidosLesionadosRecurso parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteConsultaLesionadosRecurso);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureConsultaLesionadosRecurso);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));
			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));

			listParametro.add(getParametro("id_estatus_lesionado", parametrosDataDto.getTipo()));
			parametrosData.setParam(listParametro);

			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
			json = clienteWeb.getRequestDataQ(parametrosData);

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");
		}

		if (json == null) {
			return null;
		} else {

			RespItemsDto resp = new Gson().fromJson(json, RespItemsDto.class);

			if (resp.getCantidad() != null) {

				if (resp.getCantidad() == 0) {
					resp.setItems(new ArrayList<>());
					return Mono.just(new Gson().toJson(resp));
				} else {
					return Mono.just(json);
				}

			} else {
				return Mono.just(json);
			}

		}

	}

	@Override
	public Mono<String> getListaMuertos(FormGetListaDetenidosLesionadosRecurso parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteConsultaMuertosRecurso);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureConsultaMuertosRecurso);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));
			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));
			parametrosData.setParam(listParametro);

			Gson gson = new Gson();
			logger.info(gson.toJson(parametrosData));
			json = clienteWeb.getRequestDataQ(parametrosData);

			logger.info(gson.toJson(json));

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");
		}

		if (json == null) {
			return null;
		} else {

			RespItemsDto resp = new Gson().fromJson(json, RespItemsDto.class);

			if (resp.getCantidad() != null) {

				if (resp.getCantidad() == 0) {
					resp.setItems(new ArrayList<>());
					return Mono.just(new Gson().toJson(resp));
				} else {
					return Mono.just(json);
				}

			} else {
				return Mono.just(json);
			}
		}

	}

	@Override
	public Mono<String> getListaDetenidos(FormGetListaDetenidosLesionadosRecurso parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteConsultaDetenidosRecurso);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureConsultaDetenidosRecurso);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_evento", parametrosDataDto.getIdEvento()));
			listParametro.add(getParametro("id_recurso", parametrosDataDto.getIdRecurso()));
			parametrosData.setParam(listParametro);

			json = clienteWeb.getRequestDataQ(parametrosData);

			logger.info(json);

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_Q", "004");
		}

		if (json == null) {
			return null;
		} else {
			RespItemsDto resp = new Gson().fromJson(json, RespItemsDto.class);

			if (resp.getCantidad() != null) {

				if (resp.getCantidad() == 0) {
					resp.setItems(new ArrayList<>());
					return Mono.just(new Gson().toJson(resp));
				} else {
					return Mono.just(json);
				}

			} else {
				return Mono.just(json);
			}
		}

	}

	@Override
	public Mono<String> getListaDetenidosLesionadosDeTodosRecursos(
			FormGetListaDetenidosLesionadosTodos parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteRetiroInstitucion);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureRetiroInstitucion);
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
	public Mono<String> getCatTiposRazonamiento(FormGetCatTiposRazonamiento parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteCatRazonamientos);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureCatRazonamientos);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("UUID", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("tipo", parametrosDataDto.getTipoCierre()));
			listParametro.add(getParametro("id_institucion", parametrosDataDto.getIdInstitucion()));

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
	public Mono<String> getCatTiposAtencion(FormGetCatTiposRazonamiento parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteCatRazonamientos);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureCatAtencionLesionado);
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
	public Mono<String> getCatTiposPaciente(FormGetCatTiposRazonamiento parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteCatRazonamientos);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureCatPaciente);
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
	public Mono<String> getCatTiposLesionado(FormGetCatTiposRazonamiento parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteCatRazonamientos);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureCatLesionado);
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
	public Mono<String> getCatTiposInvolucrado(FormGetCatTiposRazonamiento parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteCatRazonamientos);
			parametrosData.setNombreStoreProcedure(nombreStoreProcedureCatInvolucrado);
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
	public Mono<String> getCatRolPersona(FormGetCatTiposRazonamiento parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteCatRazonamientos);
			parametrosData.setNombreStoreProcedure(cat_rol_persona_inv);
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
	public Mono<String> getCatEstatusDetenidoLesionado(FormGetCatTiposRazonamiento parametrosDataDto) {

		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(nombrePaqueteCatRazonamientos);
			parametrosData.setNombreStoreProcedure(cat_estatus_detenido_lesionado);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_estatus_tipo", parametrosDataDto.getIdEstatusTipo()));
			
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
	public Mono<String> test(aaaForm parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		String json = null;

		Gson gson = new Gson();

		logger.info(gson.toJson(parametrosDataDto));
		
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete("test");
			parametrosData.setNombreStoreProcedure("cadena");
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>(); 

			if (parametrosDataDto.getCadena()!= null)
				listParametro.add(getParametro("cadena", parametrosDataDto.getCadena()));
		    if (parametrosDataDto.getCadena()!= null)
				listParametro.add(getParametro("cadena1", parametrosDataDto.getCadena()));
			if (parametrosDataDto.getCadena()!= null)
				listParametro.add(getParametro("cadena2", parametrosDataDto.getCadena()));
 
			parametrosData.setParam(listParametro);

			logger.info(gson.toJson(parametrosData));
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

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;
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

}
