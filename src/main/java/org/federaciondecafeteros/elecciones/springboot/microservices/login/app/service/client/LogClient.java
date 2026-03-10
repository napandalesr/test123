package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.client;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.config.ErrorLogClientConfig;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ErrorLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.EventLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.LoginLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseLogDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author Jsalina529
 *
 */

@FeignClient(name = "${feign.log.name}", fallback = LogHystrixFallbackFactory.class, configuration = ErrorLogClientConfig.class)
public interface LogClient {

	@PostMapping(value = "/v1.0/saveError", consumes = "application/json")
	ResponseLogDto saveErrorLogV10(@RequestBody ErrorLogDto errorLog);
	
	@PostMapping(value = "/v1.0/saveLogin", consumes = "application/json")
	ResponseLogDto saveLoginLogV10(@RequestBody LoginLogDto loginLogDto);
	
	@PostMapping(value = "/v1.0/saveEvent", consumes = "application/json")
	ResponseLogDto saveEventLogV10(@RequestBody EventLogDto EventLogDto);

}
