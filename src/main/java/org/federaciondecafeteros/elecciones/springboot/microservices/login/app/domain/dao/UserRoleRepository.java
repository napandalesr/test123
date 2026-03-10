package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao;

import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Role;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.User;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, Long>{
	
	@Query(value = "SELECT r " +
		    "FROM Role r " +
		    "INNER JOIN UserRole ur ON r.cdRole = ur.cdRole " +
		    "INNER JOIN User u ON ur.txDniUser = u.txDniUser " +
		    "WHERE u.txDniUser = :txDniUser " , nativeQuery = false)
	List<Role> findByRoles(@Param("txDniUser") String txDniUser);
	
	UserRole findByTxDniUser(@Param("txDniUser") User txDniUser);
	
	@Modifying
	@Query("delete from UserRole ur where ur.txDniUser = :txDniUser")
	void deleteByDniUser(@Param("txDniUser") User txDniUser);
	
}
