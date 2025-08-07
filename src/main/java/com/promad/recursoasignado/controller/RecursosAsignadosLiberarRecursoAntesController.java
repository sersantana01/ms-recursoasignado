package com.promad.recursoasignado.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.ResponseAntesDeLiberarDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.form.FormLiberarRecursoAntes;
import com.promad.recursoasignado.form.MapValidarFormLiberarRecursoAntes;
import com.promad.recursoasignado.multitasks.liberarRecursoAntesInterop;
import com.promad.recursoasignado.multitasks.liberarRecursoAntesMessage;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.RecursosAsignadosLiberarAntesImpl;
import com.promad.recursoasignado.service.RecursosAsignadosLiberarAntesService;
import com.promad.recursoasignado.utils.CodigosRespuesta;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import javax.validation.Valid;
import java.time.LocalDateTime;

@Api(value = "RecursosAsignadosRevision", description = "Permite ejecutar la operacion de EN REVISION de un recurso")
@RestController(value = "recursosAsignadosLiberarAntes")
@RequestMapping("api/recursosAsignadosLiberarAntes")
public class RecursosAsignadosLiberarRecursoAntesController {
	
	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosLiberarRecursoAntesController.class);

	@Autowired
	private RecursosAsignadosLiberarAntesService recursosAsignadosLiberarAntesService;

	@Autowired
	MapValidarFormLiberarRecursoAntes validarFormLiberarRecursoAntes;
	
	@Autowired
	private RecursosAsignadosLiberarAntesImpl recursosAsignadosLiberarAntesImpl;

	@Autowired
	private CodigosRespuesta cr;
	
	@Autowired
	ClienteWeb clienteWeb;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;

	@Value("${nombre.store.procedure.detalle_recurso}")
	private String detalleRecurso;
	
	@Value("${spring.application.name}")
	private String nombreMS;
	
	@Value("${nombre.paquete.despacho}")
	private String despacho;

	@ApiOperation(value = "Liberar recurso antes de llegar al incidente")
	@PostMapping("/liberarRecursoAntesDeLlegar")
	@RequestMapping(value = "/liberarRecursoAntesDeLlegar", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> liberarRecursoAntesDeLlegar(
			@ApiParam(value = "Json de parametros para liberar recurso antes de llegar", required = true) @Valid @RequestBody FormLiberarRecursoAntes parametros,
			BindingResult result) {

		logger.info("... ### REQ liberarRecursoAntesDeLlegar ### ...");
		logger.info(new Gson().toJson(parametros));
		
		Mono<String> errorMap = validarFormLiberarRecursoAntes.validarLiberarAntes(parametros);
		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		Mono<String> response  = null;
		ResponseAntesDeLiberarDTO resp  = null;
		ResponseMovimientosRecursoDto res = null;
		try {
			if(parametros.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_RECURSO : "+parametros.getIdRecurso() +"::"+ LocalDateTime.now().toString() );

			response = this.recursosAsignadosLiberarAntesService.liberarRecursoAntes(parametros);
		 	res = new Gson().fromJson(response.block(),
					ResponseMovimientosRecursoDto.class);
			 resp =  new Gson().fromJson(response.block(), ResponseAntesDeLiberarDTO.class);
			
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
		
		liberarRecursoAntesMessage liberaRecAntMessage = new liberarRecursoAntesMessage(logger,clienteWeb,recursosAsignadosLiberarAntesImpl,nombreMS,despacho,detalleRecurso,resp,parametros);
		liberaRecAntMessage.start();
		
		liberarRecursoAntesInterop liberarRecAntInterop = new liberarRecursoAntesInterop(res,parametros,iInterOperabilidadService);
		liberarRecAntInterop.start();
		
		return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
				.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));

	}

}
