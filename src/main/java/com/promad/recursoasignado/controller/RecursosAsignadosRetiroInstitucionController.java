package com.promad.recursoasignado.controller;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;
import com.promad.recursoasignado.dto.recurso.RespuestaRazonInstDTO;
import com.promad.recursoasignado.form.FormInsertRazonamientoInstitucion;
import com.promad.recursoasignado.form.MapValidarFormRazonamientoInstitucion;
import com.promad.recursoasignado.multitasks.RazonamientoInstIterop;
import com.promad.recursoasignado.multitasks.RazonamientoInstWSMessage;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.RecursosAsignadosRetiroInstitucionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import javax.validation.Valid;
import java.time.LocalDateTime;

//Controllador de prueba 

@Api(value = "RecursosAsignadosRetiroInstitucion", description = "Permite operaciones con Recursos Asignados")
@RestController(value = "recursosAsignadosRetiroInstitucion")
@RequestMapping("api/recursosAsignadosRetiroInstitucion")
public class RecursosAsignadosRetiroInstitucionController {


	private Logger logger = LoggerFactory.getLogger(RecursosAsignadosRetiroInstitucionController.class);
	
	@Autowired
	private RecursosAsignadosRetiroInstitucionService recursosAsignadosRetiroInstitucionService;

	@Autowired
	private ClienteWeb clienteWeb;
	
	@Autowired
	MapValidarFormRazonamientoInstitucion validarFormRazonamientoInstitucion;

	@Autowired
	private IInterOperabilidadService iInterOperabilidadService;

	@ApiOperation(value = "Guarda Razonamiento institucion ")
	@PostMapping("/insertRazonamientoInstitucion")
	@RequestMapping(value = "/insertRazonamientoInstitucion", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> insertRazonamientoInstitucion(
			@ApiParam(value = "Json de parametros para guardar el razonamiento de la institucion al finalizar todos los retiros de cada unidad", required = true) @Valid @RequestBody FormInsertRazonamientoInstitucion parametros,
			BindingResult result) {

		logger.info(
				"\" ================================== Entra /insertRazonamientoInstitucion ============================== \"");
		logger.info(new Gson().toJson(parametros));
		
		Mono<String> errorMap = validarFormRazonamientoInstitucion.validarRazonamientoInstitucion(parametros);
		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}
		
//		Mono<String> response = null;
		ResponseEntity<String>  response = null;
		String responseServicio=null;
		RespuestaRazonInstDTO respuestaRazonInstDTO = null;
		try {

			System.out.println(new Gson().toJson(parametros));
			if(parametros.getUuidOrigen()!=null)
				logger.info("FechaHoraRecibir en MS-Recurso-Asignado ID_EVENTO : "+parametros.getIdEvento() +"::"+ LocalDateTime.now().toString() );

			 response = this.recursosAsignadosRetiroInstitucionService
					.insertRazonamientoInstitucion(parametros);
			 
			 logger.info("RESP CONTROLLER insertRazonamientoInstitucion");
			 logger.info(new Gson().toJson(response));
			 
			 String responseStr = response.getBody();
			 int begin = responseStr.indexOf("{");
			 int end = responseStr.lastIndexOf("}") + 1;
			 
			 responseStr = responseStr.substring(begin, end); 
			 responseServicio = responseStr;
			 respuestaRazonInstDTO = new Gson().fromJson(responseServicio, RespuestaRazonInstDTO.class);
			
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}
		
		
		
//		if(respuestaRazonInstDTO.getINSERTADO() != null && respuestaRazonInstDTO.getINSERTADO().equals("1")  ) {
		if(response.getStatusCodeValue()==200) { 	

			RazonamientoInstWSMessage razonamientoWs = new RazonamientoInstWSMessage(logger, parametros, respuestaRazonInstDTO, clienteWeb);
			razonamientoWs.start();
			
			if ( parametros.getUuidOrigen()== null ) {				

				RazonamientoInstIterop razonamientoInstIterop = new RazonamientoInstIterop(logger, parametros,
						iInterOperabilidadService,respuestaRazonInstDTO);				
				razonamientoInstIterop.start();
				
			}
			
//			return response.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
//					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
//			
//		}else {
//			return response.map(
//					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
//			
//		}
		}
		
		return Mono.just(response);

	}

	@ApiOperation(value = "Obtiene Resumen de razonamientos de recursos para el razonamiento propio de institucion")
	@PostMapping("/getResumenRazonamientos")
	@RequestMapping(value = "/getResumenRazonamientos", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_UTF8_VALUE)
	public Mono<ResponseEntity<String>> getResumenRazonamientos(
			@ApiParam(value = "Json de parametros para obtener lista", required = true) @Valid @RequestBody FormInsertRazonamientoInstitucion parametros,
			BindingResult result) {

		Mono<String> errorMap = validarFormRazonamientoInstitucion.validarGetResumenRazonamientos(parametros);
		if (errorMap != null) {
			return errorMap.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.BAD_REQUEST));
		}

		try {
			return this.recursosAsignadosRetiroInstitucionService.getResumenRazonamientosRecursos(parametros)
					.map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

}