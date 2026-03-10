package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.FuncionalidadRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.FuncionalidadesXApiRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.FuncionalidadesXRolesRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.RoleRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.UserRoleRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.CodeResponse;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.FuncionalidadesXApiDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.FuncionalidadesXRolDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseRoleDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RoleUserDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RolesDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Funcionalidades;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.FuncionalidadesXRoles;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Role;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.User;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper.FuncionalidadesXRolesMapper;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper.RolesMapper;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ResponseFuncionalidadesDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ResponseFuncionalidadesXApiDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ResponseRolesDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper.RoleMapper;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.LoginService;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RoleService{

	@Autowired
	private UserRoleRepository userRoleRepository;
	
	@Autowired
	private RoleRepository roleRepository;
	
	@Autowired
	private RoleMapper roleMapper;
	
	@Autowired
	private LoginService loginService;
	
	@Autowired
	FuncionalidadRepository funcionalidadRepository;

	@Autowired
	FuncionalidadesXRolesRepository funcionalidadesXRolesRepository;

	@Autowired
	private RolesMapper rolesMapper;
	
	@Autowired
	private FuncionalidadesXRolesMapper funcionalidadesXRolesMapper;
	
	@Autowired
	FuncionalidadesXApiRepository funcionalidadesXApiRepository;
	
	/**
	 * Metodo que retorna una lista de RoleUserDto con los roles del Usuario en la BD de FEPC
	 * @param Dni del Usuario
	 * @author jsalina529
	 */
	
	@Override
	public List<RoleUserDto> getRoleUser(String txDniUser) {
		
		User user = loginService.getUserByUserName(txDniUser);
		if(user != null)
			return toRoleDtoList(userRoleRepository.findByRoles(txDniUser), user);
		else
			return Collections.emptyList();
		//return toRoleDtoList(roleListdb);
	}

	private List<RoleUserDto> toRoleDtoList(List<Role> listRoles, User user){
		
		if(listRoles!=null && !listRoles.isEmpty()) {
			//return listRoles.stream().map(this::toRoleDto).collect(Collectors.toList());
			List<RoleUserDto> l = new ArrayList<RoleUserDto>();
			for(int i=0;i<listRoles.size();i++) {
				l.add(toRoleDto(listRoles.get(i), user));
			}
			return l;
		}
		return Collections.emptyList();
	}
	
	private RoleUserDto toRoleDto(Role role, User user) {
		
		RoleUserDto r = new RoleUserDto();
		if(role != null)
			return RoleUserDto.builder().cdRole(role.getCdRole())
					.txRole(role.getTxRole())
					//.txName(role.getTxName())
					//.nuPriority(role.getNuPriority())
					.cdUser(user.getCdUser())
					.txDniUser(user.getCdUser().toString())
					.shortName(user.getTxFirstName())
					.build();
		return r;
					
	}
	
	@Override
	public ResponseRolesDto getRoles() throws IOException {
		List<Role> roles = roleRepository.findAll();

		if (roles != null && !roles.isEmpty())
			return this.response(CodeResponse.SUCESSFUL.getCode(), "Listado de roles", "200",
					rolesMapper.toRolesDto(roles), null, null);

		return this.response(CodeResponse.ERROR_PARAM.getCode(), "Error. No existen roles", "400", null, null, null);
	}

	@Override
	public ResponseRolesDto getFuncionalidadesXRol(FuncionalidadesXRolDto fXRolDto) throws IOException {
		List<FuncionalidadesXRoles> funcionalidadesXRol = funcionalidadesXRolesRepository.findByFuncionalidadesXRol(fXRolDto.getIdRol());
		if (funcionalidadesXRol != null && !funcionalidadesXRol.isEmpty()) {
			return this.response(CodeResponse.SUCESSFUL.getCode(), "Listado de Funcionalidades X Rol", "200", null,
					rolesMapper.toFuncionalidadesXRolDto(funcionalidadesXRol), null);
		}
		return this.response(CodeResponse.ERROR_PARAM.getCode(), "Error. No existen funcionalidades x rol", "400", null,
				null, null);
	}

	@Override
	public ResponseRolesDto getFuncionalidades(FuncionalidadesXRolDto fXRolDto) throws IOException {
		List<Funcionalidades> funcionalidades = funcionalidadRepository.findByFuncionalidades(fXRolDto.getIdRol());
		if (funcionalidades != null && !funcionalidades.isEmpty()) {
			return this.response(CodeResponse.SUCESSFUL.getCode(), "Listado de Funcionalidades", "200", null, null,
					rolesMapper.toFuncionalidadesDto(funcionalidades));
		}
		return this.response(CodeResponse.ERROR_PARAM.getCode(), "Error. Ya tiene asignada todas las funcionalidades",
				"400", null, null, null);
	}

	@Override
	public ResponseRolesDto deleteFuncionalidadXRol(Long idFuncionalidadXRol) throws IOException {
		try {
			FuncionalidadesXRoles funcionalidadesXRoles = funcionalidadesXRolesRepository
					.findByCdFuncionalidadesXRoles(idFuncionalidadXRol);
			if (funcionalidadesXRoles != null) {
				funcionalidadesXRolesRepository.deleteById(idFuncionalidadXRol);
				return this.response(CodeResponse.SUCESSFUL.getCode(), "Eliminado Correctamente", "200", null, null,
						null);
			}
			return this.response(CodeResponse.ERROR_PARAM.getCode(), "Error, No se existe datos", "400", null, null,
					null);
		} catch (Exception e) {
			return this.response(CodeResponse.ERROR_PARAM.getCode(), "Error, No se pudo eliminar", "400", null, null,
					null);
		}
	}
	
	@Override
	public ResponseRolesDto saveFuncionalidadXRol(FuncionalidadesXRolDto fXRolDto) throws IOException {
		try {
			
			Role rol =  roleRepository.findByIdRol(fXRolDto.getIdRol());
			if(rol==null)
				return this.response(CodeResponse.ERROR_PARAM.getCode(), "Error, No se encontro rol", "400", null, null,
						null);
			
			Funcionalidades funcionalidad = funcionalidadRepository.findByIdFuncionalidad(fXRolDto.getIdFuncionalidad());
			if(funcionalidad==null)
				return this.response(CodeResponse.ERROR_PARAM.getCode(), "Error, No se encontro funcionalidad", "400", null, null,
						null);
			
			FuncionalidadesXRoles funcionalidadXRol = funcionalidadesXRolesRepository.findRolAndFuncionalidad(fXRolDto.getIdRol(), fXRolDto.getIdFuncionalidad());
			
			if(funcionalidadXRol!=null)
				return this.response(CodeResponse.ERROR_PARAM.getCode(), "Error, ya existe una funcionalidad por rol", "400", null, null,
						null);
			
			FuncionalidadesXRoles fXRolesEntity = funcionalidadesXRolesMapper.toFuncionalidadXRol(rol, funcionalidad, fXRolDto.getPermiso(), null);
			
			funcionalidadesXRolesRepository.saveFuncionalidadXRol(
					fXRolesEntity.getRoles().getCdRole(),
					fXRolesEntity.getFuncionalidades().getIdFuncionalidad(),
					fXRolesEntity.getActivo(),
					fXRolesEntity.getPermiso()
					);
			
			return this.response(CodeResponse.SUCESSFUL.getCode(), "Guardado exitosamente.", "200", null, null,
						null);
		} catch (Exception e) {
			return this.response(CodeResponse.ERROR_PARAM.getCode(), "Error, No se pudo guardar." + e.getMessage(), "400", null, null,
					null);
		}
	}
	
	public ResponseRolesDto response(Integer CodResp, String msn, String status, List<RolesDto> rolesDto,
			List<FuncionalidadesXRolDto> fRolesDto, List<ResponseFuncionalidadesDto> responseFuncionalidadesDto) {
		return ResponseRolesDto.builder().codResponse(CodResp).message(msn).status(status).rolesDto(rolesDto)
				.funcionalidadesXRolDto(fRolesDto).responseFuncionalidadesDto(responseFuncionalidadesDto).build();
	}

	public ResponseRoleDto getRoleWith(Long cdUser) {
		try {
			
				List<Role> p =  roleRepository.findByCdRoleList(cdUser);
				if(p!=null && !p.isEmpty())
					return ResponseRoleDto.builder()
						.message("Se consulto correctamente los Roles.")
						.codResponse(1)
						.status("200")
						.roleList(roleMapper.toRoleListDto(p))
						.build();

				else
					return ResponseRoleDto.builder()
							.message("No registran Roles.")
							.codResponse(91)
							.status("200")
							.roleList(null)
							.build();


		} catch (Exception e) {
			return ResponseRoleDto.builder()
					.message("Error consultando los Roles. ")
					.codResponse(2)
					.status("200")
					.roleList(null)
					.build();
		}
	}

	@Override
	public ResponseFuncionalidadesXApiDto getFuncionalidadesXApi(FuncionalidadesXApiDto fXApiDto) throws IOException {
		try {
			
			//Valida que la sesión del token este vigente
			Long validSession = funcionalidadesXApiRepository.validSession(fXApiDto.getTxToken());
			
			if(validSession == 0) {
				funcionalidadesXApiRepository.closeSession(fXApiDto.getTxToken());
				return ResponseFuncionalidadesXApiDto.builder()
						.funXApi(-1L)
						.build();
			} else {
				funcionalidadesXApiRepository.updateSession(fXApiDto.getTxToken());
			}
			
			Long validFunXApi = funcionalidadesXApiRepository.getFunXApi(fXApiDto.getNombreRole(), fXApiDto.getRutaApi());
			
			return ResponseFuncionalidadesXApiDto.builder()
					.funXApi(validFunXApi)
					.build();
			
		} catch (Exception e) {
			return ResponseFuncionalidadesXApiDto.builder()
					.funXApi(0L)
					.build();
		}
	}
	
	
}
