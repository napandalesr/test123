package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.web.v10;


import java.io.IOException;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.FuncionalidadesXApiDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseRoleDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ResponseFuncionalidadesXApiDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;


/**
 * @author
 *
 */

@RestController
@RequestMapping("role/v1.0")
@Validated
public class RoleRest {
	
	@Autowired
	private RoleService roleService;
	
	
	// Listado de Roles	
	@GetMapping(value = "/roleList")
	@ResponseBody
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<ResponseRoleDto> getRoleWith(@RequestParam(name = "cdRole", required = false) Long cdRole) 
			throws IOException {
			return new ResponseEntity<ResponseRoleDto>(roleService.getRoleWith(cdRole), HttpStatus.OK);
	}
	
	@PostMapping(value="/getFuncionalidadXApi", produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Lista of Funcionalidades X Api", summary = "Lista of Funcionalidades X Api")
	@ResponseStatus(HttpStatus.OK)
	@ResponseBody
	public ResponseEntity<ResponseFuncionalidadesXApiDto> getFuncionalidadesXApi(
			@RequestBody FuncionalidadesXApiDto fXApiDto) throws IOException {		
		return new ResponseEntity<ResponseFuncionalidadesXApiDto>(roleService.getFuncionalidadesXApi(fXApiDto), HttpStatus.OK);
	}
	
		
}
