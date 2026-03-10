package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResponseFuncionalidadesXApiDto  {
	
	@JsonProperty("funXApi")
	private Long funXApi;
	
}
