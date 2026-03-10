package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * @author eperez
 *
 */

@Data
@Builder
@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@Accessors(fluent = true)
public class MenuDto {
	
	@JsonProperty("label")
	private String txLabel;
	
	@JsonProperty("icon")
	private String txIcon;
	
	@JsonProperty("to")
	private String txUrl;
	
	@JsonProperty("items")
	private List<SubMenuDto> subMenu;
	
	
}


