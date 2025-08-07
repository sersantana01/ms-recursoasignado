package com.promad.recursoasignado.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class CodigosRespuesta {

	@Value("${error.msg.era.001}")
	public String errorMsg001;

	@Value("${error.msg.era.002}")
	public String errorMsg002;

	@Value("${error.msg.era.003}")
	public String errorMsg003;

	@Value("${error.msg.era.004}")
	public String errorMsg004;

	@Value("${error.msg.era.666}")
	public String errorMsg666;

	@Value("${error.msg.eba.667}")
	public String errorMsg667;

	@Value("${error.msg.era.005}")
	public String errorMsg005;

	@Value("${error.msg.era.400}")
	public String errorMsg400;

	@Value("${error.msg.era.750}")
	public String errorMsg750;

	@Value("${error.msg.era.751}")
	public String errorMsg751;

	@Value("${error.msg.era.752}")
	public String errorMsg752;

	@Value("${error.msg.era.007}")
	public String errorMsg007;

	@Value("${error.msg.era.753}")
	public String errorMsg753;

	@Value("${error.msg.era.754}")
	public String errorMsg754;

	public HttpStatus obtenerCodigoRespuesta(String respuesta) {

		final HttpStatus estatus;
		String error = respuesta;

		switch (error) {

		case "ERA001":
			estatus = HttpStatus.NOT_ACCEPTABLE;
			break;
		case "ERA002":
			estatus = HttpStatus.INTERNAL_SERVER_ERROR;
			break;
		case "ERA003":
			estatus = HttpStatus.BAD_REQUEST;
			break;
		case "ERA004":
			estatus = HttpStatus.INTERNAL_SERVER_ERROR;
			break;
		case "ERA666":
			estatus = HttpStatus.INTERNAL_SERVER_ERROR;

			break;

		case "EBA667":
			estatus = HttpStatus.INTERNAL_SERVER_ERROR;
			break;

		case "ERA005":
			estatus = HttpStatus.INTERNAL_SERVER_ERROR;
			break;

		case "ERA400":
			estatus = HttpStatus.BAD_REQUEST;
			break;

		case "ERA750":
			estatus = HttpStatus.NOT_ACCEPTABLE;
			break;

		case "ERA751":
			estatus = HttpStatus.NOT_ACCEPTABLE;
			break;

		case "ERA752":
			estatus = HttpStatus.INTERNAL_SERVER_ERROR;
			break;

		case "ERA007":
			estatus = HttpStatus.BAD_REQUEST;
			break;

		case "ERA753":
			estatus = HttpStatus.NOT_ACCEPTABLE;
			break;

		case "ERA754":
			estatus = HttpStatus.NOT_ACCEPTABLE;
			break;

		default:
			estatus = HttpStatus.INTERNAL_SERVER_ERROR;
			break;
		}

		return estatus;

	}

	public String obtenerMsgRespuesta(String respuesta) {

		String msgToFront = "";

		switch (respuesta) {
		case "ERA001":
			msgToFront = errorMsg001;
			break;
		case "ERA002":
			msgToFront = errorMsg002;
			break;
		case "ERA003":
			msgToFront = errorMsg003;
			break;
		case "ERA004":
			msgToFront = errorMsg004;
			break;

		case "ERA666":
			msgToFront = errorMsg666;
			break;

		case "EBA667":
			msgToFront = errorMsg667;
			break;

		case "ERA005":

			msgToFront = errorMsg667;
			break;

		case "ERA400":

			msgToFront = errorMsg667;
			break;

		case "ERA750":
			msgToFront = errorMsg667;
			break;

		case "ERA751":
			msgToFront = errorMsg667;
			break;

		case "ERA752":
			msgToFront = errorMsg667;
			break;

		case "ERA007":
			msgToFront = errorMsg667;
			break;

		case "ERA753":
			msgToFront = errorMsg667;
			break;

		case "ERA754":
			msgToFront = errorMsg667;
			break;

		default:
			msgToFront = "ERROR NO CONTROLADO";
			break;
		}

		return msgToFront;

	}

	public String obtenerMsgRespuesta(String respuesta, String mensajeBD) {

		String msgToFront = "";

		switch (respuesta) {
		case "ERA001":
			msgToFront = errorMsg001;
			break;
		case "ERA002":
			msgToFront = errorMsg002;
			break;
		case "ERA003":
			msgToFront = errorMsg003;
			break;
		case "ERA004":
			msgToFront = errorMsg004;
			break;

		case "ERA666":
			msgToFront = errorMsg666;
			break;

		case "EBA667":
			msgToFront = errorMsg667;
			break;

		case "ERA005":

			msgToFront = errorMsg667;
			break;

		case "ERA400":

			msgToFront = errorMsg667;
			break;

		case "ERA750":
			msgToFront = errorMsg667;
			break;

		case "ERA751":
			msgToFront = errorMsg667;
			break;

		case "ERA752":
			msgToFront = errorMsg667;
			break;

		case "ERA007":
			msgToFront = mensajeBD;
			break;

		case "ERA753":
			msgToFront = errorMsg667;
			break;

		case "ERA754":
			msgToFront = errorMsg667;
			break;

		default:
			msgToFront = "ERROR NO CONTROLADO";
			break;
		}

		return msgToFront;

	}

}
