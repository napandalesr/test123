package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper;

import java.io.IOException;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseUserDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.UsuarioDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.UserDtoListar;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Role;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.User;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.UserRole;
import org.springframework.stereotype.Component;



@Component
public class UserMapper {	
	
	/**
	 * @param Usuarios
	 * @return
	 */
	public List<UserDtoListar> toUserListDto(List<User> user) {
		if (user != null && !user.isEmpty()) {
			return user.stream()
					.map(this::toUserList)
					.collect(Collectors.toList());
		}
		return Collections.emptyList();
	}
	
	/**
	 * @param Usuarios
	 * @return UserListDto
	 * @throws IOException
	 */
	public UserDtoListar toUserList(User p) {
		
		return UserDtoListar.builder()
				.txDniUser(p.getTxDniUser())
				.txFirstName(p.getTxFirstName())
				.txLastName(p.getTxLastName())
				.txEmail(p.getTxEmail())
				.nuActive(p.getNuActive())
				.cdRole(p.getUserRole().getCdRole().getCdRole())
				.build();
	}
	
	/**
	 * @description Metodo para setear datos UserDto a User
	 * @param UsuarioDto
	 * @return User
	 * @throws IOException 
	 */
	public User toUser(UsuarioDto e, Long cdUser) {
		
		User u = new User();
		
		if(e != null) {
			u.setTxDniUser(e.txDniUser());
			u.setTxFirstName(e.txFirstName());
			u.setTxLastName(e.txLastName());
			u.setTxEmail(e.txEmail());
			u.setNuActive(1L);
			u.setNuResetPassword(0L);
			u.setCdUser(cdUser);
			u.setNuIntentosLogin(0L);
			u.setTxCreationUser(e.txCreationUser());
			u.setDtCreation(new Date());
			
			return u;
		}
		return null;
	}
	
	/**
	 * @param User, Role
	 * @return UserRole
	 * @throws IOException
	 */
	public UserRole toUserRole(User u, Role r) {
		
		UserRole ur = new UserRole();
			
			if ((u != null) && (r != null)) {
				ur.setTxDniUser(u);
				ur.setCdRole(r);
				
				return ur;
			}
			return null;
	}
	
	/**
	 * @description Metodo para crear un ResponseUserDto
	 * @param User 
	 * @return ResponseUserDto
	 * @throws IOException 
	 */
	public ResponseUserDto toResponseUserDto(User u, Integer codResponse, String message, String status) {
		
		return ResponseUserDto.builder()
				.codResponse(codResponse)
				.message(message)
				.status(status)
				.userDto(toUserDto(u))
				.build();
	}
	
	/**
	 * @description Metodo para convertir un User a UserDto
	 * @param User
	 * @return UserDto
	 */
	public UsuarioDto toUserDto(User u) {
		
	UsuarioDto userDto = new UsuarioDto();
		
		if (u != null) {
			userDto.txDniUser(u.getTxDniUser());
			userDto.txFirstName(u.getTxFirstName());
			userDto.txLastName(u.getTxLastName());
			userDto.txEmail(u.getTxEmail());
			userDto.txCreationUser(u.getTxCreationUser());
			userDto.cdRole(u.getUserRole().getCdRole().getCdRole());
			
			return userDto;
		}
		return null;	
	}
	
}
