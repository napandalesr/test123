package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service;

import java.io.IOException;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ErrorLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.EventLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RequestUser;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseUserDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseUserDtoListar;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.UpdateUserDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.UsuarioDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.client.LogClient;
import org.springframework.data.domain.Pageable;

public interface UserService {
	
	public ResponseUserDtoListar getUserWith(RequestUser user, Pageable pag);
	
	ResponseUserDto saveUser(UsuarioDto userDto) throws IOException;
	
	ResponseUserDto updateUser(UpdateUserDto updateUserDto) throws IOException;
	
	ResponseUserDto asignaRoleUser(UpdateUserDto updateUserDto) throws IOException;
	
	ResponseUserDto activaUser(UpdateUserDto updateUserDto) throws IOException;
	
	default ResponseLogDto saveError(LogClient logClient, ErrorLogDto errorLogDto) {
		return logClient.saveErrorLogV10(errorLogDto);
	}
	
	default ResponseLogDto saveEvent(LogClient logClient, EventLogDto eventLogDto) {
		return logClient.saveEventLogV10(eventLogDto);
	}
	
}
