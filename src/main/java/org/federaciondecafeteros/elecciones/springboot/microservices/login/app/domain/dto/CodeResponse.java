package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Jsalina529
 *
 */

@Getter
@AllArgsConstructor
public enum CodeResponse {

	SUCESSFUL(1), ERROR(2), NO_DATA(3), ERROR_BD(91), ERROR_PARAM(92),DATE_EXPIRED(4);;
	
	private Integer code;
	
}
