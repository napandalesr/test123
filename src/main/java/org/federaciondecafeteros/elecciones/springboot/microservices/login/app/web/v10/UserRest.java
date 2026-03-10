package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.web.v10;


import java.io.IOException;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RequestUser;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseUserDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseUserDtoListar;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.UpdateUserDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.UsuarioDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;


/**
 * @author
 *
 */

@RestController
@RequestMapping("user/v1.0")
@Validated
public class UserRest {
	
	@Autowired
	private UserService userService;
	
	
	// Listado de Usuarios
	@PostMapping(value = "/userWith", produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "List of User ", summary = "List of User")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<ResponseUserDtoListar> getMesas(@RequestBody RequestUser request) throws IOException {

		Pageable paging = PageRequest.of(request.nuPage(), request.nuSize());
		return new ResponseEntity<ResponseUserDtoListar>(userService.getUserWith(request, paging), HttpStatus.OK);
	}
	
	// Crea un Usuario
	@PostMapping(value = "/saveUser", produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Creation of User", summary = "Creation of a User")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<ResponseUserDto> createUser(@RequestBody UsuarioDto e)
		throws IOException {
			return new ResponseEntity<ResponseUserDto>(userService.saveUser(e), HttpStatus.OK);
	}
	
	// Actualiza un Usuario
	@PutMapping(value = "/updateUser", produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Update of User", summary = "Update of a User")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<ResponseUserDto> updateUser(@RequestBody UpdateUserDto e)
		throws IOException {
			return new ResponseEntity<ResponseUserDto>(userService.updateUser(e), HttpStatus.OK);
	}
	
	// Asigna Rol a Usuario
	@PutMapping(value = "/asignaRoleUser", produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Asigna Role to User", summary = "Asigna Role a User")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<ResponseUserDto> asignaRoleUser(@RequestBody UpdateUserDto e)
		throws IOException {
			return new ResponseEntity<ResponseUserDto>(userService.asignaRoleUser(e), HttpStatus.OK);
	}
	
	// Activa e Inactiva un Usuario
	@PutMapping(value = "/activaUser", produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Update of Activa User", summary = "Update of a Activa User")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<ResponseUserDto> activaUser(@RequestBody UpdateUserDto e)
		throws IOException {
			return new ResponseEntity<ResponseUserDto>(userService.activaUser(e), HttpStatus.OK);
	}
		
}
