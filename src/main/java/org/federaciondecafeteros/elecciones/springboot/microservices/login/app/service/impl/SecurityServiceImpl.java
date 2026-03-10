package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.impl;

import java.io.UnsupportedEncodingException;
import java.util.Base64;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.exception.UnsopportedEncondingPassword;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.SecurityService;
import org.federaciondecafeteros.elecciones.springboot.microservices.schema.adminuser.SoapResponseDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.schema.adminuser.SoapService;
import org.federaciondecafeteros.elecciones.springboot.microservices.schema.adminuser.impl.SoapWebService;
import org.springframework.stereotype.Service;


@Service
public class SecurityServiceImpl implements SecurityService {

	private SoapWebService soapWebService;
	private SoapService soaservice;
	
	public SoapWebService getSoapWebService() {
		if(soapWebService == null) {
			soapWebService = new SoapWebService();
		}
		return soapWebService;
	}
	
	public SoapService getSoaservice() {
		if(soaservice == null) {
			soaservice = getSoapWebService().getSoapServiceImplPort();
		}
		return soaservice;
	}

	@Override
	public SoapResponseDto userLdap(String application, String username) {
		SoapResponseDto soapresponsedto = getSoaservice().userLdap(application, username);

		return soapresponsedto;
	}
	
	@Override
	public SoapResponseDto userAuthentication(String application, String username, String password) {
		String encodedString = null;
		byte[] byteContent;
		try {
			byteContent = password.getBytes("UTF8");
			encodedString = Base64.getEncoder().encodeToString(byteContent);

		} catch (UnsupportedEncodingException e) {
			throw new UnsopportedEncondingPassword("Clave " + password
					+ "No pudo ser encriptada. El proceso de encripción arroja la siguiente exepción "
					+ e.getLocalizedMessage());
		}
		SoapResponseDto soapresponsedto = getSoaservice().userAuthentication(application, username, encodedString);

		return soapresponsedto;
	}

	@Override
	public SoapResponseDto userAuthenticationLdapOrAD(String application, String username, String password) {
		String encodedString = null;
		byte[] byteContent;
		try {
			byteContent = password.getBytes("UTF8");
			encodedString = Base64.getEncoder().encodeToString(byteContent);

		} catch (UnsupportedEncodingException e) {
			throw new UnsopportedEncondingPassword("Clave " + password
					+ "No pudo ser encriptada. El proceso de encripción arroja la siguiente exepción "
					+ e.getLocalizedMessage());
		}
		SoapResponseDto soapresponsedto = getSoaservice().userAuthenticationLdapOrAD(application, username, encodedString);

		return soapresponsedto;
	}

	@Override
	public SoapResponseDto validatePasswordx(String application, String password) {
		String encodedString = null;
		byte[] byteContent;
		try {
			byteContent = password.getBytes("UTF8");
			encodedString = Base64.getEncoder().encodeToString(byteContent);

		} catch (UnsupportedEncodingException e) {
			throw new UnsopportedEncondingPassword("Clave " + password
					+ "No pudo ser encriptada. El proceso de encripción arroja la siguiente exepción "
					+ e.getLocalizedMessage());
		}
		SoapResponseDto soapresponsedto = ((SecurityService) getSoaservice()).validatePasswordx(application, encodedString);

		return soapresponsedto;
	}

	@Override
	public SoapResponseDto userPassswordRecovery(String application, String username, String email) {
		SoapResponseDto soapresponsedto = getSoaservice().userPassswordRecovery(application, username, email);

		return soapresponsedto;
	}

	@Override
	public SoapResponseDto userPassswordRecoveryV2(String application, String username, String email) {
		SoapResponseDto soapresponsedto = getSoaservice().userPassswordRecoveryV2(application, username, email);

		return soapresponsedto;
	}

	@Override
	public SoapResponseDto userChangePassword(String application, String username, String password,	String newpassword) {
		String encodedString = null;
		String newencodedString = null;
		byte[] byteContent;
		byte[] newbyteContent;
		try {
			byteContent = password.getBytes("UTF8");
			newbyteContent = newpassword.getBytes("UTF8");
			encodedString = Base64.getEncoder().encodeToString(byteContent);
			newencodedString = Base64.getEncoder().encodeToString(newbyteContent);
		} catch (UnsupportedEncodingException e) {
			throw new UnsopportedEncondingPassword("Clave " + password
					+ " y nueva clave " + newpassword + " no pudieron ser encriptadas. El proceso de encripción arroja la siguiente exepción "
					+ e.getLocalizedMessage());
		}
		SoapResponseDto soapresponsedto = getSoaservice().userChangePassword(application, username, encodedString, newencodedString);

		return soapresponsedto;
	}

	@Override
	public SoapResponseDto createUser(String application, String username, String firstname, String middlename,	String lastname, String secondlastname, String email) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public SoapResponseDto assignRole(String application, String username, String role) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public SoapResponseDto deleteUserRoleLdap(String application, String username, String role) {
		// TODO Auto-generated method stub
		return null;
	}

}
