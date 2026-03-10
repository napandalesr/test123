package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Rodriguez Prieto, Andret Steven
 *
 */

@Getter
@AllArgsConstructor
public enum CodeError {

	GROWER_NOT_FOUND(1001), GROWER_BAD_REQUEST_PARAMETERS(1002), GROWER_BAD_REQUEST_FIELDS(1003), GROWER_FOUND(1004),
	GROWER_FILE_NOT_FOUND(1005), GROWER_FILE_MAX_EXPECTATION(1006), GROWER_DOCUMENT_NO_VALID(1007),
	GROWER_IS_NOT_YOURS(1008), PARAMETERS_NOT_FOUNDS(1009), GROWER_CHANGE_STATUS(2001),
	CREDENTIALS_NOT_FOUND_IN_LDAP(3001),ROLES_NOT_FOUND_IN_DB(3002);

	private Integer code;

}
