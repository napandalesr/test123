package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author
 *
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(fluent = true)
public class RequestUser {
	
	@Size(max = 20)
	@JsonProperty("dniUser")
	private String txDniUser;
	
	@Size(max = 50)
	@JsonProperty("firstName")
	private String txFirstName;
	
	@Size(max = 50)
	@JsonProperty("lastName")
	private String txLastName;
	
	@JsonProperty("page")
	private int nuPage;
	
	@JsonProperty("size")
	private int nuSize;
	
}
