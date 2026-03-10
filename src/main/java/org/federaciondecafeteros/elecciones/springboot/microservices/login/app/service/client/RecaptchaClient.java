package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.client;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.config.ErrorLogClientConfig;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseGoogleDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


/**
 * @author cesarCordero
 *
 */

@FeignClient(name = "Servicio-reCaptchaGoogle", url = "https://www.google.com/recaptcha/api/siteverify", configuration = ErrorLogClientConfig.class)
public interface RecaptchaClient {
	
	@GetMapping(value = "?secret={secretData}&response={responseData}", consumes = "application/json")
	public ResponseGoogleDTO getValidationCaptcha( @PathVariable String secretData ,@PathVariable String responseData);
 	
}
