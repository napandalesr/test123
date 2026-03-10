package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao;

import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Funcionalidades;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * @author Hector Andres Sanchez
 *
 */

@Repository
public interface FuncionalidadRepository extends JpaRepository<Funcionalidades, Long>{
	
	@Query("SELECT f FROM Funcionalidades f")
	List<Funcionalidades> findAll();
	
	@Query("SELECT f FROM Funcionalidades f WHERE f.idFuncionalidad = :idFuncionalidad")
	Funcionalidades findByIdFuncionalidad(@Param("idFuncionalidad") Long idFuncionalidad);
	
	@Query("SELECT f FROM Funcionalidades f "
			+ "WHERE f.idFuncionalidad NOT IN ("
			+ "SELECT DISTINCT fr.funcionalidades.idFuncionalidad "
			+ "FROM FuncionalidadesXRoles fr "
			+ "WHERE fr.roles.cdRole = :idRol)")
	List<Funcionalidades> findByFuncionalidades (@Param("idRol") Long idRol);
}
