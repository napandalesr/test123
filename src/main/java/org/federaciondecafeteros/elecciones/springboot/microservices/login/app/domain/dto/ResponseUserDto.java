package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author Jsalina529
 *
 */

@Data
@Builder
@Accessors(prefix = { "res", "res_" })
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResponseUserDto {

	@JsonProperty("message")
	private String resMessage;
	
	@JsonProperty("status")
	private String resStatus;
	
	@JsonProperty("codResponse")
	private Integer resCodResponse;
	
	@JsonProperty("userDto")
	private UsuarioDto resUserDto;
	
}
