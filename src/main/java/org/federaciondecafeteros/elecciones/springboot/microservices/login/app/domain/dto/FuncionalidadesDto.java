package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FuncionalidadesDto  {
	@JsonProperty("idFuncionalidad")
	private Long idFuncionalidad;
	
	@JsonProperty("nombreMenu")
	private String nombreMenu;
	
	@JsonProperty("descripcion")
	private String descripcion;
	
	@JsonProperty("tipo")
	private String tipo;
	
	@JsonProperty("idFuncionPadre")
	private Long idFuncionPadre;
	
	@JsonProperty("url")
	private String url;
	
	@JsonProperty("icono")
	private String icono;
	
	@JsonProperty("ruta")
	private String ruta;
	
	@JsonProperty("nuOrden")
	private Integer nuOrden;
}
