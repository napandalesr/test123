package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author Jsalina529
 *
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(fluent = true)
public class RoleUserDto {

	@JsonProperty("cdUser")
	private Long cdUser;
	
	@JsonProperty("userName")
	private String txDniUser;
	
	@JsonProperty("shortName")
	private String shortName;
	
	@JsonProperty("cdRole")
	private Long cdRole;
	
	@JsonProperty("txRole")
	private String txRole;
	
	@JsonProperty("txName")
	private String txName;
	
	@JsonProperty("nuPriority")
	private Integer nuPriority;
	
}
