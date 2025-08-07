package com.promad.recursoasignado.service;

import org.springframework.http.ResponseEntity;

import com.promad.recursoasignado.dto.interoperabilidad.InterRecurso;

public interface IInterOperabilidadService {

	public ResponseEntity<String> notificarInteroperavilidadCaminoEvento(Object caminoEvento);

	public ResponseEntity<String> notificarInteroperavilidadLlegadaEvento(Object llegadaEvento);

	public void notificarInteroperavilidadRetiroEvento(Object retiroEvento);

	public String obtenerInstAsignadasDespachador(String idRecurso, String idInstAsignada, String idEvento,
			String uuid);

	public InterRecurso obtenerObjetoInter(String idRecurso, String idEvento, String idInstitucionAsignada, String uuid,
			String uuidOrigen, String idDetenidoLesionadoInst, String id, String idRecursoAsignado,String parteInformativo,String fecha);

	
	public InterRecurso obtenerObjetoInter(String idRecurso, String idEvento, String idInstitucionAsignada, String uuid,
			String uuidOrigen, String idDetenidoLesionadoInst, String id, String idRecursoAsignado);

	public void notificarInteroperabilidadDetenidoEvento(Object detenidoEvento);

	public void notificarInteroperabilidadDetenidosDetalle(Object detenidoDetalle);

	public void notificarInteroperabilidadMuertoEvento(Object detenidoEvento);

	public void notificarInteroperabilidadMuertoDetalle(Object detenidoDetalle);

	public void notificarInteroperabilidadLesionadoEvento(Object lesionadoEvento);

	public void notificarInteroperabilidadLesionadoDetalle(Object lesionadoDetalle);

	public void notificarInteroperabilidadRazonamientoInstitucion(Object razonamiento);

	public void notificarInteroperavilidadCancelarRecurso(Object jsonFormPersona);

	public void notificarInteroperavilidadAgregarEstatusRecurso(Object jsonFormPersona);

	public void notificarInteroperavilidadSalidaPuntoFijo(Object jsonFormPersona);

	public void notificarInteroperavilidadRevisionRecurso(Object jsonFormPersona);

	public void notificarInteroperavilidadCerrarRevisionRecurso(Object jsonFormPersona);

	public void notificarInteroperavilidadInactivoTemporamenteActualizar(Object jsonFormPersona);

	public void notificarInteroperavilidadInactivoTemporamente(Object jsonFormPersona);

	public void notificarInteroperavilidadAsociados(Object jsonFormAsociados);

	public void notificarInteroperavilidadActualizarRecursoEstatusTraslados(Object jsonFormPersona);

	public void notificarInteroperavilidadMovimientoEnInstitucion(Object jsonFormPersona);

	void entradaSalidaInstituciones(Object entradaSalidaInstituciones);
	void notificarSigaEstusUnidad(String uudi, String idRecurso , String idEvento  );
}
