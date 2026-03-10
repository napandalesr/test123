package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response;

import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.FuncionalidadesXRolDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RolesDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author Hector Andres Sanchez
 *
 */

@Data
@Builder
@Accessors(prefix = { "res", "res_" })
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResponseRolesDto {
	
	@JsonProperty("message")
	private String resMessage;
	
	@JsonProperty("status")
	private String resStatus;
	
	@JsonProperty("codResponse")
	private Integer resCodResponse;
	
	@JsonProperty("rolesDto")
	private List<RolesDto> resRolesDto;
	
	@JsonProperty("funcionalidadesXRolDto")
	private List<FuncionalidadesXRolDto> resFuncionalidadesXRolDto;
	
	@JsonProperty("ResponseFuncionalidadesDto")
	private List<ResponseFuncionalidadesDto> resResponseFuncionalidadesDto;	
}
