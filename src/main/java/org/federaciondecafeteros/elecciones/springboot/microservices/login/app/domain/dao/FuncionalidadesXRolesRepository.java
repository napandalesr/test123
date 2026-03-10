package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.FuncionalidadesXRoles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import feign.Param;

/**
 * @author Hector Andres Sanchez
 *
 */

@Repository
public interface FuncionalidadesXRolesRepository extends JpaRepository<FuncionalidadesXRoles, Long>{
	
	@Query("SELECT fr FROM FuncionalidadesXRoles fr")
	List<FuncionalidadesXRoles> findAll();
	
	@Query("SELECT fr FROM FuncionalidadesXRoles fr "
			+ "WHERE roles.cdRole = :idRol "
			+ "AND funcionalidades.idFuncionalidad = :idFuncionalidad")
	FuncionalidadesXRoles findRolAndFuncionalidad(
			@Param("idRol") Long idRol,
			@Param("idFuncionalidad") Long idFuncionalidad);
		
	@Query("SELECT fr FROM FuncionalidadesXRoles fr WHERE fr.cdFuncionalidadesXRoles = :cdFuncionalidadesXRoles")
	FuncionalidadesXRoles findByCdFuncionalidadesXRoles(@Param("cdFuncionalidadesXRoles") Long cdFuncionalidadesXRoles);
	
	@Transactional 
	@Modifying 
	@Query(value="INSERT INTO ELE_FUNCIONALIDADES_X_ROLES ( "
			+ " ID_ROL, ID_FUNCIONALIDAD, ACTIVO, CD_FUNCIONALIDADES_X_ROLES, PERMISO ) "
			+ " VALUES ("
			+ ":idRol, :idFuncionalidad, :activo, ELE_FUNC_X_ROLES_SEQ.NEXTVAL, :permiso)", nativeQuery = true)
	void saveFuncionalidadXRol(
			@Param("idRol") Long idRol, 
			@Param("idFuncionalidad") Long idFuncionalidad, 
			@Param("activo") Integer activo, 
			@Param("permiso") String permiso);
	
	@Query("SELECT fr FROM FuncionalidadesXRoles fr "
			+ "JOIN FETCH fr.roles r "
			+ "JOIN FETCH fr.funcionalidades f "
			+ "WHERE fr.roles.cdRole = :idRol "
			+ "ORDER BY f.descripcion")
	List<FuncionalidadesXRoles> findByFuncionalidadesXRol (@Param("idRol") Long idRol);
}
