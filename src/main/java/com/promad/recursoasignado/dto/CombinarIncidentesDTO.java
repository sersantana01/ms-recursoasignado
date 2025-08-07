package com.promad.recursoasignado.dto;

import com.promad.recursoasignado.annotations.Element;
import com.promad.recursoasignado.dto.recurso.BaseDTO;

public class CombinarIncidentesDTO extends BaseDTO {
	@Element("direccion_ip")
	private String direccionIp;
	@Element("id_evento_asociado")
	private Integer idEventoAsociado;
	@Element("id_primer_evento")
	private Integer idPrimerEvento;
	@Element("inst_asignada_asociado")
	private Integer instAsignadaAsociado;
	@Element("inst_asignada_primera")
	private Integer instAsignadaPrimera;
	@Element("tipo_recurrente")
	private String tipoRecurrente;
	@Element("uuidOrigen")
	private String uuidOrigen = "0";
	@Element("id_institucion")
	private String idInstitucion;
	
	private String name;
	@Element("guid_itop")
	private String guidItop;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

	public String getDireccionIp() {
		return direccionIp;
	}

	public void setDireccionIp(String direccionIp) {
		this.direccionIp = direccionIp;
	}

	public Integer getIdEventoAsociado() {
		return idEventoAsociado;
	}

	public void setIdEventoAsociado(Integer idEventoAsociado) {
		this.idEventoAsociado = idEventoAsociado;
	}

	public Integer getIdPrimerEvento() {
		return idPrimerEvento;
	}

	public void setIdPrimerEvento(Integer idPrimerEvento) {
		this.idPrimerEvento = idPrimerEvento;
	}

	public Integer getInstAsignadaAsociado() {
		return instAsignadaAsociado;
	}

	public void setInstAsignadaAsociado(Integer instAsignadaAsociado) {
		this.instAsignadaAsociado = instAsignadaAsociado;
	}

	public Integer getInstAsignadaPrimera() {
		return instAsignadaPrimera;
	}

	public void setInstAsignadaPrimera(Integer instAsignadaPrimera) {
		this.instAsignadaPrimera = instAsignadaPrimera;
	}

	public String getTipoRecurrente() {
		return tipoRecurrente;
	}

	public void setTipoRecurrente(String tipoRecurrente) {
		this.tipoRecurrente = tipoRecurrente;
	}

	public String getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(String idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getGuidItop() {
		return guidItop;
	}

	public void setGuidItop(String guidItop) {
		this.guidItop = guidItop;
	}

}
