package com.promad.recursoasignado.dto;

import com.promad.recursoasignado.annotations.Element;
import com.promad.recursoasignado.dto.recurso.BaseDTO;

public class RecursoEnTranferirPersonaDTO extends BaseDTO {
	// RecursoDestino
	private Integer idInstitucion;
	private Integer idGrupoRecurso;
	private String nombre;
	private Integer idRecurso;
	private String nombreRecurso;
	private Integer idZonaPatrullaje;
	private String claveZonaPatrullaje;
	private String contadores;
	private Integer idEvento;
	private Integer idRecursoAsignado;

	// RecursoOrigen
	private Integer idDetenido;
	private String tipo;
	private Integer idInstitucionDestino;
	private String institucionDestino;
	private Integer totalPersonas;
	private Integer idDetenidoLesionadoInstitucion;
	private Integer idDetenidoLesionadoInstitucionTransferido;
	private Integer idInstitucionDestinoTransferido;

	// Derenidos Tranferidos
	private String nombreInstitucion;
	private String clave;
	private Integer personaPorTransferir;
	private String descripcion;
	private Integer idColonia;
	private Integer idMunicipio;
	private Integer idRecursoTransferido;
	private String lugar;

	@Element("v_estatus_actual")
	private Integer estatusActualRecurso;

	// Nuevas Variables
	@Element("id_inst_asignada")
	private Integer idInstitucionAsignada;
	private Integer idRecursoOrigen;
	private String transferidos;
	private Integer idOrigen;

	public Integer getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public Integer getIdGrupoRecurso() {
		return idGrupoRecurso;
	}

	public void setIdGrupoRecurso(Integer idGrupoRecurso) {
		this.idGrupoRecurso = idGrupoRecurso;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getNombreRecurso() {
		return nombreRecurso;
	}

	public void setNombreRecurso(String nombreRecurso) {
		this.nombreRecurso = nombreRecurso;
	}

	public Integer getIdZonaPatrullaje() {
		return idZonaPatrullaje;
	}

	public void setIdZonaPatrullaje(Integer idZonaPatrullaje) {
		this.idZonaPatrullaje = idZonaPatrullaje;
	}

	public String getClaveZonaPatrullaje() {
		return claveZonaPatrullaje;
	}

	public void setClaveZonaPatrullaje(String claveZonaPatrullaje) {
		this.claveZonaPatrullaje = claveZonaPatrullaje;
	}

	public String getContadores() {
		return contadores;
	}

	public void setContadores(String contadores) {
		this.contadores = contadores;
	}

	public Integer getIdRecursoAsignado() {
		return idRecursoAsignado;
	}

	public void setIdRecursoAsignado(Integer idRecursoAsignado) {
		this.idRecursoAsignado = idRecursoAsignado;
	}

	public Integer getIdDetenido() {
		return idDetenido;
	}

	public void setIdDetenido(Integer idDetenido) {
		this.idDetenido = idDetenido;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Integer getIdInstitucionDestino() {
		return idInstitucionDestino;
	}

	public void setIdInstitucionDestino(Integer idInstitucionDestino) {
		this.idInstitucionDestino = idInstitucionDestino;
	}

	public String getInstitucionDestino() {
		return institucionDestino;
	}

	public void setInstitucionDestino(String institucionDestino) {
		this.institucionDestino = institucionDestino;
	}

	public Integer getTotalPersonas() {
		return totalPersonas;
	}

	public void setTotalPersonas(Integer totalPersonas) {
		this.totalPersonas = totalPersonas;
	}

	public Integer getIdDetenidoLesionadoInstitucion() {
		return idDetenidoLesionadoInstitucion;
	}

	public void setIdDetenidoLesionadoInstitucion(Integer idDetenidoLesionadoInstitucion) {
		this.idDetenidoLesionadoInstitucion = idDetenidoLesionadoInstitucion;
	}

	public Integer getIdDetenidoLesionadoInstitucionTransferido() {
		return idDetenidoLesionadoInstitucionTransferido;
	}

	public void setIdDetenidoLesionadoInstitucionTransferido(Integer idDetenidoLesionadoInstitucionTransferido) {
		this.idDetenidoLesionadoInstitucionTransferido = idDetenidoLesionadoInstitucionTransferido;
	}

	public String getNombreInstitucion() {
		return nombreInstitucion;
	}

	public void setNombreInstitucion(String nombreInstitucion) {
		this.nombreInstitucion = nombreInstitucion;
	}

	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

	public Integer getPersonaPorTransferir() {
		return personaPorTransferir;
	}

	public void setPersonaPorTransferir(Integer personaPorTransferir) {
		this.personaPorTransferir = personaPorTransferir;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getIdColonia() {
		return idColonia;
	}

	public void setIdColonia(Integer idColonia) {
		this.idColonia = idColonia;
	}

	public Integer getIdMunicipio() {
		return idMunicipio;
	}

	public void setIdMunicipio(Integer idMunicipio) {
		this.idMunicipio = idMunicipio;
	}

	public Integer getIdRecursoTransferido() {
		return idRecursoTransferido;
	}

	public void setIdRecursoTransferido(Integer idRecursoTransferido) {
		this.idRecursoTransferido = idRecursoTransferido;
	}

	public String getLugar() {
		return lugar;
	}

	public void setLugar(String lugar) {
		this.lugar = lugar;
	}

	public Integer getIdInstitucionDestinoTransferido() {
		return idInstitucionDestinoTransferido;
	}

	public void setIdInstitucionDestinoTransferido(Integer idInstitucionDestinoTransferido) {
		this.idInstitucionDestinoTransferido = idInstitucionDestinoTransferido;
	}

	public Integer getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}

	public Integer getEstatusActualRecurso() {
		return estatusActualRecurso;
	}

	public void setEstatusActualRecurso(Integer estatusActualRecurso) {
		this.estatusActualRecurso = estatusActualRecurso;
	}

	public Integer getIdInstitucionAsignada() {
		return idInstitucionAsignada;
	}

	public void setIdInstitucionAsignada(Integer idInstitucionAsignada) {
		this.idInstitucionAsignada = idInstitucionAsignada;
	}

	public Integer getIdRecursoOrigen() {
		return idRecursoOrigen;
	}

	public void setIdRecursoOrigen(Integer idRecursoOrigen) {
		this.idRecursoOrigen = idRecursoOrigen;
	}

	public String getTransferidos() {
		return transferidos;
	}

	public void setTransferidos(String transferidos) {
		this.transferidos = transferidos;
	}

	public Integer getIdOrigen() {
		return idOrigen;
	}

	public void setIdOrigen(Integer idOrigen) {
		this.idOrigen = idOrigen;
	}

}
