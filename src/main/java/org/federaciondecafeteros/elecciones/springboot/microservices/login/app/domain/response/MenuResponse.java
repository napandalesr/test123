package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response;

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
@Accessors(prefix = { "menu", "menu_" })
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MenuResponse {

	@JsonProperty(value = "label")
	private String resTxLabel;

	@JsonProperty(value = "descripcion")
	private String resTxDescription;
	
	@JsonProperty(value = "to")
	private String resTxUrl;

	@JsonProperty(value = "icon")
	private String resTxIcon;
}
