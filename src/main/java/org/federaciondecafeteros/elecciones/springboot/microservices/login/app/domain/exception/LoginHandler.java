/**
 * 
 */
package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.exception;

import java.util.Date;

import javax.annotation.PostConstruct;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.CodeError;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ErrorLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ErrorLogResponse;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ErrorMessage;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.client.LogClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.annotation.RequestScope;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import lombok.extern.slf4j.Slf4j;

/**
 * @author Rodriguez Prieto, Andret Steven
 *
 */

@Slf4j
@RestControllerAdvice
@RequestScope
public class LoginHandler {

	@PostConstruct
	public void initValues() {
		this.errorMessage = ErrorMessage.builder().build();
		this.date = new Date();
	}

	@ResponseStatus(HttpStatus.NOT_FOUND)
	@ExceptionHandler(value = { CredentialsNotFoundInLDAP.class })
	public ErrorMessage credencialsNotFoundInLDAPRequestException(CredentialsNotFoundInLDAP ex) {
		log.error(ex.getLocalizedMessage());

		errorMessage.setCodeError(CodeError.CREDENTIALS_NOT_FOUND_IN_LDAP.getCode());
		errorMessage.setMessageError(ex.getMsg());
		errorMessage.setTimestampError(date);
		//ResponseLogDto errorlogresponse= errorLogClient.saveErrorLogV10(ErrorLogDto.builder().txCreationUser("93408496").txDni("93408496").txEmail("email@host.com").txInJson(ex.getLocalizedMessage()).txLocalName("").txMessage(ex.getLocalizedMessage()).txOutJson(errorMessage.getResultError()).txPortlet("Regulacion").txRemoteIp("txRemoteIp").txRole("txRole").build());
		//log.info(ex.getMsg());
		return errorMessage;
	}

	@ResponseStatus(HttpStatus.NOT_FOUND)
	@ExceptionHandler(value = { RolesNotFoundInDB.class })
	public ErrorMessage rolesNotFoundInDBRequestException(RolesNotFoundInDB ex) {
		log.error(ex.getLocalizedMessage());

		errorMessage.setCodeError(CodeError.ROLES_NOT_FOUND_IN_DB.getCode());
		errorMessage.setMessageError(ex.getMsg());
		errorMessage.setTimestampError(date);
		
		//ResponseLogDto errorlogresponse= errorLogClient.saveErrorLogV10(ErrorLogDto.builder().txCreationUser("93408496").txDni("93408496").txEmail("email@host.com").txInJson(ex.getLocalizedMessage()).txLocalName("").txMessage(ex.getLocalizedMessage()).txOutJson(errorMessage.getResultError()).txPortlet("Regulacion").txRemoteIp("txRemoteIp").txRole("txRole").build());
		//log.info(ex.getMsg());
		return errorMessage;
	}
	
	
	@ExceptionHandler(value = { MethodArgumentNotValidException.class })
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErrorMessage handleBadRequest(MethodArgumentNotValidException ex, WebRequest request) {
		log.error(ex.getLocalizedMessage());
		errorMessage.setCodeError(CodeError.GROWER_BAD_REQUEST_FIELDS.getCode());
		errorMessage.setMessageError("Parameter: " + ex.getParameter().getParameterName());
		errorMessage.setTimestampError(date);
		errorMessage.setResultError(ex.getBindingResult());
		//ResponseLogDto errorlogresponse= errorLogClient.saveErrorLogV10(ErrorLogDto.builder().txCreationUser("93408496").txDni("93408496").txEmail("email@host.com").txInJson(ex.getLocalizedMessage()).txLocalName("").txMessage(ex.getLocalizedMessage()).txOutJson(errorMessage.getResultError()).txPortlet("Regulacion").txRemoteIp("txRemoteIp").txRole("txRole").build());
		//log.info(ex.getMsg());
		return errorMessage;
	}

	@ExceptionHandler(MaxUploadSizeExceededException.class)
	@ResponseStatus(HttpStatus.EXPECTATION_FAILED)
	public ErrorMessage handleMaxSizeException(MaxUploadSizeExceededException ex) {
		log.error(ex.getLocalizedMessage());
		errorMessage.setCodeError(CodeError.GROWER_FILE_MAX_EXPECTATION.getCode());
		errorMessage.setMessageError(ex.getMessage());
		errorMessage.setTimestampError(date);
		//ResponseLogDto errorlogresponse= errorLogClient.saveErrorLogV10(ErrorLogDto.builder().txCreationUser("93408496").txDni("93408496").txEmail("email@host.com").txInJson(ex.getLocalizedMessage()).txLocalName("").txMessage(ex.getLocalizedMessage()).txOutJson(errorMessage.getResultError()).txPortlet("Regulacion").txRemoteIp("txRemoteIp").txRole("txRole").build());
		//log.info(ex.getMsg());
		return errorMessage;
	}

	@ExceptionHandler(value = { ActionNotAllow.class })
	@ResponseStatus(HttpStatus.FORBIDDEN)
	public ErrorMessage actionNotAllowed(ActionNotAllow ex) {
		log.error(ex.getLocalizedMessage());
		errorMessage.setCodeError(CodeError.GROWER_CHANGE_STATUS.getCode());
		errorMessage.setMessageError(ex.getMsg());
		errorMessage.setTimestampError(date);
		//ResponseLogDto errorlogresponse= errorLogClient.saveErrorLogV10(ErrorLogDto.builder().txCreationUser("93408496").txDni("93408496").txEmail("email@host.com").txInJson(ex.getLocalizedMessage()).txLocalName("").txMessage(ex.getLocalizedMessage()).txOutJson(errorMessage.getResultError()).txPortlet("Regulacion").txRemoteIp("txRemoteIp").txRole("txRole").build());
		//log.info(ex.getMsg());
		return errorMessage;
	}

	

	private ErrorMessage errorMessage;
	private Date date;
	@Autowired
	private LogClient errorLogClient;
}
