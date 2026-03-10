package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RoleDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Role;
import org.springframework.stereotype.Component;



@Component
public class RoleMapper {	
	
	/**
	 * @param Role
	 * @return
	 */
	public List<RoleDto> toRoleListDto(List<Role> scVereda) {
		if (scVereda != null && !scVereda.isEmpty()) {
			return scVereda.stream().map(this::toRoleList).collect(Collectors.toList());
		}
		return Collections.emptyList();
	}
	
	/**
	 * @param Role
	 * @return RoleDto
	 * @throws IOException
	 */
	public RoleDto toRoleList(Role p) {
		return RoleDto.builder()
				.cdRole(p.getCdRole())
				.txRole(p.getTxRole())
				.build();
	}
	
}
