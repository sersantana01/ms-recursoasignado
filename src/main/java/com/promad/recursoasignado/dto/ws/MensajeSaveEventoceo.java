package com.promad.recursoasignado.dto.ws;

import java.util.List;
import com.promad.recursoasignado.dto.InstitucionAsignadasNuevasSaveEWs;

public class MensajeSaveEventoceo {

	private String idEvento;
	private String fecha;
	private String motivo;
	private String prioridad;
	private List<InstitucionAsignadasNuevasSaveEWs> idInstAsignada;
	private String direccion;
	private String latitud;
	private String longitud;

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public String getPrioridad() {
		return prioridad;
	}

	public void setPrioridad(String prioridad) {
		this.prioridad = prioridad;
	}

	public List<InstitucionAsignadasNuevasSaveEWs> getIdInstAsignada() {
		return idInstAsignada;
	}

	public void setIdInstAsignada(List<InstitucionAsignadasNuevasSaveEWs> list) {
		this.idInstAsignada = list;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getLatitud() {
		return latitud;
	}

	public void setLatitud(String latitud) {
		this.latitud = latitud;
	}

	public String getLongitud() {
		return longitud;
	}

	public void setLongitud(String longitud) {
		this.longitud = longitud;
	}
}
