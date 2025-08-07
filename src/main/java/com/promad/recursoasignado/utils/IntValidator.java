package com.promad.recursoasignado.utils;

import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;

public class IntValidator {

	private Integer val;

	/**
	 * Constructor
	 * 
	 * @param val
	 */
	public IntValidator(Integer val) {
		this.val = val;
	}

	public IntValidator minimo(String message) {
		if (val == null || val <= 0) {
			throw new ExceptionRecursosAsignados(message, "");
		}
		return this;
	}

	public IntValidator isnull(String message) {
		if (val == null) {
			throw new ExceptionRecursosAsignados(message, "");
		}
		return this;
	}

}
