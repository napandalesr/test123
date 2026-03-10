package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.CodepaUserRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.ComiteDptalRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.RoleRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.UserRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.UserRoleRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.CodeEvent;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ErrorLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.EventLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RequestUser;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseUserDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseUserDtoListar;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.UpdateUserDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.UsuarioDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.CodepaUser;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.ComiteDepartamental;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Role;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.User;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.UserRole;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper.CodepaUserMapper;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper.UserMapper;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.UserService;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.client.LogClient;
import org.federaciondecafeteros.elecciones.springboot.microservices.schema.adminuser.SoapResponseDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.schema.adminuser.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private UserMapper userMapper;
	
	@Autowired
	private RoleRepository roleRepository;
	
	@Autowired
	private UserRoleRepository userRoleRepository;
	
	@Autowired
	private ComiteDptalRepository comiteDptalRepository;
	
	@Autowired
	private CodepaUserRepository codepaUserRepository;
	
	@Autowired
	private CodepaUserMapper codepaUserMapper;
	
	@Autowired
	private SecurityServiceImpl soapClientService;
	
	@Autowired
	private LogClient logClient;
	
	private final HttpServletRequest request;

	public UserServiceImpl(HttpServletRequest request) {
		this.request = request;
	}
	
	private EventLogDto toEventLogDto(Long cdUser, Integer codeEvent) {
		return EventLogDto.builder().cdUser(cdUser).cdEvent(codeEvent).build();
	}

	private void saveErrorLogDto(String txUserName, String message, String jsonIn, String portlet) {

		ErrorLogDto error = ErrorLogDto.builder().txCreationUser(txUserName).txDni(txUserName).txMessage(message)
				.txInJson(jsonIn).txPortlet(portlet).txLocalName(request.getLocalName())
				.txRemoteIp(request.getLocalAddr()).txRemoteIp(request.getRemoteAddr()).build();

		this.saveError(logClient, error);
	}
	
	@Override
	public ResponseUserDtoListar getUserWith(RequestUser request, Pageable pag) {
		try {
			Page<User> result = null;
			result = userRepository.findByUserFilter(request.txDniUser(), request.txFirstName(), request.txLastName(), pag);
			
			List<User> p = result.getContent();
			if (p != null && !p.isEmpty())
				return ResponseUserDtoListar.builder().message("Se consulto correctamente los Usuarios.").codResponse(1)
						.status("200").count(result.getTotalElements()).totalPages(result.getTotalPages())
						.currentPage(result.getNumber()).userList(userMapper.toUserListDto(p)).build();

			else
				return ResponseUserDtoListar.builder().message("No registran Usuarios con los filtros ingresados.")
						.codResponse(91).status("200").userList(null).build();

		} catch (Exception e) {
			return ResponseUserDtoListar.builder()
					.message("Error consultando los Usuarios.")
					.codResponse(2).status("200").userList(null).build();
		}

	}

	@Override
	@Transactional
	public ResponseUserDto saveUser(UsuarioDto userDto) throws IOException {
		try {
			
			List<String> listroles = new ArrayList<String>();
			UserDto userdto = null;
			boolean validRol = false;
			
			String valid = validUser(userDto, null, "Ins");
			if(!valid.equalsIgnoreCase("1"))
				return ResponseUserDto.builder()
						.message(valid)
						.codResponse(2).status("200").userDto(null).build();
			
			SoapResponseDto soapresponsedto = soapClientService.userLdap(userDto.txApplication(), userDto.txDniUser());
			//System.out.println("Respuesta LDAP");
			if (soapresponsedto.getState().equals("SUCCESS")) {
				if (soapresponsedto.getMessage().equals("Autenticacion exitosa")) {
					userdto = (UserDto) soapresponsedto.getResponse();
					listroles = userdto.getRolesList();
				} else {
					return ResponseUserDto.builder()
							.message("Error, no se pudo crear el Usuario porque no existe en LDAP.")
							.codResponse(2).status("200").userDto(null).build();
				}
			}
			else {
				return ResponseUserDto.builder()
						.message("Error, no se pudo crear el Usuario porque no existe en LDAP.")
						.codResponse(2).status("200").userDto(null).build();
			}
			
			User u = getUser(userDto.txDniUser());
			if(u != null)
				return ResponseUserDto.builder()
						.message("Error, Usuario ya existe.")
						.codResponse(2).status("200").userDto(null).build();
			
			Role r = roleRepository.findByCdRole(userDto.cdRole());
			if(r == null)
				return ResponseUserDto.builder()
						.message("Error, Rol no existe.")
						.codResponse(2).status("200").userDto(null).build();
			
			for(String rol: listroles){
				if (rol.equalsIgnoreCase(r.getTxRole())) {
					validRol = true;
					break;
				}	
			}
			
			if (!validRol)
				return ResponseUserDto.builder()
						.message("Error, no se pudo crear el Usuario porque no tiene el rol asignado en LDAP.")
						.codResponse(2).status("200").userDto(null).build();
			
			//Setea informacion del User
			Long seqCdUser = userRepository.getSeqUsuarios();
			u = userMapper.toUser(userDto, seqCdUser);
			
			UserRole ur = userMapper.toUserRole(u, r);
			u.setUserRole(ur);
			u = userRepository.save(u);
			
			// Guarda Codigo Departamental por Usuario
			List<ComiteDepartamental> listComiteDptal = getComiteDptal(r.getTxRole(), userDto.idComiteDptal());
			if(listComiteDptal != null && !listComiteDptal.isEmpty()) {
				for(ComiteDepartamental listComi: listComiteDptal){
					CodepaUser codepaUser = new CodepaUser();
					codepaUser = codepaUserMapper.toCodepaUser(listComi, u);
					codepaUser = codepaUserRepository.save(codepaUser);
				}
			}
			
			this.saveEvent(logClient, toEventLogDto(Long.parseLong(u.getTxDniUser()), CodeEvent.Create_User.getCode()));
			
			return ResponseUserDto.builder().message("Se creo correctamente el Usuario.").codResponse(1)
					.status("200").userDto(userMapper.toUserDto(u)).build();
			
		} catch (Exception e) {
			
			saveErrorLogDto(userDto.txDniUser(), "Error, actualizando Usuario: "+e.getMessage(), userDto.toString(), "/saveUser");
			
			return ResponseUserDto.builder()
					.message("Error, creando Usuario.")
					.codResponse(2).status("200").userDto(null).build();
		}
		
	}

	@Override
	@Transactional
	public ResponseUserDto updateUser(UpdateUserDto updateUserDto) throws IOException {
		try {
			
			String valid = validUser(null, updateUserDto, "Upd");
			if(!valid.equalsIgnoreCase("1"))
				return ResponseUserDto.builder()
						.message(valid)
						.codResponse(2).status("200").userDto(null).build();
			
			User u = getUser(updateUserDto.txDniUser());
			if(u == null)
				return ResponseUserDto.builder()
						.message("Error, Usuario no existe.")
						.codResponse(2).status("200").userDto(null).build();
			
			// Setea User
			u.setTxFirstName(updateUserDto.txFirstName());
			u.setTxLastName(updateUserDto.txLastName());
			u.setTxEmail(updateUserDto.txEmail());
			u.setTxUpdateUser(updateUserDto.txUpdateUser());
			u.setDtUpdate(new Date());
			
			userRepository.saveAndFlush(u);
			
			this.saveEvent(logClient, toEventLogDto(Long.parseLong(u.getTxDniUser()), CodeEvent.Update_User.getCode()));
			
			return ResponseUserDto.builder().message("Se actualizo correctamente el Usuario.").codResponse(1)
					.status("200").userDto(userMapper.toUserDto(u)).build();
			
		} catch (Exception e) {
			
			saveErrorLogDto(updateUserDto.txDniUser(), "Error, actualizando Usuario: "+e.getMessage(), updateUserDto.toString(), "/updateUser");
			
			return ResponseUserDto.builder()
					.message("Error, actualizando Usuario.")
					.codResponse(2).status("200").userDto(null).build();
		}
			
	}
	
	@Override
	@Transactional
	public ResponseUserDto asignaRoleUser(UpdateUserDto updateUserDto) throws IOException {
		try {
			
			String valid = validUser(null, updateUserDto, "Asi");
			if(!valid.equalsIgnoreCase("1"))
				return ResponseUserDto.builder()
						.message(valid)
						.codResponse(2).status("200").userDto(null).build();
			
			User u = getUser(updateUserDto.txDniUser());
			if(u == null)
				return ResponseUserDto.builder()
						.message("Error, Usuario no existe.")
						.codResponse(2).status("200").userDto(null).build();
			
			Role r = roleRepository.findByCdRole(updateUserDto.cdRole());
			if(r == null)
				return ResponseUserDto.builder()
						.message("Error, Rol no existe.")
						.codResponse(2).status("200").userDto(null).build();
			
			// Setea User
			u.setTxUpdateUser(updateUserDto.txUpdateUser());
			u.setDtUpdate(new Date());
			
			UserRole ur = getUserRole(u);
			
			//Eliminar UserRole
			deleteUserRole(u);
			
			// Setea UserRole			
			ur = userMapper.toUserRole(u, r);
			u.setUserRole(ur);
			
			userRepository.saveAndFlush(u);
			
			// Guarda Codigo Departamental por Usuario
			deleteCodepaUser(u.getTxDniUser());
			
			List<ComiteDepartamental> listComiteDptal = getComiteDptal(r.getTxRole(), updateUserDto.idComiteDptal());
			if(listComiteDptal != null && !listComiteDptal.isEmpty()) {
				for(ComiteDepartamental listComi: listComiteDptal){
					CodepaUser codepaUser = new CodepaUser();
					codepaUser = codepaUserMapper.toCodepaUser(listComi, u);
					codepaUser = codepaUserRepository.save(codepaUser);
				}
			}
			
			this.saveEvent(logClient, toEventLogDto(Long.parseLong(u.getTxDniUser()), CodeEvent.Asigna_Role.getCode()));
			
			return ResponseUserDto.builder().message("Se asigna Role correctamente al Usuario.").codResponse(1)
					.status("200").userDto(userMapper.toUserDto(u)).build();
			
		} catch (Exception e) {
			
			saveErrorLogDto(updateUserDto.txDniUser(), "Error, asignando Rol al Usuario: "+e.getMessage(), updateUserDto.toString(), "/asignaRoleUser");
			
			return ResponseUserDto.builder()
					.message("Error, asignando Rol al Usuario.")
					.codResponse(2).status("200").userDto(null).build();
		}
			
	}
	
	@Override
	@Transactional
	public ResponseUserDto activaUser(UpdateUserDto updateUserDto) throws IOException {
		try {
			
			String valid = validUser(null, updateUserDto, "Act");
			if(!valid.equalsIgnoreCase("1"))
				return ResponseUserDto.builder()
						.message(valid)
						.codResponse(2).status("200").userDto(null).build();
			
			User u = getUser(updateUserDto.txDniUser());
			if(u == null)
				return ResponseUserDto.builder()
						.message("Error, Usuario no existe.")
						.codResponse(2).status("200").userDto(null).build();
			
			u.setNuActive(updateUserDto.nuActive());
			u.setTxUpdateUser(updateUserDto.txUpdateUser());
			u.setDtUpdate(new Date());
			
			userRepository.saveAndFlush(u);
			if (updateUserDto.nuActive() == 1)
				this.saveEvent(logClient, toEventLogDto(Long.parseLong(u.getTxDniUser()), CodeEvent.Active_User.getCode()));
			else
				this.saveEvent(logClient, toEventLogDto(Long.parseLong(u.getTxDniUser()), CodeEvent.Inactive_User.getCode()));
			
			return ResponseUserDto.builder().message("Se actualiza estado correctamente del Usuario.").codResponse(1)
					.status("200").userDto(userMapper.toUserDto(u)).build();
			
		} catch (Exception e) {
			
			saveErrorLogDto(updateUserDto.txDniUser(), "Error, activa e inactiva Usuario: "+e.getMessage(), updateUserDto.toString(), "/activaUser");
			
			return ResponseUserDto.builder()
					.message("Error, activa e inactiva Usuario.")
					.codResponse(2).status("200").userDto(null).build();
		}
			
	}
	
	private void deleteUserRole(User dniUser) {
		userRoleRepository.deleteByDniUser(dniUser);
	}
	
	private void deleteCodepaUser(String idUsuario) {
		codepaUserRepository.deleteByIdUsuario(idUsuario);
	}
	
	private User getUser (String dniUser) {
		
		if (dniUser != null)
			return userRepository.findByTxDniUser(dniUser);
		
		return null;
		
	}
	
	private UserRole getUserRole (User dniUser) {
		
		if (dniUser != null)
			return userRoleRepository.findByTxDniUser(dniUser);
		
		return null;
		
	}
	
	private List<ComiteDepartamental> getComiteDptal(String txRole, Long idComite) {
		
		List<ComiteDepartamental> lista = new ArrayList<ComiteDepartamental>();
		
		switch(txRole)
		{
		   case "Administrador_Elecciones" :
			  lista = comiteDptalRepository.findAll();
		      break;
		   
		   case "Riesgo_Elecciones" :
			  lista = comiteDptalRepository.findAll();
		      break;
		      
		   case "ComiteDepartamental_Elecciones" :
			  lista.add(comiteDptalRepository.findByIdComiteDepartamental(idComite));
			  break;
			      
		   case "ComiteMunicipal_Elecciones" :
			  lista.add(comiteDptalRepository.findByIdComiteDepartamental(idComite));
			  break;
		   
		   default :
			  lista = null;
		}
		
		return lista;
	}
	
	/**
	 * @apiNote Metodo para validar User
	 * @param UsuarioDto, UpdateUserDto, ValidTipo
	 * @return Mensaje
	 */
	private String validUser(UsuarioDto request, UpdateUserDto requestUpd, String ValidTipo) {
		
		if (ValidTipo == "Ins") { 		// Valida saveUser
			
			if(request.txApplication() == null || request.txApplication().isEmpty())
				return "Error, Falta descripción de la Aplicación.";
			
			if(request.txDniUser() == null || request.txDniUser().isEmpty())
				return "Error, Falta numero de identificacion del Usuario.";
			
			if(request.txFirstName() == null || request.txFirstName().isEmpty())
				return "Error, Falta nombre del Usuario.";
			
			if(request.txLastName() == null || request.txLastName().isEmpty())
				return "Error, Falta apellido del Usuario.";
			
			if(request.cdRole() == null)
				return "Error, Falta codigo del Rol.";
			
			if((request.cdRole() == 2) || (request.cdRole() == 3)) {
				if(request.idComiteDptal() == null)
					return "Error, Falta codigo del Comite Departamental.";
			}
			
		} else if (ValidTipo == "Upd") { // Valida updateUser
			
			if(requestUpd.txDniUser() == null || requestUpd.txDniUser().isEmpty())
				return "Error, Falta numero de identificacion del Usuario.";
			
			if(requestUpd.txFirstName() == null || requestUpd.txFirstName().isEmpty())
				return "Error, Falta nombre del Usuario.";
			
			if(requestUpd.txLastName() == null || requestUpd.txLastName().isEmpty())
				return "Error, Falta apellido del Usuario.";
			
		} else if (ValidTipo == "Asi") { // Valida asignaRoleUser
			
			if(requestUpd.txDniUser() == null || requestUpd.txDniUser().isEmpty())
				return "Error, Falta numero de identificacion del Usuario.";
			
			if(requestUpd.cdRole() == null)
				return "Error, Falta codigo del Rol.";
			
			if((requestUpd.cdRole() == 2) || (requestUpd.cdRole() == 3)) {
				if(requestUpd.idComiteDptal() == null)
					return "Error, Falta codigo del Comite Departamental.";
			}
			
		} else {						// Valida activaUser
			
			if(requestUpd.txDniUser() == null || requestUpd.txDniUser().isEmpty())
				return "Error, Falta numero de identificacion del Usuario.";
			
			if(requestUpd.nuActive() == null)
				return "Error, Falta codigo del Estado de Usuario.";
			
		}	
		
		return "1";
		
	}
	
}
