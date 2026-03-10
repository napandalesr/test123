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
public class FuncionalidadesXRolDto {
	@JsonProperty("idRol")
	private Long idRol;
	
	@JsonProperty("idFuncionalidad")
	private Long idFuncionalidad;
	
	@JsonProperty("nombreFuncionalidad")
	private String nombreFuncionalidad;
	
	@JsonProperty("activo")
	private Integer activo;
	
	@JsonProperty("idFuncionalidadesXRoles")
	private Long idFuncionalidadesXRoles;
	
	@JsonProperty("permiso")
	private String permiso;
}
