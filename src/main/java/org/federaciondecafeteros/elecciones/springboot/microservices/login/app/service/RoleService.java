package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service;

import java.io.IOException;
import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ErrorLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.EventLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.FuncionalidadesXApiDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.FuncionalidadesXRolDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseRoleDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RoleUserDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ResponseFuncionalidadesXApiDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ResponseRolesDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.client.LogClient;

public interface RoleService {

	List<RoleUserDto> getRoleUser(String txDniUser);
	
	public ResponseRolesDto getRoles() throws IOException;
	
	public ResponseRolesDto getFuncionalidadesXRol(FuncionalidadesXRolDto fXRolDto) throws IOException;
	
	public ResponseRolesDto getFuncionalidades(FuncionalidadesXRolDto fXRolDto) throws IOException;
	
	public ResponseRolesDto deleteFuncionalidadXRol(Long idFuncionalidadXRol) throws IOException;
		
	public ResponseRolesDto saveFuncionalidadXRol(FuncionalidadesXRolDto fXRolDto) throws IOException;
	
	default ResponseLogDto saveError(LogClient logClient, ErrorLogDto error) {
		return logClient.saveErrorLogV10(error);
	}
	
	default ResponseLogDto saveEvent(LogClient logClient, EventLogDto event) {
		return logClient.saveEventLogV10(event);
	}
	public ResponseRoleDto getRoleWith(Long cdUser);
	
	public ResponseFuncionalidadesXApiDto getFuncionalidadesXApi(FuncionalidadesXApiDto fXApiDto) throws IOException;
	
}
