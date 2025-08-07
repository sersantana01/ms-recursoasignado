package com.promad.recursoasignado.multitasks;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.EventoLlamadaRondaControllerDTO;
import com.promad.recursoasignado.dto.InstitucionAsignadaDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.RespuestaCuentaSaveEventoMessageDTO;
import com.promad.recursoasignado.dto.RespuestaLlamadaDeRondaDTO;
import com.promad.recursoasignado.dto.RespuestaSaveEventoZpsDTO;
import com.promad.recursoasignado.dto.eventoronda.EventoPantallaRondaDTO;
import com.promad.recursoasignado.dto.ws.MensajeSaveEventoceo;
import com.promad.recursoasignado.dto.ws.MensajeSaveEventoceoWs;
import com.promad.recursoasignado.service.ILlamadaRondaService;


public class SaveEventoMessage extends Thread {
	
private Logger logger = LoggerFactory.getLogger(SaveEventoMessage.class);
	
	private RespuestaLlamadaDeRondaDTO resp;

	private EventoLlamadaRondaControllerDTO dto;

	private ClienteWeb clienteWeb;

	private String telefonista;

	private String nombreMS;

	private String ultima_sesion;

	private String evento_zp;
	
	private ILlamadaRondaService llamadaRondaService;
	

	public SaveEventoMessage(Logger logger, RespuestaLlamadaDeRondaDTO resp, EventoLlamadaRondaControllerDTO dto,
			ClienteWeb clienteWeb, String telefonista, String nombreMS, String ultima_sesion, String evento_zp,
			ILlamadaRondaService llamadaRondaService) {
		super();
		this.logger = logger;
		this.resp = resp;
		this.dto = dto;
		this.clienteWeb = clienteWeb;
		this.telefonista = telefonista;
		this.nombreMS = nombreMS;
		this.ultima_sesion = ultima_sesion;
		this.evento_zp = evento_zp;
		this.llamadaRondaService = llamadaRondaService;
	}


	public void run() {

		try {
			
			String jsonResponseUsuario = null;
			String nombreUsuario = null;
			Gson gs2 = new GsonBuilder().serializeNulls().create();
			String JsonZp = null;
			List<Integer> listaInstitucion = new ArrayList<Integer>();
			List<Integer> listaZp = new ArrayList<Integer>();

			// se saca la lista de instituciones y zp
			try {
				ParametrosDataDto parametrosData = new ParametrosDataDto();
				parametrosData.setNombreMs(nombreMS);
				parametrosData.setNombrePaquete(telefonista);
				parametrosData.setNombreStoreProcedure(evento_zp);
				List<ParametrosDto> listParametro = new ArrayList<>();
				listParametro.add(getParametro("uuid", dto.getUuid()));
				listParametro.add(getParametro("id_evento", resp.getV_id_evento()));
				parametrosData.setParam(listParametro);
				
				JsonZp = clienteWeb.getRequestDataQBody(parametrosData);
				

				RespuestaSaveEventoZpsDTO respuestaSaveEventoZpsDTO = new Gson().fromJson(JsonZp, RespuestaSaveEventoZpsDTO.class);
				 
				 // obtenemos las instituciones y Zps 
				 for (int i = 0; i < respuestaSaveEventoZpsDTO.getItems().size(); i++) {
				  listaInstitucion.add(respuestaSaveEventoZpsDTO.getItems().get(i).
				  getId_institucion());
				 listaZp.add(respuestaSaveEventoZpsDTO.getItems().get(i).getId_zona_patrullaje()); 
				 }
				 

			} catch (Exception e) {
				throw new Exception("Error de comunicacion con MS_CQ", e.getCause());
			}

			/* obtiene username y sessionSocket */

			try {
				ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
				parametrosDataDTO.setNombreMs(nombreMS);
				parametrosDataDTO.setNombrePaquete(telefonista);
				parametrosDataDTO.setNombreStoreProcedure(ultima_sesion);

				List<ParametrosDto> listParametro = new ArrayList<>();
				listParametro.add(getParametro("id_usuario", dto.getCreadoPor()));
				parametrosDataDTO.setParam(listParametro);

				jsonResponseUsuario = clienteWeb.getRequestDataQBody(parametrosDataDTO);

				RespuestaCuentaSaveEventoMessageDTO items = gs2.fromJson(jsonResponseUsuario,RespuestaCuentaSaveEventoMessageDTO.class);

				for (int i = 0; i < items.getItems().size(); i++) {

					nombreUsuario = items.getItems().get(i).getNombre()+" "+items.getItems().get(i).getApellido_paterno()+" "+items.getItems().get(i).getApellido_materno();
				}

			} catch (Exception e) {
				throw new Exception("Error de comunicacion con MS_CQ", e.getCause());
			}
			
			/*se da formato a hora*/
			
			String pattern = "dd/MM/yyyy HH:mm:ss";
			Locale locale = new Locale("ES", "MX");
			DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(locale);
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, dateFormatSymbols);

			simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Mexico/General"));
			
			InstitucionAsignadaDTO institucionAsignadaDTO = new Gson().fromJson(resp.getV_institucion_asignada(), InstitucionAsignadaDTO.class);
			
			logger.info("JSON DOC::::"+ dto.getJson_doc());
			EventoPantallaRondaDTO eventoRonda = new Gson().fromJson(dto.getJson_doc(), EventoPantallaRondaDTO.class);
			logger.info("JSON DOC INFO DIR::::"+ new Gson().toJson(eventoRonda.getEvento().getDireccion_evento()));
			/* se genera mensaje crear evento op */
			MensajeSaveEventoceoWs saveEventoceoWs = new MensajeSaveEventoceoWs();
			saveEventoceoWs.setUuid(dto.getUuid());
			saveEventoceoWs.setListaInstitucion(listaInstitucion);
			saveEventoceoWs.setListaZp(listaZp);
			saveEventoceoWs.setEndPoint("eventos/grid");
			saveEventoceoWs.setFolio(resp.getV_folio());
			saveEventoceoWs.setNombreUsuario(nombreUsuario);
			saveEventoceoWs.setPuerto("8095");
			saveEventoceoWs.setTipoOperacion("CREAR-EVENTO-OP");
			saveEventoceoWs.setName(dto.getName());

			
			if(dto.getIdInstitucion()!=null)
				saveEventoceoWs.setIdInstitucion(dto.getIdInstitucion()+"");

			MensajeSaveEventoceo saveEventoceo = new MensajeSaveEventoceo();
			saveEventoceo.setIdEvento(resp.getV_id_evento());
			saveEventoceo.setFecha(eventoRonda.getEvento().getFecha_inicio());
			saveEventoceo.setMotivo(resp.getMotivo());
			saveEventoceo.setPrioridad(resp.getPrioridad());
			saveEventoceo.setIdInstAsignada(institucionAsignadaDTO.getInstitucionAsignada());
			if(dto.getLatitud() != null) {
				saveEventoceo.setLatitud(dto.getLatitud());
			}else{
				saveEventoceo.setLatitud(eventoRonda.getEvento().getDireccion_evento().get(0).getLatitud());
			}
			if(dto.getLongitud() != null) {
				saveEventoceo.setLongitud(dto.getLongitud());
			}else {
				saveEventoceo.setLongitud(eventoRonda.getEvento().getDireccion_evento().get(0).getLatitud());
			}
			saveEventoceo.setDireccion(eventoRonda.getEvento().getDireccion_evento().get(0).getLugar());
			saveEventoceoWs.setMensaje(saveEventoceo);
	
			/*Se construyen los mensajes*/
			dto.setMensajeWS(new Gson().toJson(saveEventoceoWs));
			
			logger.info("BACK M1:" + dto.getMensajeWS());
			
			try {
				
				logger.info("... >>>> ENVIA MENSAJE WS DE LLAMDA DE RONDA <<<<< ....");
				this.llamadaRondaService.enviaMensajeSaveEventoceoWS(dto.getMensajeWS(),resp);

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.getStackTrace();
		}
	}
	

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);

		return parametro;

	}

}