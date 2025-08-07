package com.promad.recursoasignado.dto;

public class JsonRespDetenidoLesionadoDTO {

	private Integer id;
	private Integer id_institucion_destino;
	private String nombre;
	private Integer id_sexo;
	private String sexo;
	private Integer id_tipo_persona;
	private String tipo;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getId_institucion_destino() {
		return id_institucion_destino;
	}

	public void setId_institucion_destino(Integer id_institucion_destino) {
		this.id_institucion_destino = id_institucion_destino;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getId_sexo() {
		return id_sexo;
	}

	public void setId_sexo(Integer id_sexo) {
		this.id_sexo = id_sexo;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public Integer getId_tipo_persona() {
		return id_tipo_persona;
	}

	public void setId_tipo_persona(Integer id_tipo_persona) {
		this.id_tipo_persona = id_tipo_persona;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

}
