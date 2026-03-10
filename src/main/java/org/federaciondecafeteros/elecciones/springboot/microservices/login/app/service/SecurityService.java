package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service;

import org.federaciondecafeteros.elecciones.springboot.microservices.schema.adminuser.SoapResponseDto;

public interface SecurityService {

	SoapResponseDto userLdap(String application, String username);
	
	SoapResponseDto userAuthentication(String application, String username, String password);
	
	SoapResponseDto userAuthenticationLdapOrAD(String application, String username, String password);
	
	SoapResponseDto validatePasswordx(String application, String password);
	
	SoapResponseDto userPassswordRecovery(String application, String username, String email);
	
	SoapResponseDto userPassswordRecoveryV2(String application, String username, String email);
	
	SoapResponseDto userChangePassword(String application, String username, String password, String newpassword);
	
	SoapResponseDto createUser(String application, String username, String firstname, String middlename, String lastname, String secondlastname, String email);
	
	SoapResponseDto assignRole(String application, String username, String role);
	
	SoapResponseDto deleteUserRoleLdap(String application, String username, String role);
	
}
