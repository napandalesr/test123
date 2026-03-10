/**
 * 
 */
package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Rodriguez Prieto, Andret Steven
 *
 */

@Getter
@AllArgsConstructor
public class CredentialsNotFoundInLDAP extends RuntimeException {

	private static final long serialVersionUID = 1L;
	private final String msg;

}
