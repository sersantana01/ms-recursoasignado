package com.promad.recursoasignado.multitasks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.FormConfirmaMovimientoRecDTO;
import com.promad.recursoasignado.dto.ResponseConfirmaMovRecursoDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.dto.ws.Mensaje;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.form.FormUpdateLlegadaRecAsignado;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.RecursosAsignadosAccionesServiceImpl;
import com.promad.recursoasignado.service.RecursosAsignadosServiceImpl;

public class LlegaRecursoEventoInterop extends Thread {

 
	private RecursosAsignadosServiceImpl recursosAsignadosServiceImpl;
	
	private ResponseMovimientosRecursoDto res;

	private IInterOperabilidadService iInterOperabilidadService;

	private FormUpdateLlegadaRecAsignado parametros;

	private String mensaje1;
	private String mensaje2;
	private ClienteWeb clienteWeb;
	private Boolean banderaResp;

	private Boolean llamdaRondaRec;

	private RecursosAsignadosAccionesServiceImpl recursosAsignadosAccionesServiceImpl;

	public LlegaRecursoEventoInterop(ResponseMovimientosRecursoDto res,
			IInterOperabilidadService iInterOperabilidadService, FormUpdateLlegadaRecAsignado parametros, String mensaje1, String mensaje2, ClienteWeb clienteWeb,Boolean banderaResp,
			RecursosAsignadosAccionesServiceImpl recursosAsignadosAccionesServiceImpl, Boolean llamdaRondaRec,RecursosAsignadosServiceImpl recursosAsignadosServiceImpl) {
		super();
		this.res = res;
		this.iInterOperabilidadService = iInterOperabilidadService;
		this.parametros = parametros;

		this.llamdaRondaRec = (llamdaRondaRec == null)?false:llamdaRondaRec;
		this.mensaje1=mensaje1;
		this.mensaje2=mensaje2;
		this.clienteWeb=clienteWeb;
		this.banderaResp=banderaResp;
		this.recursosAsignadosAccionesServiceImpl= recursosAsignadosAccionesServiceImpl;
		this.recursosAsignadosServiceImpl =recursosAsignadosServiceImpl;
	}

	@Override
	public void run() {
		try {

			if (parametros.getUuidOrigen()==null) {
				
				System.out.println("###### >>>>>>>>>>>>>>>>>>>>> ENVIANDO ITOP LLEGADA EVENTO <<<<<<<<<<< ##### ");
				System.out.println("!!!!!! UUID ORIGEN: "+parametros.getUuidOrigen()); 
				  
				if(llamdaRondaRec) {
					
					System.out.println("... RECURSO POR LLAMADA RONDA ...");
					
					try {
						LlegaRecursoEventoInterop.sleep(30000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					
					System.out.println("##################### Before to Sleep 30 seconds ..... "); 
					
				}

				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(parametros.getIdRecurso(),
						parametros.getIdEvento(), parametros.getIdInstAsignada(), parametros.getUuid(),
						parametros.getUuidOrigen(), null, null, null);
				json.setDeleteIncidente(parametros.getDeleteIncidente());

				json.setIdRecursoAsignado(res.getID_RECURSO_ASG());
				
				System.out.println("#### <<<<<<<<< JSON ANTES DE NOTIFICAR ITOP LLEGADA EVENTO "+ new Gson().toJson(json));
				ResponseEntity<String> response = this.iInterOperabilidadService.notificarInteroperavilidadLlegadaEvento(json);
				System.out.println("vvvvvvvvvvvRESPONSE ITOP LLEGADA  EVENTOvvvvvvvvvvvvvv");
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
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	

	public void reenviaWSConfirmaciones( String mensaje1, String mensaje2, ResponseMovimientosRecursoDto resp,ResponseConfirmaMovRecursoDTO respMov, String banderaConfirma,ResponseMovimientosRecursoDto resItop) {
		
		Gson gs = new Gson();


		System.out.println("veredicto de recurso:"+banderaConfirma);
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
		
		//mensajeInterno2.setBanderaConfirmado(true);

		m1.setMensaje(mensajeInterno1);
		m2.setMensaje(mensajeInterno2);
		
		

		System.out.println("Se reenviaran los siguientes mensajes:");
		System.out.println("m1:"+gs.toJson(m1) );
		System.out.println("m2:"+gs.toJson(m2) );
		 
		try {
			this.recursosAsignadosAccionesServiceImpl.enviaMensajeWS(gs.toJson(m1), resp);
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			this.recursosAsignadosAccionesServiceImpl.enviaMensajeWS(gs.toJson(m2), null);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
