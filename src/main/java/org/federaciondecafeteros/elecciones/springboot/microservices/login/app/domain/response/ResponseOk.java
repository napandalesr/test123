package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response;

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
public class ResponseOk {
	
	@JsonProperty("message")
	private String message;
	
	@JsonProperty("status")
	private String status;
	
	@JsonProperty("codResponse")
	private Integer codResponse;
	
}
