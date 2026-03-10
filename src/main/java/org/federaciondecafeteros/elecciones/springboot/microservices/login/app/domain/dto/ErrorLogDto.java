package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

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
public class ErrorLogDto {
	
	@Size(max = 50)
	@JsonProperty("txRemoteIp")
	private String txRemoteIp;
	
	@NotNull
	@Size(max = 50)
	@JsonProperty("txLocalName")
	private String txLocalName;
	
	@Size(max = 50)
	@JsonProperty("txPortlet")
	private String txPortlet;
	
	@Size(max = 50)
	@JsonProperty("txDni")
	private String txDni;
	
	@Size(max = 100)
	@JsonProperty("txEmail")
	private String txEmail;
	
	@Size(max = 50)
	@JsonProperty("txRole")
	private String txRole;
	
	@NotNull
	@Size(max = 500)
	@JsonProperty("txMessage")
	private String txMessage;
	
	@Size(max = 4000)
	@JsonProperty("txInJson")
	private String txInJson;
	
	@Size(max = 4000)
	@JsonProperty("txOutJson")
	private String txOutJson;
	
	@NotNull
	@Size(max = 20)
	@JsonProperty("txCreationUser")
	private String txCreationUser;
	
}
