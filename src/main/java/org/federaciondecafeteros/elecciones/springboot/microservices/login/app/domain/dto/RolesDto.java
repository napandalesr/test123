package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RolesDto {
	@JsonProperty("idRol")
	private Long idRol;
	
	@JsonProperty("nombreRol")
	private String nombreRol;
}
