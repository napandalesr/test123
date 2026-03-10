package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response;

import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.MenuDto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(prefix = { "res", "res_" })
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class LoginResponse {

	@JsonProperty(value = "cduser")
	private Long resCdUser;

	@JsonProperty(value = "nuIdUser")
	private String resNuIdUser;
	
	@JsonProperty(value = "fullName")
	private String resFullName;

	@JsonProperty(value = "starttype")
	private String resStartType;
	
	@JsonProperty(value = "role")
	private String resRole;
	
	@JsonProperty(value = "email")
	private String resEmail;
	
	@JsonProperty(value = "Menu")
	private List<MenuDto> listMenuDto;
	
	@JsonProperty(value = "message")
	private String resMessage;
	
	@JsonProperty(value = "token")
	private String resToken;
		
}
