package com.promad.recursoasignado.controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import reactor.core.publisher.Mono;

@Api(value = "Eventos", description = "Permite operaciones con GIT")
@RestController(value = "Git")
@RequestMapping("api/ms-recursoasignado")
//@PropertySource("classpath:version.properties")
 @PropertySource(value="classpath:gitinfo.properties" ,ignoreResourceNotFound=true)
//@PropertySource(value="/build/resources/main/version.properties" ,ignoreResourceNotFound=true)
public class GitController {


	@Value(value="${git.version:#{null}}" )
	private String gitVersion;
	
	@Value(value="${git.abbreviated.version:#{null}}" )
	private String gitAbbVersion;

	@Value(value="${git.author:#{null}}" )
	private String gitAuthor;	

	@Value(value="${git.branch:#{null}}" )
	private String gitBranch;

	@Value(value="${git.email:#{null}}" )
	private String gitEmail;	

	@Value(value="${git.message:#{null}}" )
	private String gitMessage;

	@Value(value="${git.time:#{null}}" )
	private String gitTime;
	 
	
	@ApiOperation(value = "Obtener motivos por centro")
	@PostMapping("/getGit")
	@RequestMapping(value = "/getGit", method = RequestMethod.POST )
	public Mono<ResponseEntity<String>> obtenerMotivos(   ) {
		try {
			 
			String gitInfo="{ ";
			gitInfo+= " \"branch\":\""+ gitBranch+"\",";
			gitInfo+= " \"authorName\":\""+ gitAuthor+"\",";
			gitInfo+= " \"authorEmail\":\""+ gitEmail+"\",";
			gitInfo+= " \"commitMessage\":\""+ gitMessage+"\",";
			gitInfo+= " \"commitTime\":\""+  gitTime +"\",";
			gitInfo+= " \"fullVersion\":\""+ gitVersion+"\",";
			gitInfo+= " \"abbVersion\":\""+ gitAbbVersion+"\",";
			gitInfo+=" }";
			
			
			return  Mono.just(gitInfo).map(saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.OK))
					.defaultIfEmpty(new ResponseEntity<String>(HttpStatus.NOT_FOUND));
		} catch (Exception e) {
			Mono<String> error = Mono.just(e.getMessage());
			return error.map(
					saveInformcion -> new ResponseEntity<String>(saveInformcion, HttpStatus.INTERNAL_SERVER_ERROR));
		}

	}
	 

}
