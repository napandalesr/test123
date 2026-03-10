package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.validation.BindingResult;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @author andre
 *
 */

@Accessors(prefix = { "res", "res_" })
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ErrorMessage {

	public String getResultError() {
		if (resResultError != null) {
			List<Map<String, String>> errors = resResultError.getFieldErrors().stream().map(err -> {
				Map<String, String> error = new HashMap<>();
				error.put(err.getField(), err.getDefaultMessage());
				return error;

			}).collect(Collectors.toList());

			ObjectMapper mapper = new ObjectMapper();
			String jsonString = "";
			try {
				jsonString = mapper.writeValueAsString(errors);
			} catch (JsonProcessingException e) {
				e.printStackTrace();
			}
			return jsonString;
		}
		return null;
	}

	@JsonProperty(value = "code")
	private int resCodeError;

	@JsonProperty(value = "timestamp")
	private Date resTimestampError;

	@JsonProperty(value = "message")
	private String resMessageError;

	@JsonProperty(value = "reason")
	private BindingResult resResultError;

}