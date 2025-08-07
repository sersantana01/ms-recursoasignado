package com.promad.recursoasignado.multitasks;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.controller.RecursosAsignadosController;
import com.promad.recursoasignado.dto.FormConfirmaMovimientoRecDTO;
import com.promad.recursoasignado.dto.MensajeDTO;
import com.promad.recursoasignado.dto.ResponseConfirmaMovRecursoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.form.FormInsertRecursoAsig;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.RecursosAsignadosServiceImpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public class RecursoAsignadoCaminoEventoInterop extends Thread {

	private ResponseMovimientosRecursoDto res;
	
	
	/*package com.promad.recursoasignado.dto.ws; 
	public class MensajeWs*/

	private FormInsertRecursoAsig parametros;

	private IInterOperabilidadService iInterOperabilidadService;

	private Logger logger = LoggerFactory.getLogger(RecursoAsignadoCaminoEventoInterop.class);

	private String respuesta;
	private String mensaje1;
	private String mensaje2;
	private ClienteWeb clienteWeb;
	private Boolean banderaResp;


	private RecursosAsignadosServiceImpl recursosAsignadosServiceImpl;
	
	
	public RecursoAsignadoCaminoEventoInterop(ResponseMovimientosRecursoDto res, FormInsertRecursoAsig parametros,
			IInterOperabilidadService iInterOperabilidadService, String mensaje1, String mensaje2, ClienteWeb clienteWeb,Boolean banderaResp,RecursosAsignadosServiceImpl recursosAsignadosServiceImpl) {
		super();
	    this.res = res;
		this.parametros = parametros;
		this.iInterOperabilidadService = iInterOperabilidadService;
		this.mensaje1=mensaje1;
		this.mensaje2=mensaje2;
		this.clienteWeb=clienteWeb;
		this.banderaResp=banderaResp;

		this.recursosAsignadosServiceImpl = recursosAsignadosServiceImpl;
	}

	@Override
	public void run() {
		logger.info("FechaHoraRecibir en MS-Recurso-Asignado MANDA ITOP:"+parametros.getFolio() +"::"+ LocalDateTime.now().toString() );
		logger.info("MENSAJE1 MANDA ITOP:"+mensaje1 );
		logger.info("MENSAJE2 MANDA ITOP:"+mensaje2 );
		String respuesta = "";
		try { 
			

			logger.info("MANDAR MENSAJE CONFIRMA?"+banderaResp );
			
			
			
			if (parametros.getUuidOrigen()==null) {
			InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(parametros.getIdRecurso(),
					parametros.getIdEvento(), parametros.getIdInstAsignada(), parametros.getUuid(),
					parametros.getUuidOrigen(), null, null, null);
			
			json.setIdRecursoAsignado(res.getID_RECURSO_ASG());
			ResponseEntity<String> response = this.iInterOperabilidadService.notificarInteroperavilidadCaminoEvento(json);
			

			System.out.println("vvvvvvvvvvvRESPONSE ITOP SAVE CAMINO EVENTOvvvvvvvvvvvvvv");
			System.out.println(response.getBody());
			System.out.println(response.getStatusCodeValue());
			System.out.println(res.getID_RECURSO_ASG());
			
			
			ResponseMovimientosRecursoDto movItop = new ResponseMovimientosRecursoDto();
			
			if(response.getBody()!= null) {
			
				String resItop= response.getBody();
				int beginRes = resItop .indexOf("{");
				int endRes = resItop .lastIndexOf("}") + 1;
	
				resItop = resItop.substring(beginRes, endRes);
				  movItop =  new Gson().fromJson(resItop, ResponseMovimientosRecursoDto.class);
				
			}
			
			if(banderaResp) {

				
				FormConfirmaMovimientoRecDTO params = new FormConfirmaMovimientoRecDTO(); 
				params.setConfirmaRecurso("FALSE");		
				
				if(response.getStatusCodeValue()==200|| (movItop.getCodigoInternoORDS() == null) )
					params.setConfirmaRecurso("TRUE");
							
				params.setIdRecursoAsignado(res.getID_RECURSO_ASG());
				
				ResponseEntity<String> respConfirma=this.recursosAsignadosServiceImpl.confirmaMovimiento(params);


				String responseStr = respConfirma.getBody();
				int begin = responseStr.indexOf("{");
				int end = responseStr.lastIndexOf("}") + 1;

				responseStr = responseStr.substring(begin, end);
				ResponseConfirmaMovRecursoDTO respMovDto = new Gson().fromJson(responseStr, ResponseConfirmaMovRecursoDTO.class);
	            reenviaWSConfirmaciones(   mensaje1,   mensaje2,   res ,respMovDto , params.getConfirmaRecurso(),movItop);
 
			}
			
			
			logger.info("FechaHoraTermina en MS-Recurso-Asignado RESPUESTA ITOP:"+parametros.getFolio() +"::"+ LocalDateTime.now().toString() );
			//MensajeDTO mensajeDTO =  new Gson().fromJson(response, MensajeDTO.class);

			 }
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	

	public String guardaMensaje(String mensaje ) {
		
		
		return null;
		
	}
	
	public void reenviaWSConfirmaciones( String mensaje1, String mensaje2, ResponseMovimientosRecursoDto resp,ResponseConfirmaMovRecursoDTO respMov, String banderaConfirma, ResponseMovimientosRecursoDto resItop) {
		
		Gson gs = new Gson(); 
		
		System.out.println("mensaje1:"+mensaje1);
		System.out.println("mensaje2:"+mensaje2);
		System.out.println("ResponseMovimientosRecursoDto:"+new Gson().toJson(resp));
		System.out.println("ResponseConfirmaMovRecursoDTO:"+new Gson().toJson(respMov));
		System.out.println("ResponseMovimientosRecursoDto:"+new Gson().toJson(resItop));

		MensajeWs m1 = gs.fromJson(mensaje1, MensajeWs.class);
		MensajeWs m2 = gs.fromJson(mensaje2, MensajeWs.class);

		Mensaje mensajeInterno1 = m1.getMensaje();
		Mensaje mensajeInterno2 = m2.getMensaje();
		 
		mensajeInterno1.setBanderaConfirmado(true); 		
		mensajeInterno1.setCodigoColor(respMov.getCODIGO_COLOR());
		 

		mensajeInterno2.setBanderaConfirmado(true);
		
		if(banderaConfirma.equals("FALSE") ) {

			mensajeInterno1.setBanderaConfirmado(false);
			mensajeInterno2.setBanderaConfirmado(false);
			
			mensajeInterno1.setCodigoInternoError(resItop.getCodigoInternoORDS()==null? "9999" :  resItop.getCodigoInternoORDS() );
			mensajeInterno1.setDescripcionMensajeError(resItop.getMensajeORDS()==null? "ERROR NO CONTROLADO": resItop.getMensajeORDS());
			
			if(respMov.getNOM_MOVIMIENTO().equals("LIBRE_O_DISPONIBLE")) {  
					
				mensajeInterno1.setDescripcion(respMov.getDESC_MOVIMIENTO());
				mensajeInterno2.setTipoAccion("ELIMINAR-RECURSO");
			}
			else {
				mensajeInterno1.setCodigoInternoError(resItop.getCodigoInternoORDS()==null? "-1" :  resItop.getCodigoInternoORDS() );
				mensajeInterno1.setDescripcionMensajeError(resItop.getMensajeORDS()==null? "CONFIRMADO SIN RESPUESTA EN OTRO CENTRO": resItop.getMensajeORDS());
				
				mensajeInterno1.setDescripcion(respMov.getDESC_MOVIMIENTO());
				
			}
			
		} 
		
		
		/*if(resItop.getCodigoInternoORDS()==null) {
			
			System.out.println("Entra CodigoInternoORDS en null");
			mensajeInterno1.setCodigoInternoError(resItop.getCodigoInternoORDS()==null? "-1" :  resItop.getCodigoInternoORDS() );
			mensajeInterno1.setDescripcionMensajeError(resItop.getMensajeORDS()==null? "SIN RESPUESTA EN OTRO CENTRO": resItop.getMensajeORDS());
						
		}*/
		

		m1.setMensaje(mensajeInterno1);
		m2.setMensaje(mensajeInterno2);

		logger.info("Se reenviaran los siguientes mensajes:");
		logger.info("m1:"+gs.toJson(m1) );
		logger.info("m2:"+gs.toJson(m2) );
		 
		try {
			this.recursosAsignadosServiceImpl.enviaMensajeWS(gs.toJson(m1), resp);
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			this.recursosAsignadosServiceImpl.enviaMensajeWS(gs.toJson(m2), null);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void reenviaMensajeWsRecursoConfirma(String mensaje ) {
		
		MensajeWs msws = new Gson().fromJson(mensaje, MensajeWs.class);
		
		this.clienteWeb.enviaMensajeWS(msws);
		 
	}

}
