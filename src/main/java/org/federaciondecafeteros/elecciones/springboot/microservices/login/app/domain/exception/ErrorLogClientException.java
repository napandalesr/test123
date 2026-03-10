/**
 * 
 */
package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.exception;

import lombok.Getter;

/**
 * @author Rodriguez Prieto, Andret Steven
 *
 */

@Getter
public class ErrorLogClientException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	private final int httpStatusCode;

	public ErrorLogClientException(int status, String reason, String url) {
		super(String.format("Error when sending request to: ' %s ' : status: %d %s", url, status,
				reason != null ? reason : ""));
		this.httpStatusCode = status;
	}

}
