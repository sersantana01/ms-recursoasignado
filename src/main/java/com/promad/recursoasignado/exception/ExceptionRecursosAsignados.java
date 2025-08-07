package com.promad.recursoasignado.exception;

public class ExceptionRecursosAsignados extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private String codigo;

	public ExceptionRecursosAsignados() {
		super();

	}

	public ExceptionRecursosAsignados(String message, Throwable cause) {
		super(message, cause);

	}

	public ExceptionRecursosAsignados(String message, String codigo) {
		super(message);
		this.codigo = codigo;

	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public ExceptionRecursosAsignados(Throwable throwable) {
		super(throwable);
	}

}
