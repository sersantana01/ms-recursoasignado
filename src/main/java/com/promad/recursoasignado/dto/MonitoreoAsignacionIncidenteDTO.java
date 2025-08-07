package com.promad.recursoasignado.dto;

import com.promad.recursoasignado.annotations.Element;
import com.promad.recursoasignado.dto.recurso.BaseDTO;

public class MonitoreoAsignacionIncidenteDTO extends BaseDTO {

	@Element("id_estado")
	private Integer idEstado;
	@Element("id_municipio")
	private Integer idMunicipio;
	@Element("folio")
	private String folio;
	@Element("prioridad")
	private String prioridad;
	@Element("id_institucion")
	private Integer idInstitucion;
	@Element("nombre_institucion")
	private String nombreInstitucion;
	@Element("clave_sector")
	private String claveSector;
	@Element("clave_cuadrante")
	private String claveCuadrante;
	@Element("clave_zona_patrullaje")
	private String claveZonaPatrullaje;
	@Element("nombre_motivo")
	private String nombreMotivo;
	@Element("cuenta")
	private String cuenta;
	@Element("id_rol_usuario")
	private Integer idRolUsuario;

	public Integer getIdRolUsuario() {
		return idRolUsuario;
	}

	public void setIdRolUsuario(Integer idRolUsuario) {
		this.idRolUsuario = idRolUsuario;
	}

	public Integer getIdEstado() {
		return idEstado;
	}

	public void setIdEstado(Integer idEstado) {
		this.idEstado = idEstado;
	}

	public Integer getIdMunicipio() {
		return idMunicipio;
	}

	public void setIdMunicipio(Integer idMunicipio) {
		this.idMunicipio = idMunicipio;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public String getPrioridad() {
		return prioridad;
	}

	public void setPrioridad(String prioridad) {
		this.prioridad = prioridad;
	}

	public Integer getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getNombreInstitucion() {
		return nombreInstitucion;
	}

	public void setNombreInstitucion(String nombreInstitucion) {
		this.nombreInstitucion = nombreInstitucion;
	}

	public String getClaveSector() {
		return claveSector;
	}

	public void setClaveSector(String claveSector) {
		this.claveSector = claveSector;
	}

	public String getClaveCuadrante() {
		return claveCuadrante;
	}

	public void setClaveCuadrante(String claveCuadrante) {
		this.claveCuadrante = claveCuadrante;
	}

	public String getClaveZonaPatrullaje() {
		return claveZonaPatrullaje;
	}

	public void setClaveZonaPatrullaje(String claveZonaPatrullaje) {
		this.claveZonaPatrullaje = claveZonaPatrullaje;
	}

	public String getNombreMotivo() {
		return nombreMotivo;
	}

	public void setNombreMotivo(String nombreMotivo) {
		this.nombreMotivo = nombreMotivo;
	}

	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

}
