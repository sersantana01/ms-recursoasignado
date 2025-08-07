package com.promad.recursoasignado.dto;

import java.util.List;

import com.promad.recursoasignado.dto.eventoronda.DescripcionEvento;

public class EventoDto { // CLASE PARA RECIBIR UN EVENTO CON SUS DATOS DE REGISTRO

	private String idIntersistema;
	private String noTelefono;
	private String duracion;
	private String origen;
	private String descripcion;
	private String nombreMotivo;
	private String estado;
	private String municipio;
	private String colonia;
	private String calle;
	private String entreCalle;
	private String yCalle;
	private String numero;
	private String ejeX;
	private String ejeY;
	private String nombreDenunciante;
	private String apellidoPaternoDenunciante;
	private String apellidoMaternoDenunciante;

	private String opcional_1; // FECHA INICIO
	private String opcional_2; // PRIORIDAD
	private String opcional_3;
	private String opcional_4;
	private String opcional_5;
	private String opcional_6;
	
	private String idOrigenUbicacion;
	private String motivo;
	private String id_motivo;
	//private List<String> descripcion;

	private String actualizaDescripcion;
	private String prioridad;
	private String numeroTelefonico;
	private String idDispositivoReportado;
	private String fechaInicio;
	private String fechaFin;
	private String estatus;
	private String idContacto;
	private String tipoDenunciante;
	private String estatusCaptura;
	private String idPuntoInteres;
	private String idMacroEvento;
	private String creadoPor;
	private String idDescripcionEvento;
	private String idEvento;
	private String uuid;
	private String latitud;
	private String longitud;
	private String modificadoPor;
	private List<String> listaInstituciones;
	private TiempoDto tiempoCaptura;
	private TiempoDto tiempoTransmision;
	private String prefolio;
	private String idPrefolio;
	private String idAnprHit;
	private String folio;
	private List<ZonaPatrullajeDto> zonasPatrullaje;
	private String detalleLugar;
	private String idColonia;
	private String idMunicipio;
	private String idEstado;
	private String numeroDireccion;
	private String codigoPostal;
	private String lugar;
	private String entreCalle1;
	private String entreCalle2;
	private String idLocalidad;
	private String edificio;
	private String piso;
	private String fechaEvento;
	private String fechaRecepcion;
	private String fechaTransmision;
	private Integer segundosFechaInicio;
	private Integer uuidOrigen;
	private String idInstitucion;
	private String name;
	private Integer extension;
	private String carpetaInvestigacion;
	
	private String bvTotem;
	private String bvStv;
	
	private List<DescripcionEvento> descripcionesAdicionales;
	
	//private List<BotonVirtual> botonVirtual;
	private String folioHit;
	

	public String getIdIntersistema() {
		return idIntersistema;
	}

	public void setIdIntersistema(String idIntersistema) {
		this.idIntersistema = idIntersistema;
	}

	public String getNoTelefono() {
		return noTelefono;
	}

	public void setNoTelefono(String noTelefono) {
		this.noTelefono = noTelefono;
	}

	public String getDuracion() {
		return duracion;
	}

	public void setDuracion(String duracion) {
		this.duracion = duracion;
	}

	public String getOrigen() {
		return origen;
	}

	public void setOrigen(String origen) {
		this.origen = origen;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getNombreMotivo() {
		return nombreMotivo;
	}

	public void setNombreMotivo(String nombreMotivo) {
		this.nombreMotivo = nombreMotivo;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	public String getColonia() {
		return colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getEntreCalle() {
		return entreCalle;
	}

	public void setEntreCalle(String entreCalle) {
		this.entreCalle = entreCalle;
	}

	public String getyCalle() {
		return yCalle;
	}

	public void setyCalle(String yCalle) {
		this.yCalle = yCalle;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getEjeX() {
		return ejeX;
	}

	public void setEjeX(String ejeX) {
		this.ejeX = ejeX;
	}

	public String getEjeY() {
		return ejeY;
	}

	public void setEjeY(String ejeY) {
		this.ejeY = ejeY;
	}

	public String getNombreDenunciante() {
		return nombreDenunciante;
	}

	public void setNombreDenunciante(String nombreDenunciante) {
		this.nombreDenunciante = nombreDenunciante;
	}

	public String getApellidoPaternoDenunciante() {
		return apellidoPaternoDenunciante;
	}

	public void setApellidoPaternoDenunciante(String apellidoPaternoDenunciante) {
		this.apellidoPaternoDenunciante = apellidoPaternoDenunciante;
	}

	public String getApellidoMaternoDenunciante() {
		return apellidoMaternoDenunciante;
	}

	public void setApellidoMaternoDenunciante(String apellidoMaternoDenunciante) {
		this.apellidoMaternoDenunciante = apellidoMaternoDenunciante;
	}

	public String getIdOrigenUbicacion() {
		return idOrigenUbicacion;
	}

	public void setIdOrigenUbicacion(String idOrigenUbicacion) {
		this.idOrigenUbicacion = idOrigenUbicacion;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public String getActualizaDescripcion() {
		return actualizaDescripcion;
	}

	public void setActualizaDescripcion(String actualizaDescripcion) {
		this.actualizaDescripcion = actualizaDescripcion;
	}

	public String getPrioridad() {
		return prioridad;
	}

	public void setPrioridad(String prioridad) {
		this.prioridad = prioridad;
	}

	public String getNumeroTelefonico() {
		return numeroTelefonico;
	}

	public void setNumeroTelefonico(String numeroTelefonico) {
		this.numeroTelefonico = numeroTelefonico;
	}

	public String getIdDispositivoReportado() {
		return idDispositivoReportado;
	}

	public void setIdDispositivoReportado(String idDispositivoReportado) {
		this.idDispositivoReportado = idDispositivoReportado;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getIdContacto() {
		return idContacto;
	}

	public void setIdContacto(String idContacto) {
		this.idContacto = idContacto;
	}

	public String getTipoDenunciante() {
		return tipoDenunciante;
	}

	public void setTipoDenunciante(String tipoDenunciante) {
		this.tipoDenunciante = tipoDenunciante;
	}

	public String getEstatusCaptura() {
		return estatusCaptura;
	}

	public void setEstatusCaptura(String estatusCaptura) {
		this.estatusCaptura = estatusCaptura;
	}

	public String getIdPuntoInteres() {
		return idPuntoInteres;
	}

	public void setIdPuntoInteres(String idPuntoInteres) {
		this.idPuntoInteres = idPuntoInteres;
	}

	public String getIdMacroEvento() {
		return idMacroEvento;
	}

	public void setIdMacroEvento(String idMacroEvento) {
		this.idMacroEvento = idMacroEvento;
	}

	public String getCreadoPor() {
		return creadoPor;
	}

	public void setCreadoPor(String creadoPor) {
		this.creadoPor = creadoPor;
	}

	public String getIdDescripcionEvento() {
		return idDescripcionEvento;
	}

	public void setIdDescripcionEvento(String idDescripcionEvento) {
		this.idDescripcionEvento = idDescripcionEvento;
	}

	public String getIdEvento() {
		return idEvento;
	}

	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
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

	public String getModificadoPor() {
		return modificadoPor;
	}

	public void setModificadoPor(String modificadoPor) {
		this.modificadoPor = modificadoPor;
	}

	public List<String> getListaInstituciones() {
		return listaInstituciones;
	}

	public void setListaInstituciones(List<String> listaInstituciones) {
		this.listaInstituciones = listaInstituciones;
	}

	public TiempoDto getTiempoCaptura() {
		return tiempoCaptura;
	}

	public void setTiempoCaptura(TiempoDto tiempoCaptura) {
		this.tiempoCaptura = tiempoCaptura;
	}

	public TiempoDto getTiempoTransmision() {
		return tiempoTransmision;
	}

	public void setTiempoTransmision(TiempoDto tiempoTransmision) {
		this.tiempoTransmision = tiempoTransmision;
	}

	public String getPrefolio() {
		return prefolio;
	}

	public void setPrefolio(String prefolio) {
		this.prefolio = prefolio;
	}

	public String getIdPrefolio() {
		return idPrefolio;
	}

	public void setIdPrefolio(String idPrefolio) {
		this.idPrefolio = idPrefolio;
	}

	public String getIdAnprHit() {
		return idAnprHit;
	}

	public void setIdAnprHit(String idAnprHit) {
		this.idAnprHit = idAnprHit;
	}

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public List<ZonaPatrullajeDto> getZonasPatrullaje() {
		return zonasPatrullaje;
	}

	public void setZonasPatrullaje(List<ZonaPatrullajeDto> zonasPatrullaje) {
		this.zonasPatrullaje = zonasPatrullaje;
	}

	public String getDetalleLugar() {
		return detalleLugar;
	}

	public void setDetalleLugar(String detalleLugar) {
		this.detalleLugar = detalleLugar;
	}

	public String getIdColonia() {
		return idColonia;
	}

	public void setIdColonia(String idColonia) {
		this.idColonia = idColonia;
	}

	public String getIdMunicipio() {
		return idMunicipio;
	}

	public void setIdMunicipio(String idMunicipio) {
		this.idMunicipio = idMunicipio;
	}

	public String getIdEstado() {
		return idEstado;
	}

	public void setIdEstado(String idEstado) {
		this.idEstado = idEstado;
	}

	public String getNumeroDireccion() {
		return numeroDireccion;
	}

	public void setNumeroDireccion(String numeroDireccion) {
		this.numeroDireccion = numeroDireccion;
	}

	public String getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public String getLugar() {
		return lugar;
	}

	public void setLugar(String lugar) {
		this.lugar = lugar;
	}

	public String getEntreCalle1() {
		return entreCalle1;
	}

	public void setEntreCalle1(String entreCalle1) {
		this.entreCalle1 = entreCalle1;
	}

	public String getEntreCalle2() {
		return entreCalle2;
	}

	public void setEntreCalle2(String entreCalle2) {
		this.entreCalle2 = entreCalle2;
	}

	public String getIdLocalidad() {
		return idLocalidad;
	}

	public void setIdLocalidad(String idLocalidad) {
		this.idLocalidad = idLocalidad;
	}

	public String getEdificio() {
		return edificio;
	}

	public void setEdificio(String edificio) {
		this.edificio = edificio;
	}

	public String getPiso() {
		return piso;
	}

	public void setPiso(String piso) {
		this.piso = piso;
	}

	public String getFechaEvento() {
		return fechaEvento;
	}

	public void setFechaEvento(String fechaEvento) {
		this.fechaEvento = fechaEvento;
	}

	public String getFechaRecepcion() {
		return fechaRecepcion;
	}

	public void setFechaRecepcion(String fechaRecepcion) {
		this.fechaRecepcion = fechaRecepcion;
	}

	public String getFechaTransmision() {
		return fechaTransmision;
	}

	public void setFechaTransmision(String fechaTransmision) {
		this.fechaTransmision = fechaTransmision;
	}

	public Integer getSegundosFechaInicio() {
		return segundosFechaInicio;
	}

	public void setSegundosFechaInicio(Integer segundosFechaInicio) {
		this.segundosFechaInicio = segundosFechaInicio;
	}

	public Integer getUuidOrigen() {
		return uuidOrigen;
	}

	public void setUuidOrigen(Integer uuidOrigen) {
		this.uuidOrigen = uuidOrigen;
	}

	public String getIdInstitucion() {
		return idInstitucion;
	}

	public void setIdInstitucion(String idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getExtension() {
		return extension;
	}

	public void setExtension(Integer extension) {
		this.extension = extension;
	}

	public String getCarpetaInvestigacion() {
		return carpetaInvestigacion;
	}

	public void setCarpetaInvestigacion(String carpetaInvestigacion) {
		this.carpetaInvestigacion = carpetaInvestigacion;
	}

	public String getBvTotem() {
		return bvTotem;
	}

	public void setBvTotem(String bvTotem) {
		this.bvTotem = bvTotem;
	}

	public String getBvStv() {
		return bvStv;
	}

	public void setBvStv(String bvStv) {
		this.bvStv = bvStv;
	}

	public List<DescripcionEvento> getDescripcionesAdicionales() {
		return descripcionesAdicionales;
	}

	public void setDescripcionesAdicionales(List<DescripcionEvento> descripcionesAdicionales) {
		this.descripcionesAdicionales = descripcionesAdicionales;
	}

	public String getFolioHit() {
		return folioHit;
	}

	public void setFolioHit(String folioHit) {
		this.folioHit = folioHit;
	}

	public String getId_motivo() {
		return id_motivo;
	}

	public void setId_motivo(String id_motivo) {
		this.id_motivo = id_motivo;
	}
	
	

	
}
