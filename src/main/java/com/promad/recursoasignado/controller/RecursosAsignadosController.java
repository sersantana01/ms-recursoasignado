package com.promad.recursoasignado.controller;

import javax.validation.Valid;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.InformacionIncidente;
import com.promad.recursoasignado.dto.MensajeDTO;
import com.promad.recursoasignado.dto.RecursoEstatus;
import com.promad.recursoasignado.dto.RecursoPuntoFijo;
import com.promad.recursoasignado.dto.ResponseErroresControladosBDDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.SalidaRecursoPuntoFijo;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.form.FormGetCatTipoMov;
import com.promad.recursoasignado.form.FormGetInstPlanMaestro;
import com.promad.recursoasignado.form.FormGetRecursosAsigEvento;
import com.promad.recursoasignado.form.FormGetRecursosByZp;
import com.promad.recursoasignado.form.FormGetRecursosDeInstituciones;
import com.promad.recursoasignado.form.FormInsertRecursoAsig;
import com.promad.recursoasignado.form.MapValidarFormRecursoAsigService;
import com.promad.recursoasignado.multitasks.RecursoAsignadoCaminoEventoInterop;
import com.promad.recursoasignado.multitasks.RecursoAsignadoCaminoEventoMessage;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.RecursosAsignadosService;
import com.promad.recursoasignado.service.RecursosAsignadosServiceImpl;
import com.promad.recursoasignado.utils.CodigosRespuesta;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Api(value = "RecursosAsignados", description = "Permite operaciones con Recursos Asignados")
@RestController(value = "recursosAsignados")
@RequestMapping("api/recursosAsignados")
public class RecursosAsignadosController {

	
private Logger logger = LoggerFactory.getLogger(RecursosAsignadosController.class);
	
	@Autowired
	ClienteWeb clienteWeb;
	
	@Autowired
	private RecursosAsignadosService recursosAsignadosService;

	@Autowired
	MapValidarFormRecursoAsigService validarFormRecursoAsigService;

	@Autowired
	private CodigosRespuesta cr;
	
	@Value("${url.cad.estatusunidad}")
	private String cadEstatusUnidadUrl;
	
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
	
	@Autowired
	private RecursosAsignadosServiceImpl recursosAsignadosServiceImpl;

	@Value("${error.code.era.001}")
	private String errorCode001;

	@Value("${error.code.era.002}")
	private String errorCode002;

	@Value("${error.code.era.003}")
	private String errorCode003;

	@Value("${error.code.era.004}")
	private String errorCode004;

	@Value("${error.code.era.666}")
	private String errorCode666;

	@Value("${error.msg.era.001}")
	private String errorMsg001;

	@Value("${error.msg.era.002}")
	private String errorMsg002;

	@Value("${error.msg.era.003}")
	private String errorMsg003;

	@Value("${error.msg.era.004}")
	private String errorMsg004;

	@Value("${error.msg.era.666}")
	private String errorMsg666;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;

	@ApiOperation(value = "Obtiene catalogo cat tipo movimientos")
	@PostMapping("/getTiposMov")
	@RequestMapping(value = "/getTiposMov", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getTiposMovimiento(
			@ApiParam(value = "Json de parametros para obtener catalogo de Tipos de movimientos", required = true) @Valid @RequestBody FormGetCatTipoMov parametros,
			BindingResult result) {

		// System.out.println("UUID-----------"+parametros.getUuid());

		try {
			return this.recursosAsignadosService.obtenerCatalogoTipoMovimientos(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Asigna un recurso a un evento para ponerlo en estado (CAMINO EVENTO)")
	@PostMapping("/saveRecursoAsignadoCaminoEvento")
	@RequestMapping(value = "/saveRecursoAsignadoCaminoEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> saveRecursoAsignado(
			@ApiParam(value = "Json de parametros para insertar un nuevo recurso Asignado", required = true) @Valid @RequestBody FormInsertRecursoAsig parametros,
			BindingResult result) throws InterruptedException {
		
		logger.info("... ### REQ api/recursosAsignados/saveRecursoAsignadoCaminoEvento ..### ...");
		logger.info(new Gson().toJson(parametros));
		
		Mono<String> errorMap = validarFormRecursoAsigService.validarRecursoAsignadoForm(parametros);
		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		
		 ResponseEntity<String>  response = null;
		ResponseMovimientosRecursoDto resp = null;
		String responseServicio=null;
		ResponseEntity<String> respEntidad= null;
		try {

			if(parametros.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado :"+parametros.getFolio() +"::"+ LocalDateTime.now().toString() );


			logger.info("FechaHoraRecibir en MS-Recurso-Asignado DESPUES:"+parametros.getFolio() +"::"+ LocalDateTime.now().toString() );
			response = this.recursosAsignadosService.insertRecursoAsignado(parametros);
			 

			logger.info("RESP CONTROLLER");
			logger.info(new Gson().toJson(response));

			String responseStr = response.getBody();
			int begin = responseStr.indexOf("{");
			int end = responseStr.lastIndexOf("}") + 1;

			responseStr = responseStr.substring(begin, end); 			
			
			responseServicio = responseStr;
			resp = new Gson().fromJson(responseServicio, ResponseMovimientosRecursoDto.class);
			//RecursoAsignadoCaminoEventoInterop interopCamEvent = new RecursoAsignadoCaminoEventoInterop(resp,parametros,iInterOperabilidadService);
			//interopCamEvent.start();
			//logger.info("FechaHoraRecibir en MS-Recurso-Asignado MANDA ITOP:"+parametros.getFolio() +"::"+ LocalDateTime.now().toString() );
			//logger.info("RESPUESTA: "+interopCamEvent.respuesta());
			//logger.info("FechaHoraRecibir en MS-Recurso-Asignado MANDA ITOP DESPUES:"+parametros.getFolio() +"::"+ LocalDateTime.now().toString() );

		} catch (Exception e) {
			e.printStackTrace();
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
			
		    RecursoAsignadoCaminoEventoMessage mensajeCamEvent = new RecursoAsignadoCaminoEventoMessage(logger,clienteWeb,recursosAsignadosServiceImpl,nombreMS,despacho,detalle_recurso_evento,telefonista,ultima_sesion,resp,parametros,cadEstatusUnidadUrl,banderaResp);
			mensajeCamEvent.start();
			mensajeCamEvent.join();		
			logger.info("MENSAJE CONSTRUIDO1"+mensajeCamEvent.getMensajeWs1());

			logger.info("MENSAJE CONSTRUIDO2"+mensajeCamEvent.getMensajeWs2());
			
			RecursoAsignadoCaminoEventoInterop interopCamEvent = new RecursoAsignadoCaminoEventoInterop(resp,parametros,iInterOperabilidadService,mensajeCamEvent.getMensajeWs1(),mensajeCamEvent.getMensajeWs2(),clienteWeb, banderaResp,recursosAsignadosServiceImpl);
			interopCamEvent.start();
			 
			
		}else {			

			logger.info("NO NECESITA ESPERAR CONFIRMACION MOV");
			
			RecursoAsignadoCaminoEventoMessage mensajeCamEvent = new RecursoAsignadoCaminoEventoMessage(logger,clienteWeb,recursosAsignadosServiceImpl,nombreMS,despacho,detalle_recurso_evento,telefonista,ultima_sesion,resp,parametros,cadEstatusUnidadUrl,banderaResp);
			mensajeCamEvent.start();
			//mensajeCamEvent.join();
			
			RecursoAsignadoCaminoEventoInterop interopCamEvent = new RecursoAsignadoCaminoEventoInterop(resp,parametros,iInterOperabilidadService,mensajeCamEvent.getMensajeWs1(),mensajeCamEvent.getMensajeWs2(),clienteWeb, banderaResp,recursosAsignadosServiceImpl);
			interopCamEvent.start();	
			
		}
		
		/*RecursoAsignadoCaminoEventoMessage mensajeCamEvent = new RecursoAsignadoCaminoEventoMessage(logger,clienteWeb,recursosAsignadosServiceImpl,nombreMS,despacho,detalle_recurso_evento,telefonista,ultima_sesion,resp,parametros,cadEstatusUnidadUrl);
		mensajeCamEvent.start();
		mensajeCamEvent.join();
		
		RecursoAsignadoCaminoEventoInterop interopCamEvent = new RecursoAsignadoCaminoEventoInterop(resp,parametros,iInterOperabilidadService,mensajeCamEvent.getMensajeWs1(),mensajeCamEvent.getMensajeWs2(),clienteWeb);
		interopCamEvent.start();*/
		
		/*
		ResponseErroresControladosBDDTO respErrorDto = new Gson().fromJson(responseServicio, ResponseErroresControladosBDDTO.class);
		if(responseServicio!=null && respErrorDto.getCodigoORDS()!=null) {
			return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.valueOf(Integer.parseInt( respErrorDto.getCodigoORDS()))))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.INTERNAL_SERVER_ERROR));
		}*/
		}
		
		return Mono.just(response);
	
	}

	// PROCESO DE RECURSO DE PUNTO FIJO
	/* Asigna recurso en punto fijo */
	@ApiOperation(value = "Inserta registro de Recurso Asignado")
	@PostMapping("/agregarEstatusRecurso")
	@RequestMapping(value = "/agregarEstatusRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> asignarRecursoPuntoFijo(
			@ApiParam(value = "Json de parametros para insertar un nuevo recurso Asignado", required = true) @Valid @RequestBody RecursoPuntoFijo parametros,
			BindingResult result) {

		if (parametros.getIdRecurso() == 0 || parametros.getUuid() == 0 || parametros.getIdUsuario() == 0) {
			Mono<String> error = Mono.just(new Gson().toJson(new MensajeDTO("Datos Invalidos", "BAD_REQUEST")));
			return error.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			if(parametros.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+parametros.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			Mono<String> response = this.recursosAsignadosService.asignarRecursoPuntoFijo(parametros);
			ResponseMovimientosRecursoDto res = new Gson().fromJson(response.block(),
					ResponseMovimientosRecursoDto.class);
			if (res.getINSERTADO() != null && res.getINSERTADO().equals("1")) {
				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(
						parametros.getIdRecurso().toString(), null, null, parametros.getUuid().toString(),
						parametros.getUuidOrigen(), null, null, res.getID_RECURSO_ASG());
				this.iInterOperabilidadService.notificarInteroperavilidadAgregarEstatusRecurso(json);
				return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
			} else {
				final HttpStatus estatus;
				estatus = cr.obtenerCodigoRespuesta(res.getERROR());
				res.setERROR_FRONT(cr.obtenerMsgRespuesta(res.getERROR()));
				Mono<String> toFront = Mono.just(new Gson().toJson(res));
				return toFront.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, estatus))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
			}
//			return this.recursosAsignadosService.asignarRecursoPuntoFijo(parametros)
//					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
//					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	/* Salida Recurso punto fijo */
	@ApiOperation(value = "Actualiza registro de recurso asignado")
	@PostMapping("/salidaRecursoPuntoFijo")
	@RequestMapping(value = "/salidaRecursoPuntoFijo", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> salidaRecursoPuntoFijo(
			@ApiParam(value = "Salida de recurso en punto fijo", required = true) @Valid @RequestBody SalidaRecursoPuntoFijo salidaRecurso,
			BindingResult result) {
		Mono<String> erroMap = validarFormRecursoAsigService.validarSalidaRecursoPuntoFijo(salidaRecurso);
		if (erroMap != null) {
			return erroMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			if(salidaRecurso.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+salidaRecurso.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			return this.recursosAsignadosService.salidaRecursoPuntoFijo(salidaRecurso)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception ex) {
			Mono<String> error = Mono.just(ex.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtiene las instituciones que puede atender un Despachador")
	@PostMapping("/getInstitucionesDespacho")
	@RequestMapping(value = "/getInstitucionesDespacho", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getInstitucionesDespacho(
			@ApiParam(value = "Json de parametros para obtener las instituciones disponibles para un despachador", required = true) @Valid @RequestBody FormGetInstPlanMaestro parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRecursoAsigService.validarGetInstitucionesDespacho(parametros);

		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosService.obtenerInstAsignadasDespachador(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtiene las instituciones que pueden recibir Detenidos/Lesionados ")
	@PostMapping("/getInstitucionesParaDetenidosLesionados")
	@RequestMapping(value = "/getInstitucionesParaDetenidosLesionados", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getInstitucionesParaDetenidos(
			@ApiParam(value = "Json de parametros para obtener las instituciones que reciben Detenidos o Lesionados", required = true) @Valid @RequestBody FormGetInstPlanMaestro parametros,
			BindingResult result) {

		try {
			return this.recursosAsignadosService.getInstitucionesParaDetenidosLesionados(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtiene los recursos asociados a una institucion")
	@PostMapping("/getRecursosInstDespacho")
	@RequestMapping(value = "/getRecursosInstDespacho", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getRecursosInstDespacho(
			@ApiParam(value = "Json de parametros para obtener los recursos disponibles para un usuario", required = true) @Valid @RequestBody FormGetRecursosDeInstituciones parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRecursoAsigService.validarGetRecursosUsuarioInstitucion(parametros);

		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosService.obtenerRecursosDeInstitucionesDespachador(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtiene los recursos asociados a una zp con o sin institucion por parametro")
	@PostMapping("/getRecursosByZp")
	@RequestMapping(value = "/getRecursosByZp", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getRecursosByZp(
			@ApiParam(value = "Json de parametros para obtener los recursos que atienden una zp", required = true) @Valid @RequestBody FormGetRecursosByZp parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRecursoAsigService.validarGetRecursosByZp(parametros); // validarGetInstitucionesDespacho
																									// (parametros);

		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosService.getRecursosByZp(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtiene los recursos asignados a un evento y sus respectivos estatus")
	@PostMapping("/getRecursosAsigEvento")
	@RequestMapping(value = "/getRecursosAsigEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getRecursosAsigEvento(
			@ApiParam(value = "Json de parametros para obtener los recursos asignados a evento con sus detalles", required = true) @Valid @RequestBody FormGetRecursosAsigEvento parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRecursoAsigService.validarGetRecursosAsigEvento(parametros); // validarGetInstitucionesDespacho
																										// (parametros);

		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosService.obtenerRecursosAsignadosEvento(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtener Descripcion de Unidad")
	@PostMapping("/descripcionUnidad")
	@RequestMapping(value = "/descripcionUnidad", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> descripcionUnidad(
			@ApiParam(value = "Json con objeto recurso", required = true) @Valid @RequestBody InformacionIncidente informacionIncidente,
			BindingResult result) {
		if (informacionIncidente.getUuid() == 0) {
			Mono<String> error = Mono.just("No se recibio la informacion");
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
		try {
			if (informacionIncidente.getIdRecurso() > 0) {
				return this.recursosAsignadosService.descripcionUnidad(informacionIncidente)
						.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
			} else {
				Mono<String> error = Mono.just("No se recibio la informacion");
				return error.map(
						saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
			}

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtener Descripcion de Unidad")
	@PostMapping("/descripcionUnidadEnEvento")
	@RequestMapping(value = "/descripcionUnidadEnEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> descripcionUnidadEnEvento(
			@ApiParam(value = "Json con objeto recurso", required = true) @Valid @RequestBody InformacionIncidente informacionIncidente,
			BindingResult result) {

		if (informacionIncidente.getUuid() == 0) {
			Mono<String> error = Mono.just("No se recibio la informacion");
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
		try {
			if (informacionIncidente.getIdRecurso() > 0) {

				return this.recursosAsignadosService.descripcionUnidadEnEvento(informacionIncidente)
						.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
						.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
			} else {
				Mono<String> error = Mono.just("No se recibio la informacion");
				return error.map(
						saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
			}

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtener Descripcion estatus de recurso")
	@PostMapping("/descripcionEstatusRecurso")
	@RequestMapping(value = "/descripcionEstatusRecurso", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> descripcionEstatusRecurso(
			@ApiParam(value = "Json con objeto recurso", required = true) @Valid @RequestBody RecursoEstatus recursoEstatus,
			BindingResult result) {
		if (recursoEstatus.getIdEstatusRecurso() == 0) {
			Mono<String> error = Mono.just("No se recibio la informacion");
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

		try {
			return this.recursosAsignadosService.descripcionEstatusRecurso(recursoEstatus)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}
	
	@ApiOperation(value = "Obtener Descripcion estatus de recurso")
	@PostMapping("/test")
	@RequestMapping(value = "/test", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> test(
			@ApiParam(value = "Json con objeto recurso", required = true) @Valid @RequestBody InformacionIncidente recursoEstatus,
			BindingResult result) {
	 
		try {
			return this.recursosAsignadosService.test(recursoEstatus);
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

}
