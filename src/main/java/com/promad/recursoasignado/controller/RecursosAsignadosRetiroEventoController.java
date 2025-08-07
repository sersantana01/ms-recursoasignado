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
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.dto.interoperabilidad.MensajeDetenido;
import com.promad.recursoasignado.form.FormGetCatTiposRazonamiento;
import com.promad.recursoasignado.form.FormGetListaDetenidosLesionadosRecurso;
import com.promad.recursoasignado.form.FormGetListaDetenidosLesionadosTodos;
import com.promad.recursoasignado.form.FormInsertDetalleLesionadoDetenido;
import com.promad.recursoasignado.form.FormInsertDetalleMuerto;
import com.promad.recursoasignado.form.FormInsertDetenidosEvento;
import com.promad.recursoasignado.form.FormInsertLesionadosEvento;
import com.promad.recursoasignado.form.FormInsertMuertosEvento;
import com.promad.recursoasignado.form.FormInsertRazonamientoRecurso;
import com.promad.recursoasignado.form.FormQuitaDetalleLesionadoDetenido;
import com.promad.recursoasignado.form.FormQuitaDetenidosEvento;
import com.promad.recursoasignado.form.FormQuitaLesionadosEvento;
import com.promad.recursoasignado.form.FormQuitaMuertosEvent;
import com.promad.recursoasignado.form.MapValidarFormRazonamientoInstitucion;
import com.promad.recursoasignado.form.MapValidarFormRazonamientoRecurso;
import com.promad.recursoasignado.form.aaaForm;
import com.promad.recursoasignado.multitasks.LlegaRecursoEventoMessage;
import com.promad.recursoasignado.multitasks.RazonamientoRecursoInterop;
import com.promad.recursoasignado.multitasks.RazonamientoRecursoMessage;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.RecursosAsignadosRetiroEventoService;
import com.promad.recursoasignado.service.RecursosAsignadosRetiroEventoServiceImpl;
import com.promad.recursoasignado.utils.CodigosRespuesta;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Api(value = "RecursosAsignadosRetiro", description = "Permite operaciones con Recursos Asignados")
@RestController(value = "recursosAsignadosRetiro")
@RequestMapping("api/recursosAsignadosRetiro")
public class RecursosAsignadosRetiroEventoController {
	
	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosRetiroEventoController.class);

	@Autowired
	private RecursosAsignadosRetiroEventoService recursosAsignadosRetiroEventoService;

	@Autowired
	MapValidarFormRazonamientoRecurso validarFormRazonamientoRecurso;

	@Autowired
	MapValidarFormRazonamientoInstitucion validarFormRazonamientoInstitucion;

	@Autowired
	private CodigosRespuesta cr;
	
	@Autowired
	private ClienteWeb clienteWeb;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;
	
	@Autowired
	private RecursosAsignadosRetiroEventoServiceImpl recursosAsignadosRetiroEventoServiceImpl;
	
	@Value("${spring.application.name}")
	private String nombreMS;
	
	@Value("${nombre.paquete.despacho}")
	private String despacho;
	
	@Value("${nombre.store.procedure.detalle_recurso_evento}")
	private String detalle_recurso_evento;

	@ApiOperation(value = "Inserta cantidad detenidos asociados al evento")
	@PostMapping("/saveDetenidosEvento")
	@RequestMapping(value = "/saveDetenidosEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> saveDetenidosEvento(
			@ApiParam(value = "Json de parametros para insert de cantidad de detenidos asociados a evento", required = true) @Valid @RequestBody FormInsertDetenidosEvento parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarSaveDetenido(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {

			Mono<String> response = this.recursosAsignadosRetiroEventoService.sumaDetenidosEvento(parametros);

			/*
			 * MensajeDetenido res = new Gson().fromJson(response.block(),
			 * MensajeDetenido.class); if(res.getId()!=null && res.getId().length() > 0 ) {
			 * InterRecurso json =
			 * this.iInterOperabilidadService.obtenerObjetoInter(parametros.getIdRecurso(),
			 * parametros.getIdEvento(), null, parametros.getUuid(),
			 * parametros.getUuidOrigen(), null, null, null);
			 * this.iInterOperabilidadService.notificarInteroperabilidadDetenidoEvento(json)
			 * ; }
			 */
			return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.INTERNAL_SERVER_ERROR));

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Inserta cantidad de lesionados asociados al evento")
	@PostMapping("/saveLesionadosEvento")
	@RequestMapping(value = "/saveLesionadosEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> saveLesionadosEvento(
			@ApiParam(value = "Json de parametros para insert de cantidad de lesionados asociados a evento", required = true) @Valid @RequestBody FormInsertLesionadosEvento parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarSaveLesionado(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			Mono<String> response = this.recursosAsignadosRetiroEventoService.sumaLesionadosEvento(parametros);

			/*
			 * MensajeDetenido res = new Gson().fromJson(response.block(),
			 * MensajeDetenido.class); if(res.()!=null && res.().length() > 0 ) {
			 * InterRecurso json =
			 * this.iInterOperabilidadService.obtenerObjetoInter(parametros.getIdRecurso(),
			 * parametros.getIdEvento(), null, parametros.getUuid(),
			 * parametros.getUuidOrigen(), res.getId_detenido_lesionado_inst(), res.(),
			 * null);
			 * this.iInterOperabilidadService.notificarInteroperabilidadLesionadoEvento(json
			 * ); }
			 */
			return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.INTERNAL_SERVER_ERROR));

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Inserta cantidad de muertos asociados al evento")
	@PostMapping("/saveMuertosEvento")
	@RequestMapping(value = "/saveMuertosEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> saveMuertosEvento(
			@ApiParam(value = "Json de parametros para insert de cantidad de muertos asociados a evento", required = true) @Valid @RequestBody FormInsertMuertosEvento parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarSaveMuerto(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			Mono<String> response = this.recursosAsignadosRetiroEventoService.sumaMuertosEvento(parametros);

			/*
			 * MensajeDetenido res = new Gson().fromJson(response.block(),
			 * MensajeDetenido.class); if(res.getId()!=null && res.getId().length() > 0 ) {
			 * InterRecurso json =
			 * this.iInterOperabilidadService.obtenerObjetoInter(parametros.getIdRecurso(),
			 * parametros.getIdEvento(), null, parametros.getUuid(),
			 * parametros.getUuidOrigen(), null, null, null);
			 * this.iInterOperabilidadService.notificarInteroperabilidadMuertoEvento(json);
			 * }
			 */

			return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Quita cantidad detenidos asociados al evento")
	@PostMapping("/quitaDetenidosEvento")
	@RequestMapping(value = "/quitaDetenidosEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> quitaDetenidosEvento(
			@ApiParam(value = "Json de parametros para quitar cantidad de detenidos asociados a evento", required = true) @Valid @RequestBody FormQuitaDetenidosEvento parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarQuitaDetenido(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.quitaDetenidosEvento(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Quita cantidad de lesionados asociados al evento")
	@PostMapping("/quitaLesionadosEvento")
	@RequestMapping(value = "/quitaLesionadosEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> quitaLesionadosEvento(
			@ApiParam(value = "Json de parametros para quitar cantidad de lesionados asociados a evento", required = true) @Valid @RequestBody FormQuitaLesionadosEvento parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarQuitaLesionados(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.quitaLesionadosEvento(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Quita cantidad de muertos asociados al evento")
	@PostMapping("/quitaMuertoEvento")
	@RequestMapping(value = "/quitaMuertoEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> quitaMuertoEvento(
			@ApiParam(value = "Json de parametros para quitar cantidad de muertos asociados a evento", required = true) @Valid @RequestBody FormQuitaMuertosEvent parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarQuitaMuertos(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.quitaMuertosEvento(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Guarda Razonamiento unidad/recurso ")
	@PostMapping("/retiroRecursoEvento")
	@RequestMapping(value = "/retiroRecursoEvento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> retiroRecursoEvento(
			@ApiParam(value = "Json de parametros para guardar el razonamiento de una unidad/recurso", required = true) @Valid @RequestBody FormInsertRazonamientoRecurso parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarRazonamientoRecurso(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		
		Mono<String> response = null;
		ResponseMovimientosRecursoDto res = null;

		try {

			if(parametros.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+parametros.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			response = this.recursosAsignadosRetiroEventoService.razonamientoRecurso(parametros);
			 res = new Gson().fromJson(response.block(),
					ResponseMovimientosRecursoDto.class);
			
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
		
		RazonamientoRecursoMessage razonamientoRecursoMessage = new RazonamientoRecursoMessage(logger,res,nombreMS,parametros,clienteWeb,despacho,detalle_recurso_evento,recursosAsignadosRetiroEventoServiceImpl);
		razonamientoRecursoMessage.start();
		
		RazonamientoRecursoInterop razonamientoRecursoInterop = new RazonamientoRecursoInterop(res,iInterOperabilidadService,parametros);
		razonamientoRecursoInterop.start();
		
		return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
				.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));


	}

	@ApiOperation(value = "Inserta detalle de detenidos asociados al evento")
	@PostMapping("/saveDetenidosDetalle")
	@RequestMapping(value = "/saveDetenidosDetalle", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> saveDetenidosDetalle(
			@ApiParam(value = "Json de parametros para insert de detalle de detenidos asociados a evento", required = true)
			@Valid @RequestBody FormInsertDetalleLesionadoDetenido parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarSaveLesionadosDetenidosDetalle(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			if(parametros.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+parametros.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			Mono<String> response = this.recursosAsignadosRetiroEventoService.saveDetenidosDetalle(parametros);
			MensajeDetenido res = new Gson().fromJson(response.block(), MensajeDetenido.class);
			System.out.println("Datos de respeusta Detenidos"+res.toString());
			if (res.getId_detenido() != null && res.getId_detenido().length() > 0) {
				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(parametros.getIdRecurso(),
						parametros.getIdEvento(), null, parametros.getUuid(), parametros.getUuidOrigen(),
						res.getId_detenido_lesionado_inst(), res.getId_detenido(), null);				
				       json.setIdpersonaorigensalida(res.getIdpersonaorigensalida());
				this.iInterOperabilidadService.notificarInteroperabilidadDetenidosDetalle(json);
			}
			return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.INTERNAL_SERVER_ERROR));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Inserta detalle de lesionados  asociados al evento")
	@PostMapping("/saveLesionadosDetalle")
	@RequestMapping(value = "/saveLesionadosDetalle", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> saveLesionadosDetalle(
			@ApiParam(value = "Json de parametros para insert de detalle de lesionados asociados a evento", required = true) 
			@Valid @RequestBody FormInsertDetalleLesionadoDetenido parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarSaveLesionadosDetenidosDetalle(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			if(parametros.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+parametros.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			Mono<String> response = this.recursosAsignadosRetiroEventoService.saveLesionadosDetalle(parametros);
			System.out.println("Datos de respeusta"+response);
			MensajeDetenido res = new Gson().fromJson(response.block(), MensajeDetenido.class);
			System.out.println("Datos de respeusta"+res.toString());
			
			
			if (res.getId_lesionado() != null && res.getId_lesionado().length() > 0) {
				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(parametros.getIdRecurso(),
						parametros.getIdEvento(), null, parametros.getUuid(), parametros.getUuidOrigen(),
						res.getId_detenido_lesionado_inst(), res.getId_lesionado(), null);				
				        json.setIdpersonaorigensalida(res.getIdpersonaorigensalida());				
				this.iInterOperabilidadService.notificarInteroperabilidadLesionadoDetalle(json);
			}
			return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.INTERNAL_SERVER_ERROR));

		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Inserta detalle de muertos asociados al evento")
	@PostMapping("/saveMuertoDetalle")
	@RequestMapping(value = "/saveMuertoDetalle", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> saveMuertoDetalle(
			@ApiParam(value = "Json de parametros para insert de detalle de muertos asociados a evento", required = true) @Valid @RequestBody FormInsertDetalleMuerto parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarSaveMuertoDetalle(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			if(parametros.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+parametros.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			Mono<String> response = this.recursosAsignadosRetiroEventoService.saveMuertosDetalle(parametros);
			MensajeDetenido res = new Gson().fromJson(response.block(), MensajeDetenido.class);

			if (res.getId_muerto() != null && res.getId_muerto().length() > 0) {
				InterRecurso json = this.iInterOperabilidadService.obtenerObjetoInter(parametros.getIdRecurso(),
						parametros.getIdEvento(), null, parametros.getUuid(), parametros.getUuidOrigen(),
						parametros.getIdDetenidoLesionadoInst(), res.getId_muerto(), null);
				this.iInterOperabilidadService.notificarInteroperabilidadMuertoDetalle(json);
			}

			return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Delete detalle de lesionados/detenidos asociados al evento")
	@PostMapping("/deleteLesionadosDetenidosDetalle")
	@RequestMapping(value = "/deleteLesionadosDetenidosDetalle", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> deleteLesionadosDetenidosDetalle(
			@ApiParam(value = "Json de parametros para delete de detalle de lesionado/detenido asociados a evento", required = true) @Valid @RequestBody FormQuitaDetalleLesionadoDetenido parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarDeleteLesionadosDetenidosDetalle(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		try {
			return this.recursosAsignadosRetiroEventoService.deleteLesionadosDetenidosDetalle(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtiene lista de detenidos de un recurso en especifico y sus detalles")
	@PostMapping("/getListaDetenidos")
	@RequestMapping(value = "/getListaDetenidos", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getListaDetenidos(
			@ApiParam(value = "Json de parametros para obtener una lista de detenidos/lesionados asociados a un recurso", required = true) @Valid @RequestBody FormGetListaDetenidosLesionadosRecurso parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarGetListaDetenidosDeUnRecurso(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.getListaDetenidos(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtiene lista de lesionados de un recurso en especifico y sus detalles")
	@PostMapping("/getListaLesionados")
	@RequestMapping(value = "/getListaLesionados", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getListaLesionados(
			@ApiParam(value = "Json de parametros para obtener una lista de detenidos/lesionados asociados a un recurso", required = true) @Valid @RequestBody FormGetListaDetenidosLesionadosRecurso parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarGetListaLesionadosDeUnRecurso(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.getListaLesionados(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtiene lista de muertos de un recurso en especifico y sus detalles")
	@PostMapping("/getListaMuertos")
	@RequestMapping(value = "/getListaMuertos", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getListaMuertos(
			@ApiParam(value = "Json de parametros para obtener una lista de muertos asociados a un recurso", required = true) @Valid @RequestBody FormGetListaDetenidosLesionadosRecurso parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso.validarGetListaLesionadosDeUnRecurso(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.getListaMuertos(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtiene lista de detenidos/lesionados de todos los recursos de una institucion y sus detalles (Para Resumen de Razonamiento Corporacion)")
	@PostMapping("/getListaDetenidosLesionadosDeTodosRecursos")
	@RequestMapping(value = "/getListaDetenidosLesionadosDeTodosRecursos", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getListaDetenidosLesionadosDeTodosRecursos(
			@ApiParam(value = "Json de parametros para obtener una lista de detenidos/lesionados asociados a un recurso", required = true) @Valid @RequestBody FormGetListaDetenidosLesionadosTodos parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoRecurso
				.validarGetListaDetenidosLesionadosDeTodosRecursos(parametros);
		if (errorMap != null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.getListaDetenidosLesionadosDeTodosRecursos(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

	@ApiOperation(value = "Obtiene catalogo de tipos razonamiento")
	@PostMapping("/getCatTiposRazonamiento")
	@RequestMapping(value = "/getCatTiposRazonamiento", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getCatTiposRazonamiento(
			@ApiParam(value = "Json de parametros para obtener una lista de tipos de razonamiento unidad", required = true) @Valid @RequestBody FormGetCatTiposRazonamiento parametros,
			BindingResult result) {
		Mono<String> errorMap = validarFormRazonamientoRecurso.validarGetCatalogoTiposCierre(parametros);
		if (parametros.getUuid() == null) {

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.getCatTiposRazonamiento(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtiene catalogo de tipos atencion razonamiento")
	@PostMapping("/getCatTiposAtencionLesionado")
	@RequestMapping(value = "/getCatTiposAtencionLesionado", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getCatTiposAtencion(
			@ApiParam(value = "Json de parametros para obtener una lista de tipos de razonamiento unidad", required = true) @Valid @RequestBody FormGetCatTiposRazonamiento parametros,
			BindingResult result) {

		if (parametros.getUuid() == null) {
			Mono<String> errorMap = Mono.just("UUID no puede ser nulo");

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.getCatTiposAtencion(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtiene catalogo de tipos paciente")
	@PostMapping("/getCatTiposPaciente")
	@RequestMapping(value = "/getCatTiposPaciente", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getCatTiposPaciente(
			@ApiParam(value = "Json de parametros para obtener una lista de tipos de paciente", required = true) @Valid @RequestBody FormGetCatTiposRazonamiento parametros,
			BindingResult result) {

		if (parametros.getUuid() == null) {
			Mono<String> errorMap = Mono.just("UUID no puede ser nulo");

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.getCatTiposPaciente(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtiene catalogo de tipos lesionado")
	@PostMapping("/getCatTiposLesionado")
	@RequestMapping(value = "/getCatTiposLesionado", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getCatTiposLesionado(
			@ApiParam(value = "Json de parametros para obtener una lista de tipos de lesionado", required = true) @Valid @RequestBody FormGetCatTiposRazonamiento parametros,
			BindingResult result) {

		if (parametros.getUuid() == null) {
			Mono<String> errorMap = Mono.just("UUID no puede ser nulo");

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.getCatTiposLesionado(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtiene catalogo de tipos involucrado")
	@PostMapping("/getCatTiposInvolucrado")
	@RequestMapping(value = "/getCatTiposInvolucrado", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getCatTiposInvolucrado(
			@ApiParam(value = "Json de parametros para obtener una lista de tipos de involucrado", required = true) @Valid @RequestBody FormGetCatTiposRazonamiento parametros,
			BindingResult result) {

		if (parametros.getUuid() == null) {
			Mono<String> errorMap = Mono.just("UUID no puede ser nulo");

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.getCatTiposInvolucrado(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtiene catalogo de tipos involucrado")
	@PostMapping("/getCatRolPersona")
	@RequestMapping(value = "/getCatRolPersona", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getCatRolPersona(
			@ApiParam(value = "Json de parametros para obtener una lista de tipos de involucrado", required = true) @Valid @RequestBody FormGetCatTiposRazonamiento parametros,
			BindingResult result) {

		if (parametros.getUuid() == null) {
			Mono<String> errorMap = Mono.just("UUID no puede ser nulo");

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.getCatRolPersona(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}

	@ApiOperation(value = "Obtiene catalogo de tipos estatus detenido lesionado")
	@PostMapping("/getCatEstatusDetenidoLesionado")
	@RequestMapping(value = "/getCatEstatusDetenidoLesionado", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getCatEstatusDetenidoLesionado(
			@ApiParam(value = "Json de parametros para obtener una lista de tipos de involucrado", required = true) @Valid @RequestBody FormGetCatTiposRazonamiento parametros,
			BindingResult result) {

		if (parametros.getUuid() == null) {
			Mono<String> errorMap = Mono.just("UUID no puede ser nulo");

			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroEventoService.getCatEstatusDetenidoLesionado(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}
	
	@PostMapping("/testcadena")
	@RequestMapping(value = "/testcadena", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> testcadena(
			@ApiParam(value = "Json de parametros para insert de detalle de muertos asociados a evento", required = true) @Valid @RequestBody aaaForm parametros,
			BindingResult result) {

	 
		try {
			Mono<String> response = this.recursosAsignadosRetiroEventoService.test(parametros);

			return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
	}
	
	
	

}
