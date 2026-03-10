package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper;

import java.io.IOException;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.CodepaUser;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.ComiteDepartamental;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.User;
import org.springframework.stereotype.Component;



@Component
public class CodepaUserMapper {	
	
	/**
	 * @param ComiteDepartamental, User
	 * @return CodepaUser
	 * @throws IOException
	 */
	public CodepaUser toCodepaUser(ComiteDepartamental c, User u) {
		
		CodepaUser cu = new CodepaUser();
			
			if ((c != null) && (u != null)) {
				cu.setIdComite(c.getIdComiteDepartamental());
				cu.setIdUsuario(u.getTxDniUser());
				
				return cu;
			}
			return null;
	}
	
}
