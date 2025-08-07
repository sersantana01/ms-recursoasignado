package com.promad.recursoasignado.utils;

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
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormActualizaBitacoraDTO;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:bitacora.properties")
public class BitacoraServiceImpl implements BitacoraService {

	private Logger logger = LoggerFactory.getLogger(BitacoraServiceImpl.class);

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.paquete.telefonista}")
	private String telefonista;

	@Value("${nombre.store.procedure.bitacora_evento}")
	private String bitacoraEvento;

	@Autowired
	ClienteWeb clienteWeb;

	@Value("${bitacora.mensaje.vehiculo.agregar.18}")
	private String vehiculoAgregaB18;

	@Value("${bitacora.mensaje.vehiculo.modificar.18}")
	private String vehiculoModificaB18;

	@Value("${bitacora.mensaje.persona.agregar.18}")
	private String personaAgregaB18;

	@Value("${bitacora.mensaje.persona.modificar.18}")
	private String personaModificaB18;

	@Value("${bitacora.mensaje.objeto.agregar.18}")
	private String objetoAgregaB18;

	@Value("${bitacora.mensaje.objeto.modificar.18}")
	private String objetoModificaB18;

	@Value("${bitacora.mensaje.evento.duplicado.14}")
	private String eventoDuplicadoB14;

	@Value("${bitacora.mensaje.evento.relacionado.14}")
	private String eventoRelacionadoB14;

	@Value("${bitacora.mensaje.34}")
	private String b34;
	@Value("${bitacora.mensaje.35}")
	private String b35;
	@Value("${bitacora.mensaje.36}")
	private String b36;
	@Value("${bitacora.mensaje.37}")
	private String b37;
	@Value("${bitacora.mensaje.38}")
	private String b38;
	@Value("${bitacora.mensaje.47}")
	private String b47;

	@Value("${bitacora.mensaje.13}")
	private String b13;
	@Value("${bitacora.mensaje.18}")
	private String b18;

	@Value("${bitacora.mensaje.19}")
	private String b19;
	@Value("${bitacora.mensaje.20}")
	private String b20;

	@Override
	public Mono<String> insertBitacora(FormActualizaBitacoraDTO jsonBitacora) {

		String json = null;

		try {

			ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
			parametrosDataDTO.setNombrePaquete(telefonista);
			parametrosDataDTO.setNombreStoreProcedure(bitacoraEvento);
			parametrosDataDTO.setNombreMs(nombreMS);

			List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();

			String pattern = "dd/MM/yyyy HH:mm:ss";
			Locale locale = new Locale("ES", "MX");
			DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
			simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));

			// Todos los parametros
			parametrosDataDTO.setParam(listaParametros);
			listaParametros.add(getParametro("uuid", jsonBitacora.getUuid()));

			if (jsonBitacora.getIdEvento() != null)
				listaParametros.add(getParametro("id_evento", jsonBitacora.getIdEvento()));

			if (jsonBitacora.getIdTipoMovimiento() != null)
				listaParametros.add(getParametro("id_tipo_mov_bitacora", jsonBitacora.getIdTipoMovimiento()));

			if (jsonBitacora.getIdUsuario() != null)
				listaParametros.add(getParametro("id_usuario", jsonBitacora.getIdUsuario()));

			if (jsonBitacora.getIdRecurso() != null)
				listaParametros.add(getParametro("id_recurso", jsonBitacora.getIdRecurso()));

			if (jsonBitacora.getIdInstitucion() != null)
				listaParametros.add(getParametro("ID_INSTITUCION", jsonBitacora.getIdInstitucion()));

			if (jsonBitacora.getIdMovimientoRecurso() != null)
				listaParametros.add(getParametro("id_movimiento_recurso", jsonBitacora.getIdMovimientoRecurso()));

			if (jsonBitacora.getDireccionIP() != null)
				listaParametros.add(getParametro("direccion_ip", jsonBitacora.getDireccionIP()));

			if (jsonBitacora.getDescripcion() != null)
				listaParametros.add(getParametro("descripcion_movimiento", jsonBitacora.getDescripcion()));

			if (jsonBitacora.getIdRol() != null)
				listaParametros.add(getParametro("ID_ROL_USUARIO", jsonBitacora.getIdRol()));

			if (jsonBitacora.getFechaInsercion() != null)
				listaParametros.add(getParametro("fecha_hora_movimiento", simpleDateFormat.format((new Date()))));

			parametrosDataDTO.setParam(listaParametros);
			logger.info(new Gson().toJson(parametrosDataDTO));
			json = clienteWeb.getRequestDataCQ(parametrosDataDTO);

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

	private ParametrosDto getParametro(String nombreParametro, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);
		return parametro;
	}

	@Override
	public String getDescripcionCodigo(BitacoraParamsDto params) {

		String descripcion = "";

		logger.info("=================" + params.getCodigoMovimiento());
		logger.info("=================" + new Gson().toJson(params));

		switch (params.getCodigoMovimiento()) {

		case "VEHICULO_AGREGA":
			descripcion = vehiculoAgregaB18.replace("{nombre_tipo_vehiculo}", params.getNombreTipoVehiculo());
			descripcion = descripcion.replace("{nombre_estatus_rastreo}", params.getNombreEstatusRastreoVehiculo());
			break;

		case "VEHICULO_MODIFICA":
			descripcion = vehiculoModificaB18.replace("{nombre_tipo_vehiculo}", params.getNombreTipoVehiculo());
			descripcion = descripcion.replace("{nombre_estatus_rastreo}", params.getNombreEstatusRastreoVehiculo());
			break;

		case "PERSONA_AGREGA":
			descripcion = personaAgregaB18.replace("{tipo_persona}", params.getNombreTipoPersona());
			break;

		case "PERSONA_MODIFICA":
			descripcion = personaModificaB18.replace("{tipo_persona}", params.getNombreTipoPersona());
			break;

		case "OBJETO_AGREGA":
			descripcion = objetoAgregaB18.replace("{cantidad}", params.getCantidadObjeto() + "");
			descripcion = descripcion.replace("{categoria}", params.getNombreCategoriaObjeto());
			descripcion = descripcion.replace("{nombre_objeto}", params.getNombreTipoObjeto());
			break;

		case "OBJETO_MODIFICA":

			descripcion = objetoModificaB18.replace("{categoria}", params.getNombreCategoriaObjeto());
			descripcion = descripcion.replace("{nombre_objeto}", params.getNombreTipoObjeto());
			break;

		case "EVENTO_DUPLICADO":

			descripcion = eventoDuplicadoB14.replace("{motivo}", params.getMotivoEvento());
			descripcion = descripcion.replace("{folio}", params.getFolio());
			break;

		case "EVENTO_RELACIONADO":

			descripcion = eventoRelacionadoB14.replace("{motivo}", params.getMotivoEvento());
			descripcion = descripcion.replace("{folio}", params.getFolio());
			break;

		}

		return descripcion;

	}

	@Override
	public String getDescripcion(BitacoraParamsDto params) {

		String descripcion = "";

		logger.info("=================" + params.getIdTipoMovimientoBit());

		switch (params.getIdTipoMovimientoBit()) {

		case 13:
			descripcion = b13.replace("{institucion}", params.getNombreInstitucion());
			break;

		case 19:
			descripcion = b19.replace("{nombre_recurso}", params.getNombreRecurso());
			descripcion = descripcion.replace("{estatus_recurso}", params.getNombreEstatusRecurso());
			break;
		case 20:
			descripcion = b20.replace("{nombre_recurso}", params.getNombreRecurso());
			descripcion = descripcion.replace("{estatus_recurso}", params.getNombreEstatusRecurso());
			break;

		case 39:
			descripcion = b18.replace("{cuenta}", params.getNombreUsuarioCuenta());
			descripcion = descripcion.replace("{desc_evento}", params.getDescripcionEvento());
			break;

		case 34:
			descripcion = b34.replace("{origen}", params.getOrigenEvento());
			descripcion = descripcion.replace("{folio}", params.getFolio());
			descripcion = descripcion.replace("{motivo}", params.getMotivoEvento());
			descripcion = descripcion.replace("{prioridad}", params.getPrioridadEvento());
			break;
		case 35:
			descripcion = b35.replace("{origen}", params.getOrigenEvento());
			descripcion = descripcion.replace("{folio}", params.getFolio());
			descripcion = descripcion.replace("{motivo}", params.getMotivoEvento());
			descripcion = descripcion.replace("{prioridad}", params.getPrioridadEvento());
			break;
		case 36:
			descripcion = b36.replace("{origen}", params.getOrigenEvento());
			descripcion = descripcion.replace("{folio}", params.getFolio());
			descripcion = descripcion.replace("{motivo}", params.getMotivoEvento());
			descripcion = descripcion.replace("{prioridad}", params.getPrioridadEvento());
			break;
		case 37:
			descripcion = b37.replace("{origen}", params.getOrigenEvento());
			descripcion = descripcion.replace("{folio}", params.getFolio());
			descripcion = descripcion.replace("{motivo}", params.getMotivoEvento());
			descripcion = descripcion.replace("{prioridad}", params.getPrioridadEvento());
			break;
		case 38:
			descripcion = b38.replace("{origen}", params.getOrigenEvento());
			descripcion = descripcion.replace("{folio}", params.getFolio());
			descripcion = descripcion.replace("{motivo}", params.getMotivoEvento());
			descripcion = descripcion.replace("{prioridad}", params.getPrioridadEvento());
			break;

		case 47:
			descripcion = b47.replace("{lugar}",
					params.getLugarIncidente() == null ? "---" : params.getLugarIncidente());
			break;

		}

		return descripcion;

	}

}
