package com.promad.recursoasignado.service;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.EventoDto;
import com.promad.recursoasignado.dto.EventoLlamadaRondaControllerDTO;
import com.promad.recursoasignado.dto.FormClaveOperativaDTO;
import com.promad.recursoasignado.dto.FormColoniasDTO;
import com.promad.recursoasignado.dto.FormInstitucionesDTO;
import com.promad.recursoasignado.dto.FormMunicipiosDTO;
import com.promad.recursoasignado.dto.FormSaveEvento;
import com.promad.recursoasignado.dto.FormUuidDTO;
import com.promad.recursoasignado.dto.InformacionIncidente;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.RespDetalleUnidad;
import com.promad.recursoasignado.dto.ResponseListaInstitucionesRondaDto;
import com.promad.recursoasignado.dto.ResponseLlamadaRondaEventoDto;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.RespuestaLlamadaDeRondaDTO;
import com.promad.recursoasignado.dto.SigaDataDto;
import com.promad.recursoasignado.dto.SigaZpsDto;
import com.promad.recursoasignado.dto.ZonaPatrullajeDto;
import com.promad.recursoasignado.dto.eventoronda.EventoPantallaRondaDTO;
import com.promad.recursoasignado.dto.eventoronda.InstitucionAsignad;
import com.promad.recursoasignado.dto.eventoronda.ZonaPatrullaje;
import com.promad.recursoasignado.dto.ws.MensajeLlamadaRondaMR;
import com.promad.recursoasignado.dto.ws.MensajeLlamadaRondaRA;
import com.promad.recursoasignado.dto.ws.MensajeSaveEventoceoWs;
import com.promad.recursoasignado.dto.ws.MensajeWsLlamadaRondaMR;
import com.promad.recursoasignado.dto.ws.MensajeWsLlamadaRondaRA;
import com.promad.recursoasignado.exception.LlamadaRondaException;
import com.promad.recursoasignado.pantalla.Evento;
import com.promad.recursoasignado.pantalla.GuardaEventoPantallaDTO;
import com.promad.recursoasignado.utils.BitacoraService;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class LlamadaRondaServiceImpl implements ILlamadaRondaService {

	private Logger logger = LoggerFactory.getLogger(LlamadaRondaServiceImpl.class);

	@Value("${nombre.paquete.catalogo}")
	private String catalogo;

	@Value("${nombre.paquete.despacho}")
	private String despacho;

	@Value("${nombre.paquete.telefonista}")
	private String telefonista;

	@Value("${nombre.store.procedure.cat_motivo}")
	private String cat_motivo;

	@Value("${nombre.store.procedure.motivo_institucion}")
	private String motivo_institucion;

	@Value("${nombre.store.procedure.cat_estado}")
	private String cat_estado;

	@Value("${nombre.store.procedure.estado_municipio}")
	private String estado_municipio;

	@Value("${nombre.store.procedure.municipio_colonia}")
	private String municipio_colonia;

	@Value("${nombre.store.procedure.usuario_institucion}")
	private String usuario_institucion;

	@Value("${nombre.store.procedure.cat_motivo_cveoperativa}")
	private String cat_motivo_cveoperativa;

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.store.procedure.agrega_evento}")
	private String agrega_evento;
	@Value("${nombre.store.procedure.mov_atendiendo_evento}")
	private String mov_atendiendo_evento;
	@Value("${nombre.store.procedure.recurso_por_despachador}")
	private String recurso_por_despachador;

	@Value("${nombre.store.procedure.recursos_ronda}")
	private String recursos_ronda;

	@Autowired
	ClienteWeb clienteWeb;

	@Autowired
	BitacoraService bitacora;
	
	@Autowired
	RecursosAsignadosService recursoAsignadoService;

	@Override
	public Mono<String> obtenerCatalogoMotivosRonda(FormUuidDTO form) {
		String json = null;

		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(catalogo);
			parametrosDataDTO.setNombreStoreProcedure(cat_motivo);
			parametrosDataDTO.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "int", form.getUuid()));
			parametrosDataDTO.setParam(listaParametros);
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);

		} catch (Exception e) {
			throw new LlamadaRondaException();
		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}

	}

	@Override
	public Mono<String> obtenerCatalogoEstados(FormUuidDTO form) {
		String json = null;

		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(catalogo);
			parametrosDataDTO.setNombreStoreProcedure(cat_estado);
			parametrosDataDTO.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "int", form.getUuid()));

			parametrosDataDTO.setParam(listaParametros);
			logger.info(new Gson().toJson(parametrosDataDTO));
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
		} catch (Exception e) {
			throw new LlamadaRondaException();
		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> obtenerCatalogoMunicipios(FormMunicipiosDTO form) {
		String json = null;

		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(telefonista);
			parametrosDataDTO.setNombreStoreProcedure(estado_municipio);
			parametrosDataDTO.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "int", form.getUuid()));
			listaParametros.add(getParametro("id_estado", "int", form.getId_estado()));

			parametrosDataDTO.setParam(listaParametros);
			logger.info(new Gson().toJson(parametrosDataDTO));
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
		} catch (Exception e) {
			throw new LlamadaRondaException();
		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> obtenerCatalogoColonias(FormColoniasDTO form) {
		String json = null;

		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(telefonista);
			parametrosDataDTO.setNombreStoreProcedure(municipio_colonia);
			parametrosDataDTO.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "int", form.getUuid()));
			listaParametros.add(getParametro("municipio", "int", form.getId_municipio()));

			parametrosDataDTO.setParam(listaParametros);
			logger.info(new Gson().toJson(parametrosDataDTO));
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
		} catch (Exception e) {
			throw new LlamadaRondaException();
		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> obtenerCatalogoInstituciones(FormInstitucionesDTO form) {
		String json = null;

		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(despacho);
			parametrosDataDTO.setNombreStoreProcedure(usuario_institucion);
			parametrosDataDTO.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "int", form.getUuid()));
			listaParametros.add(getParametro("id_usuario", "int", form.getId_usuario()));
			listaParametros.add(getParametro("id_rol_usuario", "int", form.getId_rol_usuario()));
			parametrosDataDTO.setParam(listaParametros);
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
		} catch (Exception e) {
			throw new LlamadaRondaException();
		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> obtenerClaveOperativa(FormClaveOperativaDTO form) {
		String json = null;

		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(catalogo);
			parametrosDataDTO.setNombreStoreProcedure(cat_motivo_cveoperativa);
			parametrosDataDTO.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
			listaParametros.add(getParametro("uuid", "int", form.getUuid()));
			listaParametros.add(getParametro("clave_operativa", "int", form.getClave_operativa()));
			parametrosDataDTO.setParam(listaParametros);
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
		} catch (Exception e) {
			throw new LlamadaRondaException();
		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> saveLlamadaRonda(FormSaveEvento parametros) {

		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);

		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

		Gson gson = new Gson();

		EventoDto ev = parametros.getEvento();

		Evento evento = new Evento();

		GuardaEventoPantallaDTO geve = new GuardaEventoPantallaDTO(evento);

		Gson gs = new Gson();

		String json = "";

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
	public Mono<String> insertarLlamadaRonda(EventoLlamadaRondaControllerDTO dto) {
		String json = null;

		EventoPantallaRondaDTO eventoRonda = new Gson().fromJson(dto.getJson_doc(), EventoPantallaRondaDTO.class);
		logger.info("************JSON llamada Real: " + new Gson().toJson(eventoRonda));
		
		EventoDto eventoReal = new EventoDto();
		FormSaveEvento eventoRealForm = new FormSaveEvento();
		
		eventoReal.setCreadoPor(eventoRonda.getEvento().getCreado_por());
		//eventoReal.setMotivo(eventoRonda.getEvento().getMotivo());
		eventoReal.setUuid(eventoRonda.getEvento().getUuid());
		eventoReal.setDetalleLugar(eventoRonda.getEvento().getDetalle_lugar());
		eventoReal.setDescripcionesAdicionales(eventoRonda.getEvento().getDescripcion_evento());
		eventoReal.setFechaInicio(eventoRonda.getEvento().getFecha_inicio());
		eventoReal.setEstatus(eventoRonda.getEvento().getEstatus());
		eventoReal.setPrioridad(eventoRonda.getEvento().getPrioridad());
		eventoReal.setSegundosFechaInicio(Integer.parseInt(eventoRonda.getEvento().getSegundos_fecha_inicio()));
		eventoReal.setEstatusCaptura(eventoRonda.getEvento().getEstatus_captura());
		eventoReal.setOrigen(eventoRonda.getEvento().getId_origen());
		eventoReal.setIdLocalidad(eventoRonda.getEvento().getId_localidad());
		eventoReal.setCalle(eventoRonda.getEvento().getDireccion_evento().get(0).getCalle());
		eventoReal.setIdMunicipio(eventoRonda.getEvento().getDireccion_evento().get(0).getId_municipio());
		eventoReal.setIdEstado(eventoRonda.getEvento().getDireccion_evento().get(0).getId_estado());
		eventoReal.setIdColonia(eventoRonda.getEvento().getDireccion_evento().get(0).getId_colonia());
		eventoReal.setIdLocalidad(eventoRonda.getEvento().getDireccion_evento().get(0).getId_localidad());
		eventoReal.setEntreCalle1(eventoRonda.getEvento().getDireccion_evento().get(0).getEntre_calle_1());
		eventoReal.setEntreCalle2(eventoRonda.getEvento().getDireccion_evento().get(0).getEntre_calle_2());
		eventoReal.setNumero(eventoRonda.getEvento().getDireccion_evento().get(0).getNumero());
		eventoReal.setLatitud(eventoRonda.getEvento().getDireccion_evento().get(0).getLatitud());
		eventoReal.setLongitud(eventoRonda.getEvento().getDireccion_evento().get(0).getLongitud());
		eventoReal.setLugar(eventoRonda.getEvento().getDireccion_evento().get(0).getLugar());
		eventoReal.setIdOrigenUbicacion(eventoRonda.getEvento().getDireccion_evento().get(0).getId_origen_direccion());
		eventoReal.setCodigoPostal(eventoRonda.getEvento().getDireccion_evento().get(0).getCodigo_postal());
		eventoReal.setDetalleLugar(eventoRonda.getEvento().getDireccion_evento().get(0).getDetalle_lugar());
		
		List<String> listaInst = new ArrayList<>();
		for(InstitucionAsignad leer : eventoRonda.getEvento().getInstitucion_asignada()) {
			
			listaInst.add(leer.getId_institucion());
		}
		eventoReal.setListaInstituciones(listaInst);
		List<ZonaPatrullajeDto> Zpa = new ArrayList<ZonaPatrullajeDto>();
		for(ZonaPatrullaje zona : eventoRonda.getEvento().getZp_evento()) {
			ZonaPatrullajeDto zpaDto = new ZonaPatrullajeDto();
			zpaDto.setIdInstitucion(zona.getId_institucion());
			zpaDto.setIdZp(zona.getId_zp());
			Zpa.add(zpaDto);
		}
		eventoReal.setZonasPatrullaje(Zpa);
		eventoReal.setMotivo(eventoRonda.getEvento().getId_motivo());
		eventoReal.setId_motivo(eventoRonda.getEvento().getId_motivo());
		eventoRealForm.setIdRol(dto.getIdRol());
		eventoRealForm.setName(dto.getName());
		eventoRealForm.setUuid(eventoRonda.getEvento().getUuid());
		eventoRealForm.setEvento(eventoReal);
		json = this.clienteWeb.savEventoLlamadaReal(eventoRealForm);
		
         return Mono.just(json);
//		try {
//			
//			//se comentaran estas lineas y aqui mandar el evento dto a la api de llamada real maya recibira el request para interoperar
//			
//
//			logger.info("****** ORIGEN !!! " + dto.getOrigen());
//
//			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
//			parametrosDataDTO.setNombrePaquete(telefonista);
//			parametrosDataDTO.setNombreStoreProcedure(agrega_evento);
//			parametrosDataDTO.setNombreMs(nombreMS);
//			parametrosDataDTO.setTipo("POST");
//
//			List<ParametrosDto> listaParametros = new ArrayList<>();
//
//			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
//			listaParametros.add(getParametro("origen", "String", dto.getOrigen()));
//			listaParametros.add(getParametro("creado_por", "String", dto.getCreadoPor()));
//			listaParametros.add(getParametro("json_doc", "String", dto.getJson_doc()));
//			listaParametros.add(getParametro("id_rol", "String", dto.getIdRol()));
//
//			if (dto.getIdInstitucion() != null)
//				listaParametros.add(getParametro("id_institucion", "Integer", dto.getIdInstitucion()));
//
//			parametrosDataDTO.setParam(listaParametros);
//			logger.info(new Gson().toJson(parametrosDataDTO));
//
//			json = clienteWeb.getRequestDataCQBody(parametrosDataDTO);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		if (json == null) {
//			return null;
//		} else {
//
//			try {
//
//				Gson gs = new Gson();
//				ResponseLlamadaRondaEventoDto resp = gs.fromJson(json, ResponseLlamadaRondaEventoDto.class);

				/// BITACORA DE ORIGEN EVENTO
				/*
				 * if (resp.getV_folio() != null) {
				 * 
				 * int tipoMovimiento = 0;
				 * 
				 * switch (eventoRonda.getEvento().getId_origen()) {
				 * 
				 * case "1": tipoMovimiento = 38; break; case "2": tipoMovimiento = 34; break;
				 * case "3": tipoMovimiento = 37; break; case "4": tipoMovimiento = 35; break;
				 * case "5": tipoMovimiento = 38; break; case "6": tipoMovimiento = 36; break;
				 * case "7": tipoMovimiento = 38; break;
				 * 
				 * case "8": tipoMovimiento = 38; break;
				 * 
				 * case "9": tipoMovimiento = 38; break; case "20": tipoMovimiento = 38; break;
				 * case "21": tipoMovimiento = 38; break; case "23": tipoMovimiento = 36; break;
				 * 
				 * default: tipoMovimiento = 38; }
				 * 
				 * BitacoraParamsDto params = new BitacoraParamsDto();
				 * 
				 * params.setFolio(resp.getV_folio());
				 * params.setPrioridadEvento(resp.getPrioridad());
				 * params.setMotivoEvento(resp.getMotivo());
				 * params.setOrigenEvento(resp.getOrigen());
				 * params.setIdTipoMovimientoBit(tipoMovimiento);
				 * 
				 * FormActualizaBitacoraDTO formBitacora = new FormActualizaBitacoraDTO();
				 * formBitacora.setIdFolio(resp.getV_folio());
				 * formBitacora.setUuid(resp.getV_uuid());
				 * formBitacora.setIdUsuario(Integer.parseInt(eventoRonda.getEvento().
				 * getCreado_por()));
				 * 
				 * formBitacora.setIdRol(dto.getIdRol());
				 * formBitacora.setIdEvento(Integer.parseInt(resp.getV_id_evento()));
				 * formBitacora.setCorporacion(dto.getIdInstitucion() + "");
				 * formBitacora.setIdInstitucion(dto.getIdInstitucion());
				 * formBitacora.setIdTipoMovimiento(tipoMovimiento);
				 * 
				 * String descripcionBitacora = bitacora.getDescripcion(params);
				 * formBitacora.setDescripcion(descripcionBitacora);
				 * bitacora.insertBitacora(formBitacora);
				 * 
				 * }
				 */

				// BITACORA DE DIRECCIÓN DEL INCIDENTE
				/*
				 * if (resp.getV_folio() != null) {
				 * 
				 * BitacoraParamsDto params = new BitacoraParamsDto();
				 * 
				 * params.setFolio(resp.getV_folio());
				 * params.setPrioridadEvento(resp.getPrioridad());
				 * params.setMotivoEvento(resp.getMotivo());
				 * params.setOrigenEvento(resp.getOrigen()); params.setIdTipoMovimientoBit(47);
				 * params.setLugarIncidente(eventoRonda.getEvento().getDireccion_evento().get(0)
				 * .getLugar());
				 * 
				 * FormActualizaBitacoraDTO formBitacora = new FormActualizaBitacoraDTO();
				 * formBitacora.setIdFolio(resp.getV_folio());
				 * formBitacora.setUuid(dto.getUuid());
				 * formBitacora.setIdUsuario(Integer.parseInt(eventoRonda.getEvento().
				 * getCreado_por())); formBitacora.setIdRol(dto.getIdRol());
				 * 
				 * if (dto.getIdInstitucion() != null)
				 * formBitacora.setCorporacion(dto.getIdInstitucion() + "");
				 * formBitacora.setIdEvento(Integer.parseInt(resp.getV_id_evento()));
				 * formBitacora.setIdTipoMovimiento(47);
				 * 
				 * String desc = bitacora.getDescripcion(params);
				 * 
				 * formBitacora.setDescripcion(desc);
				 * 
				 * bitacora.insertBitacora(formBitacora);
				 * 
				 * }
				 */

				// BITACORA DE INSTITUCIONES
				/*
				 * if (resp.getV_folio() != null) { ResponseListaInstitucionesRondaDto rlist =
				 * gs.fromJson(resp.getV_institucion_asignada(),
				 * ResponseListaInstitucionesRondaDto.class);
				 * 
				 * String instituciones = ""; for (InstitucionRondaDto institucion :
				 * rlist.getInstitucionAsignada()) { instituciones += "," +
				 * institucion.getNombre_institucion(); } instituciones =
				 * instituciones.replaceFirst(",", "");
				 * 
				 * BitacoraParamsDto params = new BitacoraParamsDto();
				 * params.setNombreInstitucion(instituciones);
				 * params.setIdTipoMovimientoBit(13);
				 * 
				 * FormActualizaBitacoraDTO formBitacora = new FormActualizaBitacoraDTO();
				 * formBitacora.setIdFolio(resp.getV_folio());
				 * formBitacora.setUuid(dto.getUuid());
				 * formBitacora.setIdUsuario(Integer.parseInt(dto.getCreadoPor()));
				 * formBitacora.setIdEvento(Integer.parseInt(resp.getV_id_evento()));
				 * formBitacora.setIdInstitucion(dto.getIdInstitucion());
				 * formBitacora.setCorporacion(dto.getIdInstitucion() + "");
				 * formBitacora.setIdRol(dto.getIdRol()); formBitacora.setIdTipoMovimiento(13);
				 * 
				 * String desc = bitacora.getDescripcion(params);
				 * 
				 * formBitacora.setDescripcion(desc);
				 * 
				 * bitacora.insertBitacora(formBitacora);
				 * 
				 * }
				 */

				/// BITACORA DE DESCRIPCION
				/*
				 * if (eventoRonda.getEvento().getDescripcion_evento() != null) {
				 * System.out.println(new
				 * Gson().toJson(eventoRonda.getEvento().getDescripcion_evento()));
				 * 
				 * for (DescripcionEvento descripcion :
				 * eventoRonda.getEvento().getDescripcion_evento()) {
				 * 
				 * if (descripcion.getDescripcion() != null) { BitacoraParamsDto params = new
				 * BitacoraParamsDto(); params.setNombreUsuarioCuenta(resp.getCuenta());
				 * params.setDescripcionEvento(descripcion.getDescripcion());
				 * params.setIdTipoMovimientoBit(39);
				 * 
				 * FormActualizaBitacoraDTO formBitacora = new FormActualizaBitacoraDTO();
				 * formBitacora.setIdFolio(resp.getV_folio());
				 * formBitacora.setUuid(dto.getUuid());
				 * formBitacora.setIdUsuario(Integer.parseInt(dto.getCreadoPor()));
				 * formBitacora.setIdEvento(Integer.parseInt(resp.getV_id_evento()));
				 * formBitacora.setIdTipoMovimiento(39);
				 * 
				 * formBitacora.setIdInstitucion(dto.getIdInstitucion());
				 * formBitacora.setCorporacion(dto.getIdInstitucion() + "");
				 * 
				 * formBitacora.setIdRol(dto.getIdRol()); String desc =
				 * bitacora.getDescripcion(params);
				 * 
				 * formBitacora.setDescripcion(desc);
				 * 
				 * bitacora.insertBitacora(formBitacora);
				 * 
				 * } }
				 * 
				 * }
				 */

//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//
//			return Mono.just(json);
//		}
	}
	
	
	@Override
	public EventoLlamadaRondaControllerDTO createMovRecursoEvento(EventoLlamadaRondaControllerDTO dto, String idEvento, String folio,
			String v_institucionAsign) {
		
		Gson gs = new Gson();
		EventoLlamadaRondaControllerDTO movAtendiendoEventReq = null;
		InformacionIncidente informacionIncidente = null;
		
		try {
			
			logger.info("#### LLEGANDO A NOTIFICAR MOVIMIENTO DE RECURSO DESDE LLAMDA RONDA ####");

			logger.info("............... req EventoLlamdaRondController: "+new Gson().toJson(dto));
			logger.info("............... idEvento: "+ idEvento);
			logger.info("............... folio: "+ folio);
			logger.info("............... vInstitucionAsig: "+ v_institucionAsign); 
			
			EventoPantallaRondaDTO eventoRonda = gs.fromJson(dto.getJson_doc(), EventoPantallaRondaDTO.class);
			logger.info("************JSON createMovRecursoEvento: " + new Gson().toJson(eventoRonda));
			
			ResponseListaInstitucionesRondaDto rlist = gs.fromJson(v_institucionAsign,ResponseListaInstitucionesRondaDto.class);

			movAtendiendoEventReq = new EventoLlamadaRondaControllerDTO();
			
			movAtendiendoEventReq.setUuid(dto.getUuid());
			movAtendiendoEventReq.setIdUsuario(eventoRonda.getEvento().getCreado_por());
			//movAtendiendoEventReq.setIdRecurso(eventoRonda.getEvento().getId_recurso_origen());
			movAtendiendoEventReq.setIdRecurso(dto.getIdRecurso());

			
			Mono<String> response = null;
			RespDetalleUnidad res = null;
			informacionIncidente = new InformacionIncidente();
			
			try {

				informacionIncidente.setUuid(Integer.parseInt(dto.getUuid()));
				informacionIncidente.setIdRecurso(Integer.parseInt(eventoRonda.getEvento().getId_recurso_origen()));
				
				response = recursoAsignadoService.descripcionUnidad(informacionIncidente);
				res = new Gson().fromJson(response.block(), RespDetalleUnidad.class);

			} catch (Exception e) {
				e.printStackTrace();
			}
			
			
			for (int i = 0; i < rlist.getInstitucionAsignada().size() ; i++) {
				
				if(res.getRecurso().getId_institucion() == rlist.getInstitucionAsignada().get(i).getId_institucion()) {
					movAtendiendoEventReq.setIdInstitucionAsignada(rlist.getInstitucionAsignada().get(i).getId_inst_asignada().toString());
				}
			}
			
			logger.info("##### idInstAsignad "+movAtendiendoEventReq.getIdInstitucionAsignada());
			
			movAtendiendoEventReq.setIdEvento(idEvento);
			movAtendiendoEventReq.setDeleteIncidente("false");
			movAtendiendoEventReq.setEstatus("ATENDIENDO_EVENTO");
			movAtendiendoEventReq.setFechaInicio(eventoRonda.getEvento().getFecha_inicio());
			movAtendiendoEventReq.setFechaFin(eventoRonda.getEvento().getFecha_fin());
			movAtendiendoEventReq.setIdTipoMov(2);
			movAtendiendoEventReq.setTipoAccion("RECURSO-ASIGNADO");
						
			
			logger.info(">>>>>> OBJETO MOV_ATENDIENDOEVENTO <<<<<");
			
			logger.info("..........uuid: "+movAtendiendoEventReq.getUuid());
			logger.info("..........idUsuario: "+movAtendiendoEventReq.getIdUsuario());
			logger.info("..........idRecurso: "+movAtendiendoEventReq.getIdRecurso());
			logger.info("..........idInstitucionAsignada "+movAtendiendoEventReq.getIdInstitucionAsignada());
			logger.info("..........idEvento "+movAtendiendoEventReq.getIdEvento());
			logger.info("..........deleteIncidente "+movAtendiendoEventReq.getDeleteIncidente());
			logger.info("..........estatus "+movAtendiendoEventReq.getEstatus());
			logger.info("..........fechaInicio "+movAtendiendoEventReq.getFechaInicio());
			logger.info("..........fechaFin "+movAtendiendoEventReq.getFechaFin());
			logger.info("..........idTipoMov "+movAtendiendoEventReq.getIdTipoMov());
			logger.info("..........tipoAccion "+movAtendiendoEventReq.getTipoAccion());
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return movAtendiendoEventReq;
	}
	


	@Override
	public  ResponseEntity<String>  insertarMovAtendidoEvento(EventoLlamadaRondaControllerDTO dto) {
		String json = null;
		ResponseEntity<String>  responseFinal = null;
		try {

			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(despacho);
			parametrosDataDTO.setNombreStoreProcedure(mov_atendiendo_evento);
			parametrosDataDTO.setNombreMs(nombreMS);
			parametrosDataDTO.setTipo("POST");

			List<ParametrosDto> listaParametros = new ArrayList<>();

			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("id_inst_asignada", "String", dto.getIdInstitucionAsignada()));
			listaParametros.add(getParametro("id_recurso", "String", dto.getIdRecurso()));
			listaParametros.add(getParametro("fecha_inicio", "String", dto.getFechaInicio()));
			listaParametros.add(getParametro("id_usuario", "String", dto.getIdUsuario()));
			listaParametros.add(getParametro("id_evento", "String", dto.getIdEvento()));
			listaParametros.add(getParametro("v_estatus_actual", "Integer", 5)); // estatus 5 es libre o disponible

			parametrosDataDTO.setParam(listaParametros);
			logger.info("===> insertarMovAtendidoEvento PARAMS: "+new Gson().toJson(parametrosDataDTO));
			
			//json = clienteWeb.getRequestDataCQ(parametrosDataDTO);

		    responseFinal = (this.clienteWeb.getResponseEntity(this.clienteWeb.getRequestDataORDSCQ(parametrosDataDTO))).block();

		} catch (Exception e) {
			throw new LlamadaRondaException();
		}
		return responseFinal;
		 
	}

	@Override
	public Mono<String> obtenerRecurso(EventoLlamadaRondaControllerDTO dto) {
		String json = null;
		try {
			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(catalogo);
			parametrosDataDTO.setNombreStoreProcedure(recurso_por_despachador);
			parametrosDataDTO.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<>();

			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("id_institucion", "String", dto.getIdInstitucion()));
			listaParametros.add(getParametro("id_usuario", "String", dto.getIdUsuario()));

			parametrosDataDTO.setParam(listaParametros);
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
		} catch (Exception e) {
			throw new LlamadaRondaException();
		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> obtenerRecursosDisponibles(EventoLlamadaRondaControllerDTO dto) {
		String json = null;
		// String jsonSiga;
		// try {

		// 	SigaDataDto sdto = new SigaDataDto();
		// 	sdto.setX(dto.getLongitud());
		// 	sdto.setY(dto.getLatitud());
		// 	sdto.setIdbusinessunit(dto.getUuid());

		// 	jsonSiga = clienteWeb.getRequestDataSIGAZp(sdto);

		// } catch (Exception e) {
		// 	throw new LlamadaRondaException();
		// }
		try {

			// ObjectMapper mapper = new ObjectMapper();
			// List<SigaZpsDto> zpsLista = mapper.readValue(jsonSiga, new TypeReference<List<SigaZpsDto>>() {
			// });

			// String zpsNuevas = "";

			// for (int j = 0; j < zpsLista.size(); j++) {
			// 	if (dto.getIdInstitucion().toString().equals(zpsLista.get(j).getIdInstitution())) {
			// 		zpsNuevas += zpsLista.get(j).getIdPatrolArea().trim() + ",";
			// 	}

			// }

			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(despacho);
			parametrosDataDTO.setNombreStoreProcedure(recursos_ronda);
			parametrosDataDTO.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<>();

			listaParametros.add(getParametro("uuid", "String", dto.getUuid()));
			listaParametros.add(getParametro("id_institucion", "String", dto.getIdInstitucion()));
			listaParametros.add(getParametro("id_usuario", "String", dto.getIdUsuario()));

			listaParametros.add(getParametro("id_rol_usuario", "String", dto.getIdRolUsuario()));
			//listaParametros.add(getParametro("zp", "String", zpsNuevas.substring(0, zpsNuevas.lastIndexOf(",")) + ""));

			parametrosDataDTO.setParam(listaParametros);

			System.out.println(new Gson().toJson(parametrosDataDTO));
			json = clienteWeb.getRequestDataQ(parametrosDataDTO);
		} catch (Exception e) {
			throw new LlamadaRondaException();
		}

		if (json == null) {
			return null;
		} else {
			return Mono.just(json);
		}
	}

	@Override
	public Mono<String> enviaMensajeLlamadaRondaMRWS(String mensaje, ResponseMovimientosRecursoDto resp) {

		String json = null;

		logger.info(mensaje);

		try {

			Gson gs = new Gson();
			MensajeWsLlamadaRondaMR mensajeWebSocket = gs.fromJson(mensaje, MensajeWsLlamadaRondaMR.class);

			if (resp != null) {
				MensajeLlamadaRondaMR m = mensajeWebSocket.getMensaje();
				m.setCodigoColor(resp.getCODIGO_COLOR());

				mensajeWebSocket.setMensaje(m);
			}

			logger.info("################## MENSAJE A ENVIAR############ ");
			logger.info(gs.toJson(mensajeWebSocket));

			json = this.clienteWeb.enviaMensajeLllamadaRondaMRWS(mensajeWebSocket);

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
	public Mono<String> enviaMensajeLlamadaRondaRAWS(String mensaje, ResponseMovimientosRecursoDto resp) {

		String json = null;

		logger.info(mensaje);

		try {

			Gson gs = new Gson();
			MensajeWsLlamadaRondaRA mensajeWebSocket = gs.fromJson(mensaje, MensajeWsLlamadaRondaRA.class);

			if (resp != null) {
				MensajeLlamadaRondaRA m = mensajeWebSocket.getMensaje();
				m.setIcono(resp.getICONO());

				mensajeWebSocket.setMensaje(m);
			}

			logger.info("################## MENSAJE A ENVIAR############ ");
			logger.info(gs.toJson(mensajeWebSocket));

			json = this.clienteWeb.enviaMensajeLllamadaRondaRAWS(mensajeWebSocket);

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
	public Mono<String> enviaMensajeSaveEventoceoWS(String mensaje, RespuestaLlamadaDeRondaDTO resp) {
		String json = null;

		logger.info(mensaje);
		logger.info("FOLIO !!! : "+resp.getV_folio());

		try {

			Gson gs = new Gson();

			MensajeSaveEventoceoWs mensajeWebSocket = gs.fromJson(mensaje, MensajeSaveEventoceoWs.class);

			if (resp != null) {

				mensajeWebSocket.setFolio(resp.getV_folio());
			}

			logger.info("################## MENSAJE A ENVIAR############ ");
			logger.info(gs.toJson(mensajeWebSocket));

			json = this.clienteWeb.enviaMensajeSaveEventoWS(mensajeWebSocket);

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
