package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import java.util.Date;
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
public class LoginLogDto {
	
	@NotNull
	@Size(max = 20)
	@JsonProperty("txCnUser")
	private String  txCnUser;
	
	@NotNull
	@JsonProperty("dtBegin")
	private Date dtBegin;

	@JsonProperty("dtEnd")
	private Date dtEnd;
	
	@NotNull
	@Size(max = 20)
	@JsonProperty("txRemoteIp")
	private String txRemoteIp;
	
	@NotNull
	@Size(max = 20)
	@JsonProperty("txRealIp")
	private String txRealIp;
	
	@NotNull
	@JsonProperty("nmLogoutReason")
	private Integer nmLogoutReason;
	
	@Size(max = 100)
	@JsonProperty("txNameMachine")
	private String txNameMachine;
	
	@Size(max = 500)
	@JsonProperty("txSessionServer")
	private String txSessionServer;
	
}
