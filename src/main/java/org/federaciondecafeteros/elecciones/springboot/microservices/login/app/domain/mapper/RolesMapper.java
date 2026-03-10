package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.FuncionalidadesXRolDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RolesDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Funcionalidades;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.FuncionalidadesXRoles;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Role;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ResponseFuncionalidadesDto;
import org.springframework.stereotype.Component;

@Component
public class RolesMapper {

	public List<RolesDto> toRolesDto(List<Role> roles) {
		
		if(roles != null && !roles.isEmpty()) {
			
			return roles.stream()
					.map(this::toRolDto)
					.collect(Collectors.toList());
		}
		return Collections.emptyList();
	}
	
	
	public RolesDto toRolDto(Role roles) {
		
		if(roles != null)
			return RolesDto.builder()
					.idRol(roles.getCdRole())
					.nombreRol(roles.getTxRole())
					.build();
		return null;
	}
	
	
	public List<FuncionalidadesXRolDto> toFuncionalidadesXRolDto(List<FuncionalidadesXRoles> funcionalidadesXRol){
		if(funcionalidadesXRol != null && !funcionalidadesXRol.isEmpty()) {
			return funcionalidadesXRol.stream()
					.map(this::tofuncionalidadesXRolDto)
					.collect(Collectors.toList());
		}
		return Collections.emptyList();
	}
	
	public FuncionalidadesXRolDto tofuncionalidadesXRolDto(FuncionalidadesXRoles funcionalidadesXRol) {
		String permisos = "ESCRITURA";
		
		if(funcionalidadesXRol.getPermiso().equals("r") || funcionalidadesXRol.getPermiso().equals("R"))
			permisos = "LECTURA";
		
		return FuncionalidadesXRolDto.builder()
				.idRol(funcionalidadesXRol.getRoles().getCdRole())
				.idFuncionalidad(funcionalidadesXRol.getFuncionalidades().getIdFuncionalidad())
				.activo(funcionalidadesXRol.getActivo())
				.permiso(permisos)
				.nombreFuncionalidad(funcionalidadesXRol.getFuncionalidades().getDescripcion())
				.idFuncionalidadesXRoles(funcionalidadesXRol.getCdFuncionalidadesXRoles())
				.build();
	}
	
	
	public List<ResponseFuncionalidadesDto> toFuncionalidadesDto(List<Funcionalidades> funcionalidades){
		if(funcionalidades != null && !funcionalidades.isEmpty()) {
			return funcionalidades.stream()
					.map(this::tofuncionalidadesDto)
					.collect(Collectors.toList());
		}
		return Collections.emptyList();
	}
	
	public ResponseFuncionalidadesDto tofuncionalidadesDto(Funcionalidades funcionalidades) {
		
		if(funcionalidades != null) {
			return ResponseFuncionalidadesDto.builder()
					.idFuncionalidad(funcionalidades.getIdFuncionalidad())
					.descripcion(funcionalidades.getDescripcion())					
					.build();
		}
		return null;
	}
}


