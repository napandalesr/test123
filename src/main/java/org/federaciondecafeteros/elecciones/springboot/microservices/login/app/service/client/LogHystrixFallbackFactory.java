package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.client;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ErrorLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.EventLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.LoginLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseLogDto;
import org.springframework.stereotype.Component;

/**
 * @author Jsalina529
 *
 */

@Component
public class LogHystrixFallbackFactory implements LogClient {

	@Override
	public ResponseLogDto saveErrorLogV10(ErrorLogDto errorLog) {
		return ResponseLogDto.builder().codResponse(0).message("").status("").build();
	}

	@Override
	public ResponseLogDto saveLoginLogV10(LoginLogDto loginLogDto) {
		return ResponseLogDto.builder().codResponse(0).message("").status("").build();
	}

	@Override
	public ResponseLogDto saveEventLogV10(EventLogDto EventLogDto) {
		return ResponseLogDto.builder().codResponse(0).message("").status("").build();
	} 
	
	
}
