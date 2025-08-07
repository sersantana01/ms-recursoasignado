package com.promad.recursoasignado.dto;

import com.promad.recursoasignado.dto.recurso.BaseDTO;

public class RecursoEnTranferirPersonasDTO extends BaseDTO {
	private Integer idGrupoRecurso;
	private String nombre;
	private Integer idRecurso;
	private String nombreRecurso;
	private Integer idZonaPAtrullaje;
	private String claveZonaPatrullaje;
	private Integer id_institucion;
	private Integer idRecursoAsigando;

	// Recurso Origen
	private Integer idDetenido;
	private String tipo;
	private Integer idInstitucionDestino;
	private String institucionDestino;
	private Integer totalPersonas;
	private Integer idDetenidoLesionadoInstitucion;

	// Detenidos Transferidos
	private String nombreInstitucion;
	private String clave;
	private Integer idDetenidosLesionadosInstitucionTransferido;

	// Contadores

	private Integer perosnasPorTranferir;
	private String descripcion;
	private Integer idColonia;
	private Integer idMunicipio;
	private String lugar;
	private Integer idInstititucionDestinoTranferir;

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

	public Integer getIdZonaPAtrullaje() {
		return idZonaPAtrullaje;
	}

	public void setIdZonaPAtrullaje(Integer idZonaPAtrullaje) {
		this.idZonaPAtrullaje = idZonaPAtrullaje;
	}

	public String getClaveZonaPatrullaje() {
		return claveZonaPatrullaje;
	}

	public void setClaveZonaPatrullaje(String claveZonaPatrullaje) {
		this.claveZonaPatrullaje = claveZonaPatrullaje;
	}

	public Integer getId_institucion() {
		return id_institucion;
	}

	public void setId_institucion(Integer id_institucion) {
		this.id_institucion = id_institucion;
	}

	public Integer getIdRecursoAsigando() {
		return idRecursoAsigando;
	}

	public void setIdRecursoAsigando(Integer idRecursoAsigando) {
		this.idRecursoAsigando = idRecursoAsigando;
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

	public Integer getIdDetenidosLesionadosInstitucionTransferido() {
		return idDetenidosLesionadosInstitucionTransferido;
	}

	public void setIdDetenidosLesionadosInstitucionTransferido(Integer idDetenidosLesionadosInstitucionTransferido) {
		this.idDetenidosLesionadosInstitucionTransferido = idDetenidosLesionadosInstitucionTransferido;
	}

	public Integer getPerosnasPorTranferir() {
		return perosnasPorTranferir;
	}

	public void setPerosnasPorTranferir(Integer perosnasPorTranferir) {
		this.perosnasPorTranferir = perosnasPorTranferir;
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

	public String getLugar() {
		return lugar;
	}

	public void setLugar(String lugar) {
		this.lugar = lugar;
	}

	public Integer getIdInstititucionDestinoTranferir() {
		return idInstititucionDestinoTranferir;
	}

	public void setIdInstititucionDestinoTranferir(Integer idInstititucionDestinoTranferir) {
		this.idInstititucionDestinoTranferir = idInstititucionDestinoTranferir;
	}

}
