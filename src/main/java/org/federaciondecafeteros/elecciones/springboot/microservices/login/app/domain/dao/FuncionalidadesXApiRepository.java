package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.FuncionalidadesXApi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import feign.Param;

/**
 * @author
 *
 */

@Repository
public interface FuncionalidadesXApiRepository extends JpaRepository<FuncionalidadesXApi, Long>{
	
	@Query(value="SELECT COUNT (*) "
			+ "  FROM Ele_Roles Ro "
			+ "     , Ele_Funcionalidades_X_Roles Fr "
			+ "     , Ele_Funcionalidades Fu "
			+ "     , Ele_Funcionalidades_X_Api Fa "
			+ " WHERE Ro.Nombre_Rol = :nomRole "
			+ "   AND Fr.Id_Rol = Ro.Id_Rol "
			+ "   AND FR.ACTIVO = 1 "
			+ "   AND Fu.Id_Funcionalidad = Fr.Id_Funcionalidad "
			+ "   AND Fa.Id_Funcionalidad = Fu.Id_Funcionalidad "
			+ "   AND Fa.Ruta_Api = :rutaApi", nativeQuery=true)
	Long getFunXApi(@Param("nomRole") String nomRole,
			        @Param("rutaApi") String rutaApi);
	
	@Query(value="SELECT count(*) "
			+ "FROM   ele_login_log "
			+ "WHERE  session_server = :txToken "
			+ "AND    logout_reason = 1 "
			+ "AND    dt_last_session > (SYSDATE - (SELECT tx_valor FROM ele_param WHERE id_ele_param = 3)/(60*24))"
			, nativeQuery=true)
	Long validSession(@Param("txToken") String txToken);
	
	@Transactional
	@Modifying
	@Query(value="UPDATE ele_login_log SET logout_reason = 2 "
			+ "WHERE session_server = :txToken"
			, nativeQuery=true)
	void closeSession(@Param("txToken") String txToken);
	
	@Transactional
	@Modifying
	@Query(value="UPDATE ele_login_log set dt_last_session = SYSDATE "
			+ "WHERE session_server = :txToken"
			, nativeQuery=true)
	void updateSession(@Param("txToken") String txToken);
	
}
