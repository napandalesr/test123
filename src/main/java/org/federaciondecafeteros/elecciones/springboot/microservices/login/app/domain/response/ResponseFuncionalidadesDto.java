package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResponseFuncionalidadesDto  {
	@JsonProperty("idFuncionalidad")
	private Long idFuncionalidad;
	
	@JsonProperty("descripcion")
	private String descripcion;
}
