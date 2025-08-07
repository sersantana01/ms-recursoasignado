package com.promad.recursoasignado.multitasks;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson; 
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.JsonResponseIncidenteNoAtendidoDTO;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.RecursoIncidenteNoAtendidoDTO;
import com.promad.recursoasignado.dto.RespuestaSaveEventoZpsDTO;
import com.promad.recursoasignado.dto.recurso.RespuestaRazonInstDTO;
import com.promad.recursoasignado.dto.ws.MensajeCancelaEvento;
import com.promad.recursoasignado.dto.ws.MensajeCancelaEventoWs;
import com.promad.recursoasignado.form.FormInsertRazonamientoInstitucion;
import com.promad.recursoasignado.service.impl.RecursoIncidenteNoAsigandoServiceImpl;

public class RazonamientoInstWSMessage extends Thread {

	private Logger logger = LoggerFactory.getLogger(RazonamientoInstWSMessage.class);

	private FormInsertRazonamientoInstitucion params;

	private RespuestaRazonInstDTO responseBD;
	
	private ClienteWeb clienteWeb;
 

	public RazonamientoInstWSMessage(Logger logger, FormInsertRazonamientoInstitucion params,
			RespuestaRazonInstDTO responseBD,  ClienteWeb clienteWeb) {
		super();
		this.logger = logger;
		this.clienteWeb = clienteWeb;
		this.params = params;
		this.responseBD = responseBD; 
	 
	}

	@Override
	public void run() {
		try {
			System.out.println("ENTRA RAZONAMIENTO INSTITUCION WS");
			System.out.println("_________________RESPONSE_____________________");

		     System.out.println(new Gson().toJson(responseBD));
			String json="";

			List<Integer> listaInstitucion = new ArrayList<Integer>();
			List<Integer> listaZp = new ArrayList<Integer>();
			try {
				ParametrosDataDto parametrosData = new ParametrosDataDto();
				parametrosData.setNombreMs("MS-RECURSOASIGNADO");
				parametrosData.setNombrePaquete("telefonista");
				parametrosData.setNombreStoreProcedure("institucion_zp_evento");
				List<ParametrosDto> listParametro = new ArrayList<>();
			 	//listParametro.add(getParametro("uuid","int" , parametrosDataDto.getUuid()+""));
			    //listParametro.add(getParametro("id_evento","int" , parametrosDataDto.getIdEvento()+""));
			    listParametro.add(getParametro("id_institucion", responseBD.getID_INSTITUCION_RAZONAMIENTO()+""));
			 	listParametro.add(getParametro("uuid",  params.getUuid()));
			    listParametro.add(getParametro("id_evento", params.getIdEvento()));
				parametrosData.setParam(listParametro);
				
				json = this.clienteWeb.getRequestDataQ(parametrosData);					

				System.out.println(json);
				RespuestaSaveEventoZpsDTO respuestaSaveEventoZpsDTO = new Gson().fromJson(json, RespuestaSaveEventoZpsDTO.class);
				 
				 // obtenemos las instituciones y Zps 
				 for (int i = 0; i < respuestaSaveEventoZpsDTO.getItems().size(); i++) {

				     System.out.println("____________________________ TELEFONISTA EVENTO_ZP_______________________________");

				     System.out.println(new Gson().toJson(respuestaSaveEventoZpsDTO.getItems().get(i)));
				     
				     
				     System.out.println(respuestaSaveEventoZpsDTO.getItems().get(i).getId_institucion()== Integer.parseInt( responseBD.getID_INSTITUCION_RAZONAMIENTO()));
				     
					 if(respuestaSaveEventoZpsDTO.getItems().get(i).getId_institucion()== Integer.parseInt( responseBD.getID_INSTITUCION_RAZONAMIENTO())) { 
						 
						  listaInstitucion.add(respuestaSaveEventoZpsDTO.getItems().get(i).  getId_institucion());
						  listaZp.add(respuestaSaveEventoZpsDTO.getItems().get(i).getId_zona_patrullaje() ); 
					 }
				 }
				 System.out.println(new Gson().toJson(listaZp));

			} catch (Exception e) {
				throw new Exception("Error de comunicacion con MS_CQ", e.getCause());
			}		
			
			 
			// Se construye el mensaje para cerrar evento

			MensajeCancelaEvento mensajeCancelaEvento = new MensajeCancelaEvento();
			mensajeCancelaEvento.setName(null);
			//mensajeCancelaEvento.setNombreUsuario(responseBD.getCUENTA());
			mensajeCancelaEvento.setUuid(params.getUuid());
			mensajeCancelaEvento.setFolio(null);
			mensajeCancelaEvento.setListaZp(listaZp);
			mensajeCancelaEvento.setListaInstitucion(listaInstitucion);
			mensajeCancelaEvento.setPuerto("8095");
			mensajeCancelaEvento.setEndPoint("eventos/grid");
			mensajeCancelaEvento.setTipoOperacion("CANCELAR-EVENTO");

			MensajeCancelaEventoWs mensajeCancelaEventoWs = new MensajeCancelaEventoWs();
			mensajeCancelaEventoWs.setIdEvento(params.getIdEvento());
			mensajeCancelaEventoWs.setIdInstitucion(responseBD.getID_INSTITUCION_RAZONAMIENTO());
			mensajeCancelaEventoWs.setIdInstitucionAsignada(params.getIdInstitucionAsignada());
			mensajeCancelaEvento.setMensaje(mensajeCancelaEventoWs);
 
			logger.info("BACK M1:" + new Gson().toJson(mensajeCancelaEvento));

			try {

				logger.info("... >>>> ENVIA MENSAJE WS CERRAR EVENTO <<<<< ....");
 
				this.clienteWeb.enviaMensajeCancelaEventoWS(mensajeCancelaEvento);
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			 
		} catch (Exception e) {
			e.printStackTrace();
		}

		
		
	}

	private ParametrosDto getParametro(String nombreParametro, String valor) {
		ParametrosDto parametro = new ParametrosDto(nombreParametro, valor);

		return parametro;

	}

}
