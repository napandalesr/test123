package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author Eperez
 *
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(fluent = true)
public class EventLogDto {

	@NotNull
	@JsonProperty("cdUser")
	private Long cdUser;	
	
	@NotNull
	@JsonProperty("cdEvent")
	private Integer cdEvent;

	
}
