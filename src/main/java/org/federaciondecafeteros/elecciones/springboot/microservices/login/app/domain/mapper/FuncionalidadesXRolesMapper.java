package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Funcionalidades;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.FuncionalidadesXRoles;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Role;
import org.springframework.stereotype.Component;

@Component
public class FuncionalidadesXRolesMapper {
	
	public FuncionalidadesXRoles toFuncionalidadXRol(Role rol, Funcionalidades funcionalidad, String permiso, Long cdFXRol) {
		return FuncionalidadesXRoles
				.builder()
				.roles(rol)
				.funcionalidades(funcionalidad)
				.permiso(permiso)
				.activo(1)
				.cdFuncionalidadesXRoles(cdFXRol)
				.build();
	}
	
}


