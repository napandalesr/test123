package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Jsalina529
 * 
 */

@Getter
@AllArgsConstructor
public enum StartType {

	User_Ok("NORMAL"), User_Block("BLOQUEADO"), User_ChangePass("CAMBIAR_CLAVE");
	
	private String code;
	
}
