package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.config;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.util.CustomErrorDecoderClientErrorLog;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import feign.codec.ErrorDecoder;

/**
 * @author Rodriguez Prieto, Andret Steven
 *
 */

@Configuration
public class ErrorLogClientConfig {

	@Bean
	ErrorDecoder errorDecoder() {
		return new CustomErrorDecoderClientErrorLog();
	}

}
