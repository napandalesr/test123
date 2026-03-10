/**
 * 
 */
package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service;

import java.util.List;

import javax.json.JsonPatch;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.UserRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ChangePassword;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.CredentialsDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ErrorLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.EventLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.LoginLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RecoverPassword;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.User;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.LoginResponse;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ResponseOk;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.client.LogClient;
/**
 * @author Jsalina529
 *
 */

public interface LoginService {
	
	LoginResponse credentialsValidate(CredentialsDto credentials);
	
	LoginResponse recoverPassword(RecoverPassword passwordrecovery);
	
	LoginResponse changePassword(ChangePassword changepassword);
	
	List<String> ldapRoles(String application, String username, String password, User user, String validbloq);

	String ldapRolesExistsInDataBase(List<String> roleslistldap, String dni);
	
	User getUserByUserName(String userName);
	
	ResponseOk validateToken(String txToken);
	
	ResponseOk cierreSesion(CredentialsDto credentials);

	default User getUser(UserRepository userRepository, String dni) {
		return userRepository.findByTxDniUser(dni);
	}
	
	default ResponseLogDto saveLogin(LogClient logClient, LoginLogDto loginLogDto) {
		return logClient.saveLoginLogV10(loginLogDto);
	}
	
	default ResponseLogDto saveError(LogClient logClient, ErrorLogDto errorLogDto) {
		return logClient.saveErrorLogV10(errorLogDto);
	}
	
	default ResponseLogDto saveEvent(LogClient logClient, EventLogDto eventLogDto) {
		return logClient.saveEventLogV10(eventLogDto);
	}
	
	public CredentialsDto patchLogin( JsonPatch patch);
}
