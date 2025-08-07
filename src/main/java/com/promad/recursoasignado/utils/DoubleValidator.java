package com.promad.recursoasignado.utils;

import com.promad.recursoasignado.exception.ExceptionRecursosAsignados;

public class DoubleValidator {
	private Double val;

	/**
	 * Constructor
	 * 
	 * @param val
	 */

	public DoubleValidator(Double val) {
		this.val = val;

	}

	public DoubleValidator minimo(String message) {
		if (val == null || val <= 0) {
			throw new ExceptionRecursosAsignados(message, "");
		}
		return this;
	}

	public DoubleValidator isnull(String message) {
		if (val == null) {
			throw new ExceptionRecursosAsignados(message, "");
		}
		return this;
	}

}
