/**
 * 
 */
package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.web.v10;


import java.util.List;

import javax.validation.Valid;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ChangePassword;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.CredentialsDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RecoverPassword;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RoleUserDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.TokenDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.LoginResponse;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ResponseOk;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.LoginService;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import io.swagger.v3.oas.annotations.Operation;


/**
 * @author Jsalina529
 *
 */


@RestController
@RequestMapping("/v1.0")
@Validated
//@CrossOrigin(origins="http://localhost:3000", maxAge=3600)
public class LoginRest {

	@Autowired
	private LoginService loginService;
	
	@Autowired
	private RoleService roleService;
	
	@PostMapping(value = "/login", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Post login", summary = "Valida credenciales")
	@ApiResponses({ @ApiResponse(code = 200, message = "Credencial found"),
			@ApiResponse(code = 404, message = "Credencial not found") })
	@ResponseStatus(HttpStatus.OK)
	public LoginResponse postLogin(
			@Valid @org.springframework.web.bind.annotation.RequestBody CredentialsDto credentials) {
		return loginService.credentialsValidate(credentials);

	}

	@PostMapping(value = "/recoverpassword", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Post passwordrecovery", summary = "Recupera la contraseña")
	@ApiResponses({ @ApiResponse(code = 200, message = "Contraseña recuperada"),
			@ApiResponse(code = 404, message = "Process not found") })
	@ResponseStatus(HttpStatus.OK)
	public LoginResponse postRecoverPassword( 
			@Valid @RequestBody RecoverPassword passwordrecovery) {
		return loginService.recoverPassword(passwordrecovery);

	}
	
	@PostMapping(value = "/chagepassword", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Post chagepassword", summary = "Cambiar la contraseña")
	@ApiResponses({ @ApiResponse(code = 200, message = "Contraseña fue cambiada"),
			@ApiResponse(code = 404, message = "Process not found") })
	@ResponseStatus(HttpStatus.OK)
	public LoginResponse postChangePassword(
			@Valid @RequestBody ChangePassword changepassword) {
		return loginService.changePassword(changepassword);

	}
	
	@GetMapping("/getrole/{txDniUser}")
	@ResponseStatus(HttpStatus.OK)
	public List<RoleUserDto> postChangePassword(
			@Valid@PathVariable String txDniUser) {
		return roleService.getRoleUser(txDniUser);

	}
	
	@PostMapping("/validate")
	@ResponseStatus(HttpStatus.OK)
	public ResponseOk validToken(
			@RequestBody TokenDto request) {
		return loginService.validateToken(request.txToken());

	}
	
	@PostMapping("/cierresesion")
	@ResponseStatus(HttpStatus.OK)
	public ResponseOk cierreSesion(
			@RequestBody CredentialsDto request) {
		return loginService.cierreSesion(request);

	}
	
		
}
