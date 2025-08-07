package com.promad.recursoasignado.form;

public class FormInsertDetenidosEvento {

	private String uuidOrigen;
	private String uuid;
	private String idRecurso;
	private String cantidadDetenidos;
	private String idInstDestinoDetenidos;
	private String creadoPor;
	private String idEvento;
	private String fecha;

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(String idRecurso) {
		this.idRecurso = idRecurso;
	}

	public String getCantidadDetenidos() {
		return cantidadDetenidos;
	}

	public void setCantidadDetenidos(String cantidadDetenidos) {
		this.cantidadDetenidos = cantidadDetenidos;
	}

	public String getIdInstDestinoDetenidos() {
		return idInstDestinoDetenidos;
	}

	public void setIdInstDestinoDetenidos(String idInstDestinoDetenidos) {
		this.idInstDestinoDetenidos = idInstDestinoDetenidos;
	}

	public String getCreadoPor() {
		return creadoPor;
	}

	public void setCreadoPor(String creadoPor) {
		this.creadoPor = creadoPor;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

	// uuid, id_recurso, c_detenidos, id_inst_destino_detenido, c_lesionados,
	// id_inst_destino_lesionado, creado_por

}
