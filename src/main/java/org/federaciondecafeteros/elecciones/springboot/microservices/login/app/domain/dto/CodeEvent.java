package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Jsalina529
 *
 */

@Getter
@AllArgsConstructor
public enum CodeEvent {

	Change_Pwd(3), 
	Recovery_Pwd(4),
	Create_User(46),
	Update_User(47),
	Active_User(48),
	Inactive_User(49),
	Asigna_Role(50);
	
	private Integer code;
	
}
