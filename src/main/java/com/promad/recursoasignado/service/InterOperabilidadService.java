package com.promad.recursoasignado.service;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.EntradaSalidaInstitucionesDTO;
import com.promad.recursoasignado.dto.NotificacionEstatusUnidadSiga;
import com.promad.recursoasignado.dto.ParametrosDataDto;
import com.promad.recursoasignado.dto.ParametrosDto;
import com.promad.recursoasignado.dto.RecursoIncidenteNoAtendidoDTO;
import com.promad.recursoasignado.dto.ResponseDetalleRecursoEventoDTO;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.codec.DecodingException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
@PropertySource("classpath:application.properties")
public class InterOperabilidadService implements IInterOperabilidadService {

	private Logger logger = LoggerFactory.getLogger(InterOperabilidadService.class);

	private final WebClient.Builder webClientBuilder;
	private WebClient webClient;
	private final int TimeoutSec;
	private final String interoperabilidadServiceUrl;

	@Value("${spring.application.name}")
	private String nombreMS;

	@Value("${nombre.paquete.interoperabilidad}")
	private String paqueteInteroperabilidad;

	@Value("${nombre.store.procedure.mov_camino_evento}")
	private String storeMovCaminoEvento;
	@Value("${app.product-service.timeoutSec}")
	private String msDataQServiceTimeoutSec;

	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;
	@Value("${nombre.paquete.despacho}")
	private String despacho;

	
	
	@Autowired
	ClienteWeb clienteWeb;

	@Autowired
	public InterOperabilidadService(WebClient.Builder webClientBuilder,
			@Value("${app.product-service.timeoutSec}") int TimeoutSec,
			@Value("${url.micro.interoperabilidad}") String interoperabilidadServiceUrl) {
		this.webClientBuilder = webClientBuilder;
		this.TimeoutSec = TimeoutSec;
		this.interoperabilidadServiceUrl = interoperabilidadServiceUrl;
	}

	@Override
	public InterRecurso obtenerObjetoInter(String idRecurso, String idEvento, String idInstitucionAsignada, String uuid,
			String uuidOrigen, String idDetenidoLesionadoInst, String id, String idRecursoAsignado) {
		InterRecurso interRecurso = new InterRecurso();
		interRecurso.setIdRecurso(idRecurso);
		interRecurso.setIdEvento(idEvento);
		interRecurso.setIdInstitucionAsignada(idInstitucionAsignada);
		interRecurso.setUuid(uuid);
		interRecurso.setUuidOrigen(uuidOrigen);
		interRecurso.setIdDetenidoLesionadoInst(idDetenidoLesionadoInst);
		interRecurso.setId(id);
		interRecurso.setIdRecursoAsignado(idRecursoAsignado);
		
		
		return interRecurso;
	}
	@Override
	public InterRecurso obtenerObjetoInter(String idRecurso, String idEvento, String idInstitucionAsignada, String uuid,
			String uuidOrigen, String idDetenidoLesionadoInst, String id, String idRecursoAsignado, String parteInformativo,String fecha) {
		InterRecurso interRecurso = new InterRecurso();
		interRecurso.setIdRecurso(idRecurso);
		interRecurso.setIdEvento(idEvento);
		interRecurso.setIdInstitucionAsignada(idInstitucionAsignada);
		interRecurso.setUuid(uuid);
		interRecurso.setUuidOrigen(uuidOrigen);
		interRecurso.setIdDetenidoLesionadoInst(idDetenidoLesionadoInst);
		interRecurso.setId(id);
		interRecurso.setIdRecursoAsignado(idRecursoAsignado);
		interRecurso.setParteInformativo(parteInformativo);
		interRecurso.setFecha(fecha);
	
		return interRecurso;
	}

	@Override
	public String obtenerInstAsignadasDespachador(String idRecurso, String idInstAsignada, String idEvento,
			String uuid) {
		String json = null;
		try {
			ParametrosDataDto parametrosData = new ParametrosDataDto();
			parametrosData.setNombrePaquete(paqueteInteroperabilidad);
			parametrosData.setNombreStoreProcedure(storeMovCaminoEvento);
			parametrosData.setNombreMs(nombreMS);
			List<ParametrosDto> listParametro = new ArrayList<ParametrosDto>();
			listParametro.add(getParametro("idrecurso", idRecurso));
			listParametro.add(getParametro("idinstitucionasignada", idInstAsignada));
			listParametro.add(getParametro("idevento", idEvento));
			listParametro.add(getParametro("uuid", uuid));
			parametrosData.setParam(listParametro);
			String response = clienteWeb.getRequestDataQ(parametrosData);
			JsonParser parser = new JsonParser();
			JsonElement jsonTree = parser.parse(response);
			JsonObject jsonObject = jsonTree.getAsJsonObject();
			JsonElement items = jsonObject.get("items");
			if (items.getAsJsonArray().size() > 0) {
				json = new Gson().toJson(items.getAsJsonArray());
			}
		} catch (Exception e) {

			throw new ExceptionRecursosAsignados(e.getMessage(), "004");

		}

		if (json == null) {
			return null;
		} else {
			return json;
		}

	}

	@Override
	//@Async
	public ResponseEntity<String> notificarInteroperavilidadCaminoEvento(Object jsonFormPersona) {
		Mono<ClientResponse> respuestaMono = null; 
		try {
				logger.info(
						"URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/asignarRecursoCaminoEvento"
				      + "Dato => " + new Gson().toJson(jsonFormPersona));
				respuestaMono =  getWebClient().post().uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/asignarRecursoCaminoEvento")
					    .contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.syncBody(jsonFormPersona) 
						.exchange()	
						.timeout(Duration.ofSeconds(Long.parseLong(msDataQServiceTimeoutSec)));
			//	logger.info("Respuesta => " + respuestaMono.block());
			} catch (Exception e) {
			e.printStackTrace();
			} 
	
			ClientResponse cliresp = respuestaMono.block();
			
			HttpStatus status = cliresp.statusCode(); 
			List<String> contentType = cliresp.headers().asHttpHeaders().getValuesAsList("Content-Type"); 
			
			String tipoContent=contentType.get(0); 
			

			logger.info( "TIPO CONTENT:>"+tipoContent);
			
			Object genericResponse=null;
			try {
				
				
				  genericResponse=cliresp.  bodyToMono(Object.class).map(respBody -> {

						logger.error( "RESP BODY");

						logger.error( respBody.toString());

					  
					  try {
						  
						  new Gson().toJson(respBody);

						  
						  return new Gson().toJson(respBody);
					  }
					  
					  catch( DecodingException de) {
						  
							logger.error( "DECODING INSIDE EXCEPTION-------------------------");

					       return  (respBody);
							
						} 
				  
				  }) .block();
			}  
			catch (Exception e) {
				// TODO: handle exception
				
				e.printStackTrace();
			    genericResponse="{}";
				
			}
			
		
			 


			logger.info( "  CONTENT:>"+genericResponse.toString());
			
			//logger.info( new Gson().toJson(genericResponse));
			HttpHeaders headers = new HttpHeaders();
		    headers.setContentType(MediaType.APPLICATION_JSON);
			
			ResponseEntity<String> re=new ResponseEntity( genericResponse, headers, status);			 
		
		return re;
	}

	@Override
	//@Async
	public ResponseEntity<String> notificarInteroperavilidadLlegadaEvento(Object jsonFormPersona) {
		Mono<ClientResponse> respuestaMono = null; 
		try {
			logger.info(
					"URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/llegadaEventoRecursoEvento"
							+ "Dato => " + new Gson().toJson(jsonFormPersona));
		   respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/llegadaEventoRecursoEvento")
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormPersona) 
					.exchange()	
					.timeout(Duration.ofSeconds(Long.parseLong(msDataQServiceTimeoutSec)));
		} catch (Exception e) {
			e.printStackTrace();
		}
		ClientResponse cliresp = respuestaMono.block();
		
		HttpStatus status = cliresp.statusCode(); 
		
		Object genericResponse=cliresp.  bodyToMono(Object.class).map(respBody -> {return new Gson().toJson(respBody);}) .block();
		 
		logger.info( new Gson().toJson(genericResponse));
		HttpHeaders headers = new HttpHeaders();
	    headers.setContentType(MediaType.APPLICATION_JSON);
		
		ResponseEntity<String> re=new ResponseEntity( genericResponse, headers, status);			 
	
	return re;
	}

	@Override
	@Async
	public void notificarInteroperavilidadRetiroEvento(Object jsonFormPersona) {
		try {
			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/retiroRecursoEvento"
					+ "Dato => " + new Gson().toJson(jsonFormPersona)   );
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/retiroRecursoEvento")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormPersona).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperabilidadDetenidoEvento(Object detenidoEvento) {
		try {
			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveDetenidosEvento"
					+ "Dato => " + detenidoEvento.toString());
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveDetenidosEvento")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).syncBody(detenidoEvento)
					.retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperabilidadDetenidosDetalle(Object detenidoDetalle) {
		try {
			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveDetenidosDetalle"
					+ "Dato => " + detenidoDetalle.toString());
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveDetenidosDetalle")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(detenidoDetalle).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperabilidadMuertoEvento(Object detenidoEvento) {
		try {
			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveMuertosEvento"
					+ "Dato => " + new Gson().toJson(detenidoEvento) );
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveMuertosEvento")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).syncBody(detenidoEvento)
					.retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperabilidadMuertoDetalle(Object detenidoDetalle) {
		try {
			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveMuertoDetalle"
					+ "Dato => " +  new Gson().toJson(detenidoDetalle ));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveMuertoDetalle")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(detenidoDetalle).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperabilidadLesionadoEvento(Object lesionadoEvento) {
		try {
			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveLesionadosEvento"
					+ "Dato => " +  new Gson().toJson(lesionadoEvento ));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveLesionadosEvento")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(lesionadoEvento).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperabilidadLesionadoDetalle(Object lesionadoDetalle) {
		try {
			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveLesionadosDetalle"
					+ "Dato => " +  new Gson().toJson(lesionadoDetalle ));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/saveLesionadosDetalle")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(lesionadoDetalle).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperabilidadRazonamientoInstitucion(Object lesionadoDetalle) {
		try {
			logger.info("URL => " + interoperabilidadServiceUrl
					+ "/api/enviarInteroperabilidad/insertRazonamientoInstitucion" + "Dato => "
					+  new Gson().toJson(lesionadoDetalle ));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/insertRazonamientoInstitucion")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(lesionadoDetalle).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperavilidadCancelarRecurso(Object jsonFormPersona) {
		try {

			logger.info(
					"URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/liberarRecursoAntesDeLlegar"
							+ "Dato => " + new Gson().toJson(jsonFormPersona));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/liberarRecursoAntesDeLlegar")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormPersona).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperavilidadAgregarEstatusRecurso(Object jsonFormPersona) {
		try {
			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/agregarEstatusRecurso"
					+ "Dato => " + new Gson().toJson(jsonFormPersona));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/agregarEstatusRecurso")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormPersona).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperavilidadRevisionRecurso(Object jsonFormPersona) {
		try {
			logger.info(
					"URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/revisionRecurso-insertar "
							+ "Dato => " + new Gson().toJson(jsonFormPersona));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/revisionRecurso-insertar")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormPersona).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperavilidadSalidaPuntoFijo(Object jsonFormPersona) {
		try {

			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/liberarRecursoPuntoFijo"
					+ "Dato => " + new Gson().toJson(jsonFormPersona));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/liberarRecursoPuntoFijo")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormPersona).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperavilidadCerrarRevisionRecurso(Object jsonFormPersona) {
		try {

			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/cerrarRevisionRecurso "
					+ "Dato => " + new Gson().toJson(jsonFormPersona));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/cerrarRevisionRecurso")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormPersona).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperavilidadInactivoTemporamente(Object jsonFormPersona) {
		try {

			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/setInactivoRecurso "
					+ "Dato => " + new Gson().toJson(jsonFormPersona));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/setInactivoRecurso")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormPersona).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperavilidadInactivoTemporamenteActualizar(Object jsonFormPersona) {
		try {

			logger.info("URL => " + interoperabilidadServiceUrl
					+ "/api/enviarInteroperabilidad/inactivoTemporamente-actualizar " + "Dato => "
					+ new Gson().toJson(jsonFormPersona));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/inactivoTemporamente-actualizar")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormPersona).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void notificarInteroperavilidadActualizarRecursoEstatusTraslados(Object jsonFormPersona) {
		try {

			logger.info("URL => " + interoperabilidadServiceUrl
					+ "/api/enviarInteroperabilidad/actualizarRecursoEstatusTraslados" + "Dato => "
					+ new Gson().toJson(jsonFormPersona));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/actualizarRecursoEstatusTraslados")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormPersona).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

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

	private WebClient getWebClient() {
		if (webClient == null) {
			webClient = webClientBuilder.build();
		}
		return webClient;
	}

	private Throwable handleException(Throwable ex) {
		logger.info(ex.getMessage());

		if (!(ex instanceof WebClientResponseException)) {
			logger.warn("Got a unexpected error: {}, will rethrow it", ex.toString());
			return ex;
		}

		WebClientResponseException wcre = (WebClientResponseException) ex;

		switch (wcre.getStatusCode()) {

		case NOT_FOUND:
			// return new Exception(getErrorMessage(wcre));

		case UNPROCESSABLE_ENTITY:
			// return new Exception(getErrorMessage(wcre));

		default:
			logger.warn("Got a unexpected HTTP error: {}, will rethrow it", wcre.getStatusCode());
			logger.warn("Error body: {}", wcre.getResponseBodyAsString());
			return ex;
		}
	}

	@Override
	@Async
	public void notificarInteroperavilidadAsociados(Object jsonFormAsociados) {
		try {

			logger.info("URL => " + interoperabilidadServiceUrl
					+ "/api/enviarInteroperabilidadAsociados/enviarAsociadosEventos " + "Dato => "
					+ new Gson().toJson(jsonFormAsociados));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidadAsociados/enviarAsociadosEventos")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormAsociados).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {
			logger.error(
					"Ocurrio una excepcion al intentar comunicarse con el micro de Asociados en Interoperabilidad con el error: {}",
					e.getMessage());
		}
	}

	public void notificarCierreEvento(RecursoIncidenteNoAtendidoDTO dto) {

		if (dto.getUuidOrigen() == null) {

			try {

				logger.info("URL => " + interoperabilidadServiceUrl + "/api/interoperabilidad/enviarCancelarEvento "
						+ "Dato => " + new Gson().toJson(dto));
				Mono<String> respuestaMono = getWebClient().post()
						.uri(interoperabilidadServiceUrl + "/api/interoperabilidad/enviarCancelarEvento")
						.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).syncBody(dto)
						.retrieve().bodyToMono(String.class).log()
						.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
				logger.info("Respuesta => " + respuestaMono.block());
			} catch (Exception e) {
				logger.error(
						"Ocurrio una excepcion al intentar comunicarse con el micro de cancelar evento en Interoperabilidad con el error: {}",
						e.getMessage());
			}
		}

	}

	@Override
	@Async
	public void notificarInteroperavilidadMovimientoEnInstitucion(Object jsonFormPersona) {
		try {

			logger.info("URL => " + interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/movimientoEnInstitucion"
					+ "Dato => " + new Gson().toJson(jsonFormPersona));
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl + "/api/enviarInteroperabilidad/movimientoEnInstitucion")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(jsonFormPersona).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {

		}
	}

	@Override
	@Async
	public void entradaSalidaInstituciones(Object entradaSalidaInstituciones) {

		try {
			
			logger.info("====## DTO entradaSalidaInstituciones 0000====");
			logger.info(entradaSalidaInstituciones.toString());
			logger.info("====## otro Looooooooog ##========= ");
			logger.info("====## y otro Looooooooog ##========= " + entradaSalidaInstituciones.toString());
			logger.info(
					"====### idEstatus" + ((EntradaSalidaInstitucionesDTO) entradaSalidaInstituciones).toString());

			logger.info("DTooooooooooooooooooo" + new Gson().toJson(entradaSalidaInstituciones));
			
			logger.info("URL => " + interoperabilidadServiceUrl
					+ "/api/enviarInteroperabilidad/entradaSalidaInstitucionesActualizar" + "Dato => "
					+ entradaSalidaInstituciones.toString());
			Mono<String> respuestaMono = getWebClient().post()
					.uri(interoperabilidadServiceUrl
							+ "/api/enviarInteroperabilidad/entradaSalidaInstitucionesActualizar")
					.contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
					.syncBody(entradaSalidaInstituciones).retrieve().bodyToMono(String.class).log()
					.onErrorMap(WebClientResponseException.class, ex -> handleException(ex));
			logger.info("Respuesta => " + respuestaMono.block());
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	 public void notificarSigaEstusUnidad(String uudi, String idRecurso , String idEvento  ) {
	    	try {
	    		
	    		
	    		ParametrosDataDto parametrosDataDTO = new ParametrosDataDto();
				parametrosDataDTO.setNombrePaquete(despacho);
				parametrosDataDTO.setNombreStoreProcedure(detalle_recurso_evento);
				parametrosDataDTO.setNombreMs(nombreMS);
				List<ParametrosDto> listaParametros = new ArrayList<ParametrosDto>();
				listaParametros.add(getParametro("uuid", uudi));

				if (idRecurso!= null) {
					listaParametros.add(getParametro("id_evento",idEvento ));
				}
				if (idRecurso != null) {
					listaParametros.add(getParametro("id_recurso", idRecurso));
				}

				parametrosDataDTO.setParam(listaParametros);
				String jsonRespDetalleRecuEvento = clienteWeb.getRequestDataQ(parametrosDataDTO);

				ResponseDetalleRecursoEventoDTO respDetalleEventoDTO = new Gson()
						.fromJson(jsonRespDetalleRecuEvento, ResponseDetalleRecursoEventoDTO.class);

				String nombreRecurso=respDetalleEventoDTO.getRecurso().get(0).getNombre_recurso();
				String nombreTipoRecurso=respDetalleEventoDTO.getRecurso().get(0).getId_tipo_recurso()+"";
				
				String estatusRecurso=respDetalleEventoDTO.getRecurso().get(0).getDescripcion();
	    		
	    		NotificacionEstatusUnidadSiga notificacionEstatusUnidadSiga = new NotificacionEstatusUnidadSiga
						(uudi, 
						 idRecurso, 
						 nombreRecurso, 
						 "PICKUP", 
						 nombreTipoRecurso,
						 estatusRecurso);
	    		
	    		//gger.info("PARA NOTIF PUSH Estaus EN SIGA : "+new Gson().toJson(notificacionEstatusUnidadSiga));
	    		clienteWeb.notificarSigaEstatusUnidad (notificacionEstatusUnidadSiga);
				
			}catch(Exception e) {
				
			}

	    }
}
