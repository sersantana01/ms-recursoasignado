package com.promad.recursoasignado.dto;

public class EntradaSalidaInstitucionesDTO {
	private Integer idEvento;
	private Integer idRecurso;
	private Integer idInstitucion;
	private Integer idDetenidoLesionado;
	private Integer idInstitucionEntregado;
	private Integer idInstitucionDestino;
	private Integer idSupervisor;
	private Integer uuid;
	private Integer creadoPor;
	private Integer modificadoPor;
	private String observaciones;
	private String institucion;
	private Boolean derechohabiente;
	private String edad;
	private String domicilio;
	private String idTipoLesionado;
	private String idRolPersonaInv;

	private String tipo;
	private String recibido;
	private String nombre;
	private String sexo;
	private String uuidOrigen;
	private String mensajeWS;
	private String idEstatus;
	private String fechaInicio;
	private String guidItop;

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public Integer getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}

	public Integer getIdRecurso() {
		return idRecurso;
	}

	public void setIdRecurso(Integer idRecurso) {
		this.idRecurso = idRecurso;
	}

	public Integer getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public Integer getIdDetenidoLesionado() {
		return idDetenidoLesionado;
	}

	public void setIdDetenidoLesionado(Integer idDetenidoLesionado) {
		this.idDetenidoLesionado = idDetenidoLesionado;
	}

	public Integer getIdInstitucionEntregado() {
		return idInstitucionEntregado;
	}

	public void setIdInstitucionEntregado(Integer idInstitucionEntregado) {
		this.idInstitucionEntregado = idInstitucionEntregado;
	}

	public Integer getIdInstitucionDestino() {
		return idInstitucionDestino;
	}

	public void setIdInstitucionDestino(Integer idInstitucionDestino) {
		this.idInstitucionDestino = idInstitucionDestino;
	}

	public Integer getIdSupervisor() {
		return idSupervisor;
	}

	public void setIdSupervisor(Integer idSupervisor) {
		this.idSupervisor = idSupervisor;
	}

	public Integer getUuid() {
		return uuid;
	}

	public void setUuid(Integer uuid) {
		this.uuid = uuid;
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

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getInstitucion() {
		return institucion;
	}

	public void setInstitucion(String institucion) {
		this.institucion = institucion;
	}

	public Boolean getDerechohabiente() {
		return derechohabiente;
	}

	public void setDerechohabiente(Boolean derechohabiente) {
		this.derechohabiente = derechohabiente;
	}

	public String getEdad() {
		return edad;
	}

	public void setEdad(String edad) {
		this.edad = edad;
	}

	public String getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	public String getIdTipoLesionado() {
		return idTipoLesionado;
	}

	public void setIdTipoLesionado(String idTipoLesionado) {
		this.idTipoLesionado = idTipoLesionado;
	}

	public String getIdRolPersonaInv() {
		return idRolPersonaInv;
	}

	public void setIdRolPersonaInv(String idRolPersonaInv) {
		this.idRolPersonaInv = idRolPersonaInv;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getRecibido() {
		return recibido;
	}

	public void setRecibido(String recibido) {
		this.recibido = recibido;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(String uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

	public String getMensajeWS() {
		return mensajeWS;
	}

	public void setMensajeWS(String mensajeWS) {
		this.mensajeWS = mensajeWS;
	}

	public String getIdEstatus() {
		return idEstatus;
	}

	public void setIdEstatus(String idEstatus) {
		this.idEstatus = idEstatus;
	}

	public String getGuidItop() {
		return guidItop;
	}

	public void setGuidItop(String guidItop) {
		this.guidItop = guidItop;
	}

	@Override
	public String toString() {
		return "EntradaSalidaInstitucionesDTO [idEvento=" + idEvento + ", idRecurso=" + idRecurso + ", idInstitucion="
				+ idInstitucion + ", idDetenidoLesionado=" + idDetenidoLesionado + ", idInstitucionEntregado="
				+ idInstitucionEntregado + ", idInstitucionDestino=" + idInstitucionDestino + ", idSupervisor="
				+ idSupervisor + ", uuid=" + uuid + ", creadoPor=" + creadoPor + ", modificadoPor=" + modificadoPor
				+ ", observaciones=" + observaciones + ", institucion=" + institucion + ", derechohabiente="
				+ derechohabiente + ", edad=" + edad + ", domicilio=" + domicilio + ", idTipoLesionado="
				+ idTipoLesionado + ", idRolPersonaInv=" + idRolPersonaInv + ", tipo=" + tipo + ", recibido=" + recibido
				+ ", nombre=" + nombre + ", sexo=" + sexo + ", uuidOrigen=" + uuidOrigen + ", mensajeWS=" + mensajeWS
				+ ", idEstatus=" + idEstatus + "]";
	}

}
