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
public class UsuarioDto {
	
	@JsonProperty("txapplication")
	private String txApplication;
	
	@Size(max = 20)
	@JsonProperty("txDniUser")
	private String txDniUser;
	
	@NotNull
	@Size(max = 50)
	@JsonProperty("txFirstName")
	private String txFirstName;
	
	@NotNull
	@Size(max = 50)
	@JsonProperty("txLastName")
	private String txLastName;
	
	@Size(max = 50)
	@JsonProperty("txEmail")
	private String txEmail;
	
	@Size(max = 20)
	@JsonProperty("txCreationUser")
	private String txCreationUser;
	
	@JsonProperty("cdRole")
	private Long cdRole;
	
	@JsonProperty("idComiteDptal")
	private Long idComiteDptal;
	
}
