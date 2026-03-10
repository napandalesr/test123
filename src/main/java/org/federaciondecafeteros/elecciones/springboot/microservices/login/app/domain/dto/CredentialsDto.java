package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;



import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;



/**
 * @author Jsalina529
 *
 */

@Data
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(fluent = true)
public class CredentialsDto {
	

	//@NotNull
	@Size(max = 50)
	@JsonProperty("application")
	private String application;
	
	//@NotNull
	@Size(max = 50)
	@JsonProperty("username")
	private String username;
	
	//@NotNull
	@Size(max = 50)
	@JsonProperty("password")
	private String password;
	
	@JsonProperty("recaptcha")
	private String recaptcha;

}
