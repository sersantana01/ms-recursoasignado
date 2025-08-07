/**
 * 
 * @author Emmanuel Cervantes
 *  
 * Revision 2019.08.15 (Emmanuel Cervantes)
 * 
 * 
 */
package com.promad.recursoasignado.dto;

import com.promad.recursoasignado.annotations.Element;
import com.promad.recursoasignado.annotations.Id;
import com.promad.recursoasignado.dto.recurso.BaseDTO;

public class ProgramasEspecialesRazonamientoDTO extends BaseDTO {
	@Id
	@Element("id_tipo_cierre")
	private Integer idTipoCierre;
	@Element("nombre_tipo")
	private String nombreTipo;
	@Element("tipo")
	private String tipo;
	@Element("no_atendido")
	private String noAtendido;
	@Element("lleva_personas")
	private String llevaPersonas;

	public Integer getIdTipoCierre() {
		return idTipoCierre;
	}

	public void setIdTipoCierre(Integer idTipoCierre) {
		this.idTipoCierre = idTipoCierre;
	}

	public String getNombreTipo() {
		return nombreTipo;
	}

	public void setNombreTipo(String nombreTipo) {
		this.nombreTipo = nombreTipo;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getNoAtendido() {
		return noAtendido;
	}

	public void setNoAtendido(String noAtendido) {
		this.noAtendido = noAtendido;
	}

	public String getLlevaPersonas() {
		return llevaPersonas;
	}

	public void setLlevaPersonas(String llevaPersonas) {
		this.llevaPersonas = llevaPersonas;
	}

}
