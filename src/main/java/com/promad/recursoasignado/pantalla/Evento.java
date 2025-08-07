package com.promad.recursoasignado.pantalla;

import java.util.List;

public class Evento {

	String uuid;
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
	List<DireccionEventoDto> direccion_evento;
	List<DescripcionEvento> descripcion_evento;
	List<InstitucionAsignad> institucion_asignada;
	List<ZonaPatrullaje> zp_evento;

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

}
