package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao;

import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface RoleRepository extends JpaRepository<Role, Long>{
	
	@Query("SELECT r FROM Role r ORDER BY r.txRole ASC")
	List<Role> findAll();
	
	@Query("SELECT r FROM Role r WHERE r.cdRole = :idRol")
	Role findByIdRol(@Param("idRol") Long idRol);
	Role findByCdRole(@Param("cdRole") Long cdRole);
	
	@Query(value="SELECT r FROM Role r "
			+ "WHERE (:cdRole is null OR r.cdRole = :cdRole) "
			+ "ORDER BY r.txRole", nativeQuery=false)
	List<Role> findByCdRoleList(Long cdRole);

}