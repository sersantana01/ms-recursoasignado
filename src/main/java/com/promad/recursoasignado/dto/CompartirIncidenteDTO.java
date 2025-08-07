package com.promad.recursoasignado.dto;

import com.promad.recursoasignado.annotations.Element;
import com.promad.recursoasignado.dto.recurso.BaseDTO;

public class CompartirIncidenteDTO extends BaseDTO {
	@Element("id_rol_usuario")
	private Integer idRolUsuario;
	@Element("id_institucion")
	private Integer idInstitucion;
	@Element("id_zona_patrullaje")
	private Integer idZonaPatrullaje;
	@Element("nombre_institucion")
	private String nombreInstitucion;
	@Element("clave_zona_patrullaje")
	private String claveZonaPatrullaje;
	@Element("id_usuario")
	private Integer idUsuario;
	@Element("cuenta")
	private String cuenta;
	@Element("nombre")
	private String nombre;

	public Integer getIdRolUsuario() {
		return idRolUsuario;
	}

	public void setIdRolUsuario(Integer idRolUsuario) {
		this.idRolUsuario = idRolUsuario;
	}

	public Integer getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public Integer getIdZonaPatrullaje() {
		return idZonaPatrullaje;
	}

	public void setIdZonaPatrullaje(Integer idZonaPatrullaje) {
		this.idZonaPatrullaje = idZonaPatrullaje;
	}

	public String getNombreInstitucion() {
		return nombreInstitucion;
	}

	public void setNombreInstitucion(String nombreInstitucion) {
		this.nombreInstitucion = nombreInstitucion;
	}

	public String getClaveZonaPatrullaje() {
		return claveZonaPatrullaje;
	}

	public void setClaveZonaPatrullaje(String claveZonaPatrullaje) {
		this.claveZonaPatrullaje = claveZonaPatrullaje;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}
