package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.web.v10;

import java.io.IOException;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.FuncionalidadesXRolDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ResponseRolesDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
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
 * @author Hector Andres Sanchez
 *
 */

@RestController
@RequestMapping("Roles/v1.0")
@Validated
public class RolesRest  {

	// Listado de Cargue de votantes
	@GetMapping(value = "/getRoles")
	@Operation(description = "List of Roles ", summary = "List of Roles")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<ResponseRolesDto> getRoles() throws IOException {		
		return new ResponseEntity<ResponseRolesDto>(roleService.getRoles(), HttpStatus.OK);
	}
	
	@PostMapping(value="/getFuncionalidadXRol", produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Lista of Funcionalidades X Rol", summary = "Lista of Funcionalidades X Rol")
	@ResponseStatus(HttpStatus.OK)
	@ResponseBody
	public ResponseEntity<ResponseRolesDto> getFuncionalidadesXRol(
			@RequestBody FuncionalidadesXRolDto fXRolDto) throws IOException {		
		return new ResponseEntity<ResponseRolesDto>(roleService.getFuncionalidadesXRol(fXRolDto), HttpStatus.OK);
	}
	
	@PostMapping(value="/getFuncionalidades", produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Lista of Funcionalidades new", summary = "Lista of Funcionalidades new")
	@ResponseStatus(HttpStatus.OK)
	@ResponseBody
	public ResponseEntity<ResponseRolesDto> getFuncionalidades(
			@RequestBody FuncionalidadesXRolDto fXRolDto) throws IOException {		
		return new ResponseEntity<ResponseRolesDto>(roleService.getFuncionalidades(fXRolDto), HttpStatus.OK);
	}
	
	@DeleteMapping(value="/deleteFuncionalidadXRol", produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Delete of Funcionalidad X Rol", summary = "Delete of Funcionalidad X Rol")
	@ResponseStatus(HttpStatus.OK)
	@ResponseBody
	public ResponseEntity<ResponseRolesDto> deleteFuncionalidadXRol(
			@RequestParam(name="idFuncionalidadXRol",required = true) Long idFuncionalidadXRol) throws IOException {		
		return new ResponseEntity<ResponseRolesDto>(roleService.deleteFuncionalidadXRol(idFuncionalidadXRol), HttpStatus.OK);
	}
	
	@PostMapping(value="/saveFuncionalidadXRol", produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(description = "Save of Funcionalidad X Rol", summary = "Save of Funcionalidad X Rol")
	@ResponseStatus(HttpStatus.OK)
	@ResponseBody
	public ResponseEntity<ResponseRolesDto> saveFuncionalidadXRol(
			@RequestBody FuncionalidadesXRolDto fXRolDto) throws IOException {		
		return new ResponseEntity<ResponseRolesDto>(roleService.saveFuncionalidadXRol(fXRolDto), HttpStatus.OK);
	}
	
	@Autowired
	private RoleService roleService;
}
