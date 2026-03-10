package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao;

import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.CodepaUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CodepaUserRepository extends JpaRepository<CodepaUser, Long>{
	
	List<CodepaUser> findByIdUsuario(@Param("idUsuario") String idUsuario);
	
	@Modifying
	@Query("delete from CodepaUser u where u.idUsuario = :idUsuario")
	void deleteByIdUsuario(@Param("idUsuario") String idUsuario);
	
}
