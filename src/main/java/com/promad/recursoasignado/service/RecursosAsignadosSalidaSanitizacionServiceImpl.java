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
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import com.promad.recursoasignado.form.FormInsertRazonamientoInstitucion;
import com.promad.recursoasignado.form.FormSalidaSanitizacion;

import reactor.core.publisher.Mono;

@Service
@PropertySource("classpath:application.properties")
public class RecursosAsignadosSalidaSanitizacionServiceImpl implements RecursosAsignadosSalidaSanitizacionService {

	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosSalidaSanitizacionServiceImpl.class);

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.paquete.despacho}")
	private String despacho;

	@Value("${nombre.store.procedure.mov_salida_sanitizacion}")
	private String mov_salida_sanitizacion;

	
	@Autowired
	IEntradaSalidaInstitucionesService msjService;
	
	
	@Autowired
	ClienteWeb clienteWeb;

	@Override
	public Mono<String> salidaSanitizacion(FormSalidaSanitizacion parametrosDataDto) {
		String pattern = "dd/MM/yyyy HH:mm:ss";
		Locale locale = new Locale("ES", "MX");
		DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);
		simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(despacho);
			parametrosData.setNombreStoreProcedure(mov_salida_sanitizacion);
			parametrosData.setNombreMs(nombreMS);

			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("uuid", "String", parametrosDataDto.getUuid()));
			listParametro.add(getParametro("id_evento", "int", parametrosDataDto.getIdEvento()));
			listParametro.add(getParametro("id_recurso", "String", parametrosDataDto.getIdRecurso()));  
			listParametro.add(getParametro("modificado_por", "String", parametrosDataDto.getModificadoPor())); 
			
			if(parametrosDataDto.getUuidOrigen()!=null)
			listParametro.add(getParametro("uuid_origen", "Integer", parametrosDataDto.getUuidOrigen()));

		 
			parametrosData.setParam(listParametro);
			json = clienteWeb.getRequestDataCQ(parametrosData);

		} catch (Exception e) {
			throw new ExceptionRecursosAsignados("Error en comunicacion con servicio MS_CQ", "004");
		}

		if (json == null) {
			return null;
		} else {
			
			Gson gs = new Gson();
			ResponseMovimientosRecursoDto resp = gs.fromJson(json, ResponseMovimientosRecursoDto.class);
			
			
			if (resp.getINSERTADO() != null &&  resp.getINSERTADO().equals("1")) {
				
				/* datos del recurso evento */
				String descripcion = null, color = null;
				Integer idInstitucion = 0, idTipoMovimiento = 0, idRecursoAsignado = 0;

				/* listas */
				List<Integer> listaInstitucion = new ArrayList<Integer>();
				List<String> listaZp = new ArrayList<String>();

				try {

					String jsonRespDetalleRecuEvento = null;

					ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
					parametrosDataDTO.setNombrePaquete("despacho");
					parametrosDataDTO.setNombreStoreProcedure("detalle_recurso");
					parametrosDataDTO.setNombreMs(nombreMS);
					List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
					listaParametros.add(getParametro("uuid", "String", parametrosDataDto.getUuid()));
					listaParametros.add(getParametro("id_recurso", "Integer", parametrosDataDto.getIdRecurso()));

					parametrosDataDTO.setParam(listaParametros);
					jsonRespDetalleRecuEvento = clienteWeb.getRequestDataQ(parametrosDataDTO);

					ResponseDetalleRecursoDTO respDetalleEventoDTO = new Gson().fromJson(jsonRespDetalleRecuEvento,
							ResponseDetalleRecursoDTO.class);

					logger.info("salidaSanitizacion despacho/detalle_recurso");
					logger.info("el JSOn :" + new Gson().toJson(respDetalleEventoDTO));

					// datos del recurso
					for (int i = 0; i < respDetalleEventoDTO.getRecurso().size(); i++) {

						idInstitucion = respDetalleEventoDTO.getRecurso().get(i).getId_institucion();
						descripcion = respDetalleEventoDTO.getRecurso().get(i).getDescripcion();
						idTipoMovimiento = respDetalleEventoDTO.getRecurso().get(i).getId_tipo_movimiento();
						idRecursoAsignado = respDetalleEventoDTO.getRecurso().get(i).getId_recurso_asignado();
						color = respDetalleEventoDTO.getRecurso().get(i).getCodigo_color();
					}

					// datos sector
					String listZp = "";
					for (int i = 0; i < respDetalleEventoDTO.getSector().size(); i++) {
						listZp += respDetalleEventoDTO.getSector().get(i).getZps().trim() + ",";
					}

					// SE QUITA LA ULTIMA COMA QUE SE PONE EN EL STRING
					if (listZp.length() > 0) {
						listZp = listZp.substring(0, listZp.length() - 1);

						String[] arrSplit = listZp.split(",");
						for (int i = 0; arrSplit.length > i; i++) {
							listaZp.add(arrSplit[i].trim());
						}

					} else {
						listZp = null;
					}

					/* add listaInstitucion */
					listaInstitucion.add(idInstitucion);

				} catch (Exception e) {
					e.printStackTrace();
				}

				MensajeWs msw = new MensajeWs();

				msw.setUuid(parametrosDataDto.getUuid().toString());
				msw.setListaInstitucion(listaInstitucion);
				msw.setListaZp(listaZp);
				msw.setTipoOperacion("MOVIMIENTO-RECURSO");
				msw.setName(null);
				msw.setIdRecurso(parametrosDataDto.getIdRecurso().toString());
				msw.setNombreUsuario(null);
				msw.setIdEvento(parametrosDataDto.getIdEvento().toString());

				Mensaje message_ws = new Mensaje();
				message_ws.setCodigoColor(color);
				//if (descripcion.equalsIgnoreCase("TRASLADO PERSONAS")) {
					message_ws.setDescripcion("RECURSO DISPONIBLE");
				//} else {
				//	message_ws.setDescripcion(descripcion);
				//}
				message_ws.setIdRecurso(parametrosDataDto.getIdRecurso());
				message_ws.setIdTipoMovimiento(idTipoMovimiento);
				message_ws.setIdEvento(parametrosDataDto.getIdEvento());
				message_ws.setIdRecursoAsignado(idRecursoAsignado);
				message_ws.setIdInstitucion(idInstitucion);

				msw.setMensaje(message_ws);

				parametrosDataDto.setMensajeWS(new Gson().toJson(msw));

				logger.info("BACK MWS1 /salidaSanitizacion:" + parametrosDataDto.getMensajeWS());

				try {
					this.msjService.enviaMensajeWS(parametrosDataDto.getMensajeWS(), resp);
				} catch (Exception e) {
					e.printStackTrace();
				}
				
				
			}
			
			
			
			return Mono.just(json);
		}

	}
 

	private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
		return parametro;

	}

}
