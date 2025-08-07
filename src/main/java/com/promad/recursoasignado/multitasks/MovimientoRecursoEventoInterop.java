package com.promad.recursoasignado.multitasks;

import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.promad.recursoasignado.clientes.ClienteWeb;
import com.promad.recursoasignado.dto.EventoLlamadaRondaControllerDTO;
import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.form.FormUpdateLlegadaRecAsignado;
import com.promad.recursoasignado.service.IInterOperabilidadService;
import com.promad.recursoasignado.service.RecursosAsignadosAccionesServiceImpl;

public class MovimientoRecursoEventoInterop extends Thread{
	
	private Logger logger = LoggerFactory.getLogger(MovimientoRecursoEventoInterop.class);
	
	private EventoLlamadaRondaControllerDTO evntLlamadaRondaControllerDto;
	
	private ResponseMovimientosRecursoDto res;
	
	private IInterOperabilidadService iInterOperabilidadService;
	

	private String mensaje1;
	private String mensaje2;
	private ClienteWeb clienteWeb;
	private Boolean banderaResp;
	
	private RecursosAsignadosAccionesServiceImpl recursosAsignadosAccionesServiceImpl;
	
	public MovimientoRecursoEventoInterop(Logger logger, EventoLlamadaRondaControllerDTO evntLlamadaRondaControllerDto,
			ResponseMovimientosRecursoDto res, IInterOperabilidadService iInterOperabilidadService,
			String mensaje1, String mensaje2, ClienteWeb clienteWeb,Boolean banderaResp,RecursosAsignadosAccionesServiceImpl recursosAsignadosAccionesServiceImpl
			) {
		super();
		this.logger = logger;
		this.evntLlamadaRondaControllerDto = evntLlamadaRondaControllerDto;
		this.res = res;
		this.iInterOperabilidadService = iInterOperabilidadService;
		

		this.mensaje1=mensaje1;
		this.mensaje2=mensaje2;
		this.clienteWeb=clienteWeb;
		this.banderaResp=banderaResp;
		this.recursosAsignadosAccionesServiceImpl= recursosAsignadosAccionesServiceImpl;
	}

	@Override
	public void run() {
		
		/* itop del recurso */
		FormUpdateLlegadaRecAsignado parametros = new FormUpdateLlegadaRecAsignado();
		parametros.setIdRecurso(evntLlamadaRondaControllerDto.getIdRecurso());
		parametros.setIdEvento(evntLlamadaRondaControllerDto.getIdEvento());
		parametros.setIdInstAsignada(evntLlamadaRondaControllerDto.getIdInstitucionAsignada());
		parametros.setUuid(evntLlamadaRondaControllerDto.getUuid());
		parametros.setUuidOrigen(null);
		parametros.setDeleteIncidente(Boolean.parseBoolean(evntLlamadaRondaControllerDto.getDeleteIncidente()));
		
		try {
			TimeUnit.SECONDS.sleep(30);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("##################### Before to Sleep 30 seconds ..... ");
		logger.info("ITOP movAtendidoEvento FormUpdateLlegadaRecAsignado " + new Gson().toJson(parametros));

		/*LlegaRecursoEventoInterop llegaRecursoEventInterop = new LlegaRecursoEventoInterop(res,
				iInterOperabilidadService, parametros
				,   mensaje1,   mensaje2,   clienteWeb,  banderaResp,  recursosAsignadosAccionesServiceImpl
				
				);
		llegaRecursoEventInterop.start(); */

	}

}
