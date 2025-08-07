package com.promad.recursoasignado.dto.recurso;

import com.promad.recursoasignado.annotations.Element;
import com.promad.recursoasignado.annotations.Id;

public class CatalogoEscolaridadDTO {

	@Id
	@Element("id_escolaridad")
	private Integer idEscolaridad;
	@Element("nombre_escolaridad")
	private String nombreEscolaridad;
	private String uuid;
	private Integer creadoPor;
	private Integer modificadoPor;

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getNombreEscolaridad() {
		return nombreEscolaridad;
	}

	public void setNombreEscolaridad(String nombreEscolaridad) {
		this.nombreEscolaridad = nombreEscolaridad;
	}

	public Integer getIdEscolaridad() {
		return idEscolaridad;
	}

	public void setIdEscolaridad(Integer idEscolaridad) {
		this.idEscolaridad = idEscolaridad;
	}

	public Integer getCreadoPor() {
		return creadoPor;
	}

	public void setCreadoPor(Integer creadoPor) {
		this.creadoPor = creadoPor;
	}

	public Integer getModificadoPor() {
		return modificadoPor;
	}

	public void setModificadoPor(Integer modificadoPor) {
		this.modificadoPor = modificadoPor;
	}

}
