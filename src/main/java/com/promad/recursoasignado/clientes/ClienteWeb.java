package com.promad.recursoasignado.clientes;

import java.time.Duration;

import java.util.ArrayList;
import java.util.List;

import org.json.*; 
import org.slf4j.Logger;
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.promad.recursoasignado.dto.FormSaveEvento;
import com.promad.recursoasignado.dto.JsonMergeDto;
import com.promad.recursoasignado.dto.NotificacionEstatusUnidadSiga;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.ResponseErroresControladosBDDTO;
import com.promad.recursoasignado.dto.SigaDataDto;
import com.promad.recursoasignado.dto.UnidadAtencionDTO;
import com.promad.recursoasignado.dto.eventoronda.EventoPantallaRondaDTO;
import com.promad.recursoasignado.dto.ws.MensajeCancelaEvento;
import com.promad.recursoasignado.dto.ws.MensajeSaveEventoceoWs;
import com.promad.recursoasignado.dto.ws.MensajeWs;
import com.promad.recursoasignado.dto.ws.MensajeWsLiberarRecursoAntesERE;
import com.promad.recursoasignado.dto.ws.MensajeWsLiberarRecursoAntesMR;
import com.promad.recursoasignado.dto.ws.MensajeWsLlamadaRondaMR;
import com.promad.recursoasignado.dto.ws.MensajeWsLlamadaRondaRA;
import com.promad.recursoasignado.form.FormGetParamsBDDTO;

import reactor.core.publisher.Mono;

@Service
public class ClienteWeb {

	private Logger logger = LoggerFactory.getLogger(ClienteWeb.class);
   
	@Value("${nombre.paquete.catalogo}")
    private String catalogo;
    
    @Value("${nombre.store.procedure.cat_parametros_sistema}")
    private String cat_parametros_sistema;

    @Value("${spring.application.name}")
    private String nombreMS;
    
    @Value("${url.cad.estatusunidadSiga}")
    private String urlNotifiEstatusUnidadSiga;
    
    @Value("$activar.notificarEstatusUnidad}")
    private String notificarEstatusUnidad;

	private final String msqServiceUrl;
	private final String mscqServiceUrl;
	private final String msqServiceUrlBody;
	private final String mscqServiceUrlBody;
	private final String mscqServiceUrlORDS;
	private final String websocketUrl;
	private final String cadEstatusUnidadUrl;
	private final WebClient.Builder webClientBuilder;
	private WebClient webClient;
	private final String sigaZpServiceUrl;
	private final int msDataQServiceTimeoutSec;
	private final String websocketUrlDescEvnt;
	private final String llamadaReal;

	public ClienteWeb(WebClient.Builder webClientBuilder,
			@Value("${app.product-service.timeoutSec}") int msDataQServiceTimeoutSec,
			@Value("${url.micro.msdataq}") String msqServiceUrl, 
			@Value("${url.micro.msdataqbody}") String msqServiceUrlBody, 
			@Value("${url.micro.msdatacqords}") String mscqServiceUrlORDS, 
			
			@Value("${url.micro.msdatacqbody}") String mscqServiceUrlBody, @Value("${url.websocket.movrecurso}") String wsUrl,
			@Value("${url.sigazps}") String sigaZpServiceUrl,
			@Value("${url.micro.msdatacq}") String mscqServiceUrl, 
			@Value("${url.cad.estatusunidad}") String cadEstatusUnidadUrl,
			@Value("${url.llamadaReal}") String llamadaReal,
			@Value("${url.websocket.descevento}") String wsUrlDescEvnt,
			@Value("${url.cad.estatusunidadSiga}") String notifiEstatusUnidadSiga,
			@Value("$Activar.notificarEstatusUnidad}") String notificarEstatusUnidad	) {
		this.webClientBuilder = webClientBuilder;
		this.msDataQServiceTimeoutSec = msDataQServiceTimeoutSec;
		this.mscqServiceUrl = mscqServiceUrl;
		this.websocketUrl = wsUrl;
		this.msqServiceUrl = msqServiceUrl;
		this.sigaZpServiceUrl = sigaZpServiceUrl;
		this.mscqServiceUrlBody = mscqServiceUrlBody;
		this.msqServiceUrlBody = msqServiceUrlBody;
		this.cadEstatusUnidadUrl = cadEstatusUnidadUrl;
		this.websocketUrlDescEvnt = wsUrlDescEvnt;
		this.mscqServiceUrlORDS=mscqServiceUrlORDS;
		this.llamadaReal = llamadaReal;
		this.urlNotifiEstatusUnidadSiga=urlNotifiEstatusUnidadSiga;
		this.notificarEstatusUnidad=notificarEstatusUnidad;

	}
	
	
	public String getRequestDataCQ(ParametrosDataDto parametrosData) {

		Mono<String> respuestaMono = getWebClient().post().uri(mscqServiceUrl)
			    .contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}
	public String getRequestDataCQBody(ParametrosDataDto parametrosData) {

		logger.info("###### URL CQBODY#####" + mscqServiceUrlBody);
		Mono<String> respuestaMono = getWebClient().post().uri(mscqServiceUrlBody)
			    .contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}
	
	
	public String getResponseORDS(Mono<ClientResponse>  responseORDS) {

		logger.info("###### getResponseORDS" );
		Object genericResponse=responseORDS .flatMap(response -> {  

	    	return response.bodyToMono(Object.class) ;
		}).block();
		 
		return new Gson().toJson(genericResponse)  ;

	}
	
	@SuppressWarnings("unchecked")
	public Mono<ResponseEntity<String>>  getResponseEntity(Mono<ClientResponse>  responseORDS) throws JSONException {

		logger.info("###### getResponseEntity" );
		 	 
		ClientResponse cliresp = responseORDS.block();
		
		HttpStatus status = cliresp.statusCode();
		
		//HttpStatus status = HttpStatus.OK;
		
		Object genericResponse=cliresp.  bodyToMono(Object.class).map(respBody -> {return new Gson().toJson(respBody);}) .block();
		
		/*Object genericResponse=cliresp .flatMap(response -> {  

	    	return response.bodyToMono(Object.class) ;
		}).block();*/ 

		logger.info( new Gson().toJson(genericResponse));
		HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
		
		ResponseEntity<String> re=new ResponseEntity( genericResponse, headers, status);
		
		 return Mono.just(re)    ;
	
    }
	
	
 
		public Mono<String>  getParamsBD(FormGetParamsBDDTO parametros) throws Exception {
			 
			String json = null;
	
			try {
	            ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
	            parametrosDataDTO.setNombrePaquete(catalogo);
	            parametrosDataDTO.setNombreStoreProcedure(cat_parametros_sistema);
	            parametrosDataDTO.setNombreMs(nombreMS); 
	            List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>(); 
	             
	            listaParametros.add(getParametro("clave", "String", parametros.getClave())); 
	        	
	            parametrosDataDTO.setParam(listaParametros); 
	            json = this.getRequestDataQ(parametrosDataDTO);
	            
	        } catch (Exception e) {
	            throw new Exception();
	        }
	        if(json==null) {
				return null;
			}else {
				return Mono.just(json);
			}
		}
	
	    private ParametrosDto getParametro(String nombreParametro, String tipo, Object valor) {
	        ParametrosDto parametro = new ParametrosDto(nombreParametro, tipo, valor);
	        return parametro;
	    }

	
	
	public Mono<ClientResponse>  getRequestDataORDSCQ(ParametrosDataDto parametrosData) {
	
		
		logger.info("###### URL CQ ORDS#####" +mscqServiceUrlORDS);
		Mono<ClientResponse> respuestaMono = getWebClient().post().uri(mscqServiceUrlORDS)
			    .contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON)
				.syncBody(parametrosData) 
				.exchange()	
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));
		logger.info("ANTES DE SALIR");
		return respuestaMono;

	}
	
	public String getRequestDataSIGAZp(SigaDataDto parametrosData) {
		logger.info("URL SIGA => " + this.sigaZpServiceUrl);
		logger.info("Request => " + new Gson().toJson(parametrosData));

		Mono<String> respuestaMono = getWebClient().post().uri(sigaZpServiceUrl).contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}
	public String getRequestDataQBody(ParametrosDataDto parametrosData) {

		logger.info("###### URL QBODY#####" + msqServiceUrlBody);
		Mono<String> respuestaMono = getWebClient().post().uri(msqServiceUrlBody)
			    .contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}

	public String enviaMensajeWS(MensajeWs parametrosData) {

		logger.info("###### URL WEBSOCKET#####" + websocketUrl);

		Mono<String> respuestaMono = getWebClient().post().uri(websocketUrl)
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}
	
	public String enviaMensajeLllamadaRondaMRWS(MensajeWsLlamadaRondaMR parametrosData) {

		logger.info("###### LLAMDA RONDA EN WS #####");
		logger.info("###### URL WEBSOCKET#####" + websocketUrl);

		Mono<String> respuestaMono = getWebClient().post().uri(websocketUrl)
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}
	
	public String enviaMensajeLllamadaRondaRAWS(MensajeWsLlamadaRondaRA parametrosData) {

		logger.info("###### URL WEBSOCKET#####" + websocketUrl);

		Mono<String> respuestaMono = getWebClient().post().uri(websocketUrl)
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}
	
	public String enviaMensajeLiberarAntesWS(MensajeWsLiberarRecursoAntesERE parametrosData) {

		logger.info("###### URL WEBSOCKET#####" + websocketUrl);

		Mono<String> respuestaMono = getWebClient().post().uri(websocketUrl)
				.header("jsonDatos", parametrosData.toString()).contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}
	
	public String enviaMensajeLiberarAntesWSMR(MensajeWsLiberarRecursoAntesMR parametrosData) {

		logger.info("###### URL WEBSOCKET#####" + websocketUrl);

		Mono<String> respuestaMono = getWebClient().post().uri(websocketUrl)
				.header("jsonDatos", parametrosData.toString()).contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}

	public String enviaMensajeSaveEventoWS(MensajeSaveEventoceoWs parametrosData) {

		logger.info(" ====!!!! URL WS LLAMADA RONDA SAVE EVENTO ==!! "+ websocketUrlDescEvnt);
		logger.info("###### URL WEBSOCKET#####" + websocketUrlDescEvnt);

		Mono<String> respuestaMono = getWebClient().post().uri(websocketUrlDescEvnt)
				.header("jsonDatos", parametrosData.toString()).contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class)/*.log()*/
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}
	
	public String enviaMensajeCancelaEventoWS(MensajeCancelaEvento parametrosData) {

		logger.info(" ====!!!! URL WS LLAMADA RONDA SAVE EVENTO ==!! "+ websocketUrlDescEvnt);
		logger.info("###### URL WEBSOCKET#####" + websocketUrlDescEvnt);

		Mono<String> respuestaMono = getWebClient().post().uri(websocketUrlDescEvnt)
				.header("jsonDatos", parametrosData.toString()).contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class)/*.log()*/
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}


	public String getRequestDataQ(ParametrosDataDto parametrosData) {

		Mono<String> respuestaMono = getWebClient().post().uri(msqServiceUrl)
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class)
				// .log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();

	}

	public String getRequestDataVariable(String parametrosData, String uri) {

		Mono<String> respuestaMono = getWebClient().post().uri(uri)
				// .header("jsonDatos", parametrosData.toString())
				.contentType(MediaType.APPLICATION_JSON_UTF8).accept(MediaType.APPLICATION_JSON_UTF8)
				.syncBody(parametrosData).retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();
	}
	
	public String getRequestCadEstatusUnidadAtencionDTO(UnidadAtencionDTO parametrosData) {
		logger.info("URL ESTATUS UNIDAD PUSH => " + this.cadEstatusUnidadUrl);
		logger.info("Request => " + new Gson().toJson(parametrosData));

		Mono<String> respuestaMono = getWebClient().post().uri(cadEstatusUnidadUrl).contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).syncBody(parametrosData).retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));

		return respuestaMono.block();
	}
	
	public String savEventoLlamadaReal(FormSaveEvento evento) {
		logger.info("*********LLAMADA REAL ******* " + new Gson().toJson(evento) + "\n "
				+ llamadaReal);

		Mono<String> respuestaMono = getWebClient().post()
				.uri(llamadaReal)
				.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).syncBody(evento)
				.retrieve().bodyToMono(String.class).log()
				.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
				.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));
		return respuestaMono.block();
	}

	private WebClient getWebClient() {
		if (webClient == null) {
			webClient = webClientBuilder.build();
		}
		return webClient;
	}

	private Throwable handleException(Throwable ex) {

		if (!(ex instanceof WebClientResponseException)) {
			logger.warn("Got a unexpected error: {}, will rethrow it", ex.toString());
			return ex;
		}

		WebClientResponseException wcre = (WebClientResponseException) ex;

		switch (wcre.getStatusCode()) {

		case NOT_FOUND:
			logger.warn("Error", wcre.getStatusCode());
			// return new Exception(getErrorMessage(wcre));

		case UNPROCESSABLE_ENTITY:
			logger.warn("Error", wcre.getStatusCode());
			// return new Exception(getErrorMessage(wcre));

		default:
			logger.warn("Error invocaicon", wcre.getMessage());
			logger.warn("Got a unexpected HTTP error: {}, will rethrow it", wcre.getStatusCode());
			logger.warn("Error body: {}", wcre.getResponseBodyAsString());
			return ex;
		}
	}


	public String notificarSigaEstatusUnidad(NotificacionEstatusUnidadSiga notificacionEstatusUnidadSiga) {
		
		String respuesta="";
		logger.info(" ====!!!! Notificar estatus unidad a SIGA Estatus"+this.notificarEstatusUnidad+"URL::"+   this.urlNotifiEstatusUnidadSiga );
		
		logger.info("###### JSONN Estaus unidad SIGA #####" + new Gson().toJson(notificacionEstatusUnidadSiga));
		
		//if(this.notificarEstatusUnidad.equalsIgnoreCase("TRUE")) {
		if(true) {
			try {
			Mono<String> respuestaMono = getWebClient().post().uri(this.urlNotifiEstatusUnidadSiga)
				    .contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON).
					syncBody(new Gson().toJson(notificacionEstatusUnidadSiga)).retrieve().bodyToMono(String.class).log()
					//body(BodyInserters.fromObject(notificacionEstatusUnidadSiga)).retrieve().bodyToMono(String.class).log()				
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex))
					.timeout(Duration.ofSeconds(msDataQServiceTimeoutSec));
	
			respuesta =respuestaMono.block();
			
			logger.info("######  REspuesta  Estaus unidad SIGA #####" +respuesta);
			
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
		
		return respuesta;
		
	}

}
