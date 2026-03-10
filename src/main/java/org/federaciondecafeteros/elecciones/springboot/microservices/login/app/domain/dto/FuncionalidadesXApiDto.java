package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FuncionalidadesXApiDto {
	
	@JsonProperty("nombreRole")
	private String nombreRole;
	
	@JsonProperty("rutaApi")
	private String rutaApi;
	
	@JsonProperty("txToken")
	private String txToken;
	
}
