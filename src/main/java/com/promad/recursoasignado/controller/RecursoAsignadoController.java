package com.promad.recursoasignado.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;
import com.promad.recursoasignado.dto.VersionDTO;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import reactor.core.publisher.Mono;

@Api()
@RestController(value = "/api")
@RequestMapping("/api/recursoasignado")
public class RecursoAsignadoController {
	
	private Logger logger = LoggerFactory.getLogger(RecursoAsignadoController.class);
	
	@Value("${app.version.microservicio}")
	private String versionMicroservicio;
	
	@ApiOperation(value = "Obtiene la version actual del microservicio", response = ResponseEntity.class, responseReference = "Estatus: 200 - OK, 400 - Error")
	@GetMapping("/version")
	public ResponseEntity<String> getVersion() {
		
		try {
			
			logger.info("### OBTENIENDO VERSION DEL MICRO ms-recursoasignado");
			
			VersionDTO version = new VersionDTO();
			version.setVersion(versionMicroservicio);
			
			logger.info(new Gson().toJson(version));
			String json = new Gson().toJson(version);
			
			return ResponseEntity
		            .ok()
		            .eTag(json) 
		            .body(new Gson().toJson(version));
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
//			Mono<String> error = Mono.just(e.getMessage());
			return null;
//					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}

}
