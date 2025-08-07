package com.promad.recursoasignado.dto.eventoronda;

import java.util.List;

public class Evento {

	String uuid;
	String origen;
	String numero_telefono;
	String folio;
	String id_dispositivo_reportado;
	String fecha_inicio;
	String fecha_fin;
	String id_origen;
	String id_motivo;
	String estatus;
	String prioridad;
	String id_contacto;
	String tipo_denunciante;
	String estatus_captura;
	String id_punto_interes;
	String id_macro_evento;
	String estatus_llamada_recibida;
	String tiempo_abandono;
	String tiempo_espera;
	String extension_telefonica;
	String direccion_ip;
	String canal;
	String numero_agente_telefonia;
	String nombre_archivo_grabacion;
	String prefolio;
	String creado_por;
	String fecha_evento;
	List<DireccionEventoDto> direccion_evento;
	List<DescripcionEvento> descripcion_evento;
	List<InstitucionAsignad> institucion_asignada;
	List<ZonaPatrullaje> zp_evento;

	DenuncianteEvento denunciante;
	String fecha_recepcion;
	String fecha_transmision;
	String segundos_fecha_inicio;

	String id_localidad;
	String idCamara;
	String callePrincipal;
	String entreCalle;
	String yCalle;
	String lugar;
	String soloReporte;
	String numero;
	String observaciones;
	String detalle_lugar;
	String codigoPostal;
	String idTipoCierre;
	String id_recurso_origen;
	

	public String getId_recurso_origen() {
		return id_recurso_origen;
	}

	public void setId_recurso_origen(String id_recurso_origen) {
		this.id_recurso_origen = id_recurso_origen;
	}

	public String getId_localidad() {
		return id_localidad;
	}

	public void setId_localidad(String id_localidad) {
		this.id_localidad = id_localidad;
	}

	public String getIdCamara() {
		return idCamara;
	}

	public void setIdCamara(String idCamara) {
		this.idCamara = idCamara;
	}

	public String getCallePrincipal() {
		return callePrincipal;
	}

	public void setCallePrincipal(String callePrincipal) {
		this.callePrincipal = callePrincipal;
	}

	public String getEntreCalle() {
		return entreCalle;
	}

	public void setEntreCalle(String entreCalle) {
		this.entreCalle = entreCalle;
	}

	public String getyCalle() {
		return yCalle;
	}

	public void setyCalle(String yCalle) {
		this.yCalle = yCalle;
	}

	public String getLugar() {
		return lugar;
	}

	public void setLugar(String lugar) {
		this.lugar = lugar;
	}

	public String getSoloReporte() {
		return soloReporte;
	}

	public void setSoloReporte(String soloReporte) {
		this.soloReporte = soloReporte;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getDetalle_lugar() {
		return detalle_lugar;
	}

	public void setDetalle_lugar(String detalle_lugar) {
		this.detalle_lugar = detalle_lugar;
	}

	public String getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public String getIdTipoCierre() {
		return idTipoCierre;
	}

	public void setIdTipoCierre(String idTipoCierre) {
		this.idTipoCierre = idTipoCierre;
	}

	public String getSegundos_fecha_inicio() {
		return segundos_fecha_inicio;
	}

	public void setSegundos_fecha_inicio(String segundos_fecha_inicio) {
		this.segundos_fecha_inicio = segundos_fecha_inicio;
	}

	public String getFecha_transmision() {
		return fecha_transmision;
	}

	public void setFecha_transmision(String fecha_transmision) {
		this.fecha_transmision = fecha_transmision;
	}

	public String getFecha_recepcion() {
		return fecha_recepcion;
	}

	public void setFecha_recepcion(String fecha_recepcion) {
		this.fecha_recepcion = fecha_recepcion;
	}

	public String getFecha_evento() {
		return fecha_evento;
	}

	public void setFecha_evento(String fecha_evento) {
		this.fecha_evento = fecha_evento;
	}

	public DenuncianteEvento getDenunciante() {
		return denunciante;
	}

	public void setDenunciante(DenuncianteEvento denunciante) {
		this.denunciante = denunciante;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getNumero_telefono() {
		return numero_telefono;
	}

	public void setNumero_telefono(String numero_telefono) {
		this.numero_telefono = numero_telefono;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public String getId_dispositivo_reportado() {
		return id_dispositivo_reportado;
	}

	public void setId_dispositivo_reportado(String id_dispositivo_reportado) {
		this.id_dispositivo_reportado = id_dispositivo_reportado;
	}

	public String getFecha_inicio() {
		return fecha_inicio;
	}

	public void setFecha_inicio(String fecha_inicio) {
		this.fecha_inicio = fecha_inicio;
	}

	public String getFecha_fin() {
		return fecha_fin;
	}

	public void setFecha_fin(String fecha_fin) {
		this.fecha_fin = fecha_fin;
	}

	public String getId_origen() {
		return id_origen;
	}

	public void setId_origen(String id_origen) {
		this.id_origen = id_origen;
	}

	public String getId_motivo() {
		return id_motivo;
	}

	public void setId_motivo(String id_motivo) {
		this.id_motivo = id_motivo;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getPrioridad() {
		return prioridad;
	}

	public void setPrioridad(String prioridad) {
		this.prioridad = prioridad;
	}

	public String getId_contacto() {
		return id_contacto;
	}

	public void setId_contacto(String id_contacto) {
		this.id_contacto = id_contacto;
	}

	public String getTipo_denunciante() {
		return tipo_denunciante;
	}

	public void setTipo_denunciante(String tipo_denunciante) {
		this.tipo_denunciante = tipo_denunciante;
	}

	public String getEstatus_captura() {
		return estatus_captura;
	}

	public void setEstatus_captura(String estatus_captura) {
		this.estatus_captura = estatus_captura;
	}

	public String getId_punto_interes() {
		return id_punto_interes;
	}

	public void setId_punto_interes(String id_punto_interes) {
		this.id_punto_interes = id_punto_interes;
	}

	public String getId_macro_evento() {
		return id_macro_evento;
	}

	public void setId_macro_evento(String id_macro_evento) {
		this.id_macro_evento = id_macro_evento;
	}

	public String getEstatus_llamada_recibida() {
		return estatus_llamada_recibida;
	}

	public void setEstatus_llamada_recibida(String estatus_llamada_recibida) {
		this.estatus_llamada_recibida = estatus_llamada_recibida;
	}

	public String getTiempo_abandono() {
		return tiempo_abandono;
	}

	public void setTiempo_abandono(String tiempo_abandono) {
		this.tiempo_abandono = tiempo_abandono;
	}

	public String getTiempo_espera() {
		return tiempo_espera;
	}

	public void setTiempo_espera(String tiempo_espera) {
		this.tiempo_espera = tiempo_espera;
	}

	public String getExtension_telefonica() {
		return extension_telefonica;
	}

	public void setExtension_telefonica(String extension_telefonica) {
		this.extension_telefonica = extension_telefonica;
	}

	public String getDireccion_ip() {
		return direccion_ip;
	}

	public void setDireccion_ip(String direccion_ip) {
		this.direccion_ip = direccion_ip;
	}

	public String getCanal() {
		return canal;
	}

	public void setCanal(String canal) {
		this.canal = canal;
	}

	public String getNumero_agente_telefonia() {
		return numero_agente_telefonia;
	}

	public void setNumero_agente_telefonia(String numero_agente_telefonia) {
		this.numero_agente_telefonia = numero_agente_telefonia;
	}

	public String getNombre_archivo_grabacion() {
		return nombre_archivo_grabacion;
	}

	public void setNombre_archivo_grabacion(String nombre_archivo_grabacion) {
		this.nombre_archivo_grabacion = nombre_archivo_grabacion;
	}

	public String getPrefolio() {
		return prefolio;
	}

	public void setPrefolio(String prefolio) {
		this.prefolio = prefolio;
	}

	public String getCreado_por() {
		return creado_por;
	}

	public void setCreado_por(String creado_por) {
		this.creado_por = creado_por;
	}

	public List<DireccionEventoDto> getDireccion_evento() {
		return direccion_evento;
	}

	public void setDireccion_evento(List<DireccionEventoDto> direccion_evento) {
		this.direccion_evento = direccion_evento;
	}

	public List<DescripcionEvento> getDescripcion_evento() {
		return descripcion_evento;
	}

	public void setDescripcion_evento(List<DescripcionEvento> descripcion_evento) {
		this.descripcion_evento = descripcion_evento;
	}

	public List<InstitucionAsignad> getInstitucion_asignada() {
		return institucion_asignada;
	}

	public void setInstitucion_asignada(List<InstitucionAsignad> institucion_asignada) {
		this.institucion_asignada = institucion_asignada;
	}

	public List<ZonaPatrullaje> getZp_evento() {
		return zp_evento;
	}

	public void setZp_evento(List<ZonaPatrullaje> zp_evento) {
		this.zp_evento = zp_evento;
	}

	public String getOrigen() {
		return origen;
	}

	public void setOrigen(String origen) {
		this.origen = origen;
	}
	
	

}
