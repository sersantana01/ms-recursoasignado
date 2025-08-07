package com.promad.recursoasignado.controller;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ResponseErroresControladosBDDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.form.FormGetEstatusRecurso;
import com.promad.recursoasignado.form.FormUpdateLlegadaInstitucion;
import com.promad.recursoasignado.form.FormUpdateLlegadaRecAsignado;
import com.promad.recursoasignado.form.FormUpdateSiguienteEstatusRecursoAsignado;
import com.promad.recursoasignado.form.MapValidarFormRecursoAsigService;
import com.promad.recursoasignado.multitasks.LlegaRecursoEventoInterop;
import com.promad.recursoasignado.multitasks.LlegaRecursoEventoMessage;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.RecursosAsignadosAccionesService;
import com.promad.recursoasignado.service.RecursosAsignadosAccionesServiceImpl;
import com.promad.recursoasignado.service.RecursosAsignadosService;
import com.promad.recursoasignado.service.RecursosAsignadosServiceImpl;
import com.promad.recursoasignado.utils.CodigosRespuesta;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

@Api(value = "RecursosAsignadosAcciones", description = "Permite operaciones con Recursos Asignados")
@RestController(value = "recursosAsignadosAcciones")
@RequestMapping("api/recursosAsignadosAcciones")
public class RecursosAsignadosAccionesController {
	
	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosAccionesController.class);

	@Autowired
	private RecursosAsignadosAccionesService recursosAsignadosAccionesService;


	@Autowired
	private RecursosAsignadosServiceImpl recursosAsignadosServiceImpl;
	
	@Autowired
	private RecursosAsignadosAccionesServiceImpl recursosAsignadosAccionesServiceImpl;

	@Autowired
	private CodigosRespuesta cr;
	
	@Autowired
	ClienteWeb clienteWeb;
	
	@Value("${spring.application.name}")
	private String nombreMS;
	
	@Value("${nombre.paquete.despacho}")
	private String despacho;
	
	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;
	
	@Value("${nombre.paquete.telefonista}")
	private String telefonista;
	
	@Value("${nombre.store.procedure.ultima_sesion}")
	private String ultima_sesion;
	
	@Value("${url.cad.estatusunidad}")
	private String cadEstatusUnidadUrl;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;

	@Autowired
	MapValidarFormRecursoAsigService validarFormRecursoAsigService;

	@ApiOperation(value = "Pone en llegada Recurso Asignado a evento (LLEGADA EVENTO)")
	@PostMapping("/llegadaEventoRecursoEvento")
	@RequestMapping(value = "/llegadaEventoRecursoEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> llegadaRecursoEvento(
			@ApiParam(value = "Json de parametros para update de un recurso Asignado", required = true) @Valid @RequestBody FormUpdateLlegadaRecAsignado parametros,
			BindingResult result) throws InterruptedException {
		
		logger.info("... ### REQ api/recursosAsignadosAcciones/llegadaEventoRecursoEvento ..### ...");
		logger.info(new Gson().toJson(parametros));
		
		Mono<String> errorMap = validarFormRecursoAsigService.validarLlegadaRecursoForm(parametros);
		if (errorMap != null) {
			return errorMap
					.map(errorInformacion -> new ResponseEntity<String>(errorInformacion, HttpStatus.BAD_REQUEST));
		}
		
	    ResponseEntity<String> response  = null;
		ResponseMovimientosRecursoDto resp = null;
		String responseServicio=null;
		try {

			response = this.recursosAsignadosAccionesService.llegaRecursoEvento(parametros);


			String responseStr = response.getBody();
			int begin = responseStr.indexOf("{");
			int end = responseStr.lastIndexOf("}") + 1;

			responseStr = responseStr.substring(begin, end);
			
			resp = new Gson().fromJson(responseStr, ResponseMovimientosRecursoDto.class);
			
			
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
		

		Boolean banderaResp=  Boolean.parseBoolean(resp.getINTEROPERA_RECURSO());
		
		////////// SI EL ESTATUS DIO OK SE PROCEDE A LOS MENSAJES DE WS E ITOP
		if(response.getStatusCodeValue()==200) {   

			//resp.setINSERTADO("1");  //////////////TEST
			if(banderaResp) {

				logger.info("NECESITA ESPERAR CONFIRMACION MOV");

				LlegaRecursoEventoMessage llegaRecursoEventMessage = new LlegaRecursoEventoMessage(logger,clienteWeb,nombreMS,despacho,resp,parametros,recursosAsignadosAccionesServiceImpl,detalle_recurso_evento,telefonista,ultima_sesion,cadEstatusUnidadUrl,banderaResp);
				llegaRecursoEventMessage.start();
				llegaRecursoEventMessage.join();  

				logger.info("MENSAJE CONSTRUIDO1"+llegaRecursoEventMessage.getMensajeWs1());
				logger.info("MENSAJE CONSTRUIDO2"+llegaRecursoEventMessage.getMensajeWs2());
				
				LlegaRecursoEventoInterop llegaRecursoEventInterop = new LlegaRecursoEventoInterop(resp,iInterOperabilidadService,parametros,   llegaRecursoEventMessage.getMensajeWs1(),   llegaRecursoEventMessage.getMensajeWs2(),   clienteWeb,  banderaResp,  recursosAsignadosAccionesServiceImpl,null,recursosAsignadosServiceImpl);
				llegaRecursoEventInterop.start();
				
			}else {				
				logger.info("NO SE NECESITA ESPERAR CONFIRMACION MOV");

				LlegaRecursoEventoMessage llegaRecursoEventMessage = new LlegaRecursoEventoMessage(logger,clienteWeb,nombreMS,despacho,resp,parametros,recursosAsignadosAccionesServiceImpl,detalle_recurso_evento,telefonista,ultima_sesion,cadEstatusUnidadUrl, banderaResp);
				llegaRecursoEventMessage.start();
				
				LlegaRecursoEventoInterop llegaRecursoEventInterop = new LlegaRecursoEventoInterop(resp,iInterOperabilidadService,parametros,   llegaRecursoEventMessage.getMensajeWs1(),   llegaRecursoEventMessage.getMensajeWs2(),   clienteWeb,  banderaResp,  recursosAsignadosAccionesServiceImpl,null,recursosAsignadosServiceImpl);
				llegaRecursoEventInterop.start();				
				 
			}
		
		}		
		
		
		return Mono.just(response);

	}

	@ApiOperation(value = "Obtiene los datos de un recurso en especifico")
	@PostMapping("/getInfoRecurso")
	@RequestMapping(value = "/getInfoRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getInfoRecurso(
			@ApiParam(value = "Json de parametros para update de un recurso Asignado", required = true) @Valid @RequestBody FormGetEstatusRecurso parametros,
			BindingResult result) {

		try {
			return this.recursosAsignadosAccionesService.getUltimoEstatusRecurso(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Actualiza el estatus de unidad al siguiente paso")
	@PostMapping("/setSiguienteEstatus")
	@RequestMapping(value = "/setSiguienteEstatus", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> setSiguienteEstatus(
			@ApiParam(value = "Json de parametros para update de estatus siguiente un recurso Asignado", required = true) @Valid @RequestBody FormUpdateSiguienteEstatusRecursoAsignado parametros,
			BindingResult result) {

		try {
			return this.recursosAsignadosAccionesService.setEstatusSiguiente(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Actualiza el estatus de unidad al siguiente paso")
	@PostMapping("/llegadaAInstitucion")
	@RequestMapping(value = "/llegadaAInstitucion", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> llegadaAInstitucion(
			@ApiParam(value = "Json de parametros para update de estatus llegada  un recurso Asignado a institucion con personas", required = true) @Valid @RequestBody FormUpdateLlegadaInstitucion parametros,
			BindingResult result) {

		try {
			return this.recursosAsignadosAccionesService.llegadaAInstitucion(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

}
