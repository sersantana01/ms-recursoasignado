package com.promad.recursoasignado.dto.recurso;

public class PedirUnRecursoPrestadoDTO extends BaseDTO {

	private Integer idRecurso;
	private Integer idInstitucion;
	private Integer idRolUsuario;
	private String nombreInstitucion;
	private String idSesionRecurso;
	private String nombreRecurso;
	private Integer idTipoMovimiento;
	private String nombreMovimiento;
	private String claveColor;
	private String codigoColor;
	private Integer idInstitucionZp;
	private String cuenta;
	private Integer idUsuario;
	private Integer nombreUsuario;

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

	public Integer getIdRolUsuario() {
		return idRolUsuario;
	}

	public void setIdRolUsuario(Integer idRolUsuario) {
		this.idRolUsuario = idRolUsuario;
	}

	public String getNombreInstitucion() {
		return nombreInstitucion;
	}

	public void setNombreInstitucion(String nombreInstitucion) {
		this.nombreInstitucion = nombreInstitucion;
	}

	public String getIdSesionRecurso() {
		return idSesionRecurso;
	}

	public void setIdSesionRecurso(String idSesionRecurso) {
		this.idSesionRecurso = idSesionRecurso;
	}

	public String getNombreRecurso() {
		return nombreRecurso;
	}

	public void setNombreRecurso(String nombreRecurso) {
		this.nombreRecurso = nombreRecurso;
	}

	public String getClaveColor() {
		return claveColor;
	}

	public void setClaveColor(String claveColor) {
		this.claveColor = claveColor;
	}

	public String getCodigoColor() {
		return codigoColor;
	}

	public void setCodigoColor(String codigoColor) {
		this.codigoColor = codigoColor;
	}

	public Integer getIdTipoMovimiento() {
		return idTipoMovimiento;
	}

	public void setIdTipoMovimiento(Integer idTipoMovimiento) {
		this.idTipoMovimiento = idTipoMovimiento;
	}

	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Integer getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(Integer nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getNombreMovimiento() {
		return nombreMovimiento;
	}

	public void setNombreMovimiento(String nombreMovimiento) {
		this.nombreMovimiento = nombreMovimiento;
	}

	public Integer getIdInstitucionZp() {
		return idInstitucionZp;
	}

	public void setIdInstitucionZp(Integer idInstitucionZp) {
		this.idInstitucionZp = idInstitucionZp;
	}

}
