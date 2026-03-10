package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import java.util.List;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author Diego Alexander Salazar Sabogal
 *
 */

@Data
@Builder
@Accessors(prefix = { "res", "res_" })
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResponseUserDtoListar {

	@JsonProperty("message")
	private String resMessage;
	
	@JsonProperty("status")
	private String resStatus;
	
	@JsonProperty("codResponse")
	private Integer resCodResponse;
	
	@JsonProperty("count")
	private long resCount;
	
	@JsonProperty("totalPages")
	private int resTotalPages;
	
	@JsonProperty("currentPage")
	private int resCurrentPage;
	
	@JsonProperty("userDto")
	private UserDtoListar resUserDto;
	
	@JsonProperty("listUserDto")
	private List<UserDtoListar> resUserList;
	
}
