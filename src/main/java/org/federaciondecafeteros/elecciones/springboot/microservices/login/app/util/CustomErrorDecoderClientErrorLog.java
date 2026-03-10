package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.util;

import org.apache.http.HttpStatus;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.exception.ErrorLogClientException;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.exception.GenericExceptionClient;

import feign.Response;
import feign.codec.ErrorDecoder;

/**
 * @author Rodriguez Prieto, Andret Steven
 *
 */

public class CustomErrorDecoderClientErrorLog implements ErrorDecoder {

	@Override
	public Exception decode(String methodKey, Response response) {
		switch (response.status()) {
		case HttpStatus.SC_NOT_FOUND:
			return new ErrorLogClientException(response.status(), response.reason() + " methodKey: " + methodKey,
					response.request().url());			
		default:
			return new GenericExceptionClient(response.status(), response.reason(), response.request().url());
		}
	}

}
