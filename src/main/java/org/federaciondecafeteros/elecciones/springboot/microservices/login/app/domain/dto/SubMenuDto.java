package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author eperez
 *
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(fluent = true)
public class SubMenuDto {
	
	@JsonProperty("label")
	private String txLabel;
	
	@JsonProperty("icon")
	private String txIcon;
	
	@JsonProperty("to")
	private String txUrl;
	
	
}