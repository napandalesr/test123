package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.LoginLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginLogRepository extends JpaRepository<LoginLog, Long>{

	List<LoginLog> findAll();
	
	@Query(value = "SELECT l.* "
			+ "FROM   ele_login_log l "
			+ "WHERE  dt_begin > sysdate-(8/24) "
			+ "AND    session_server = :txSessionServer "
			+ "AND    logout_reason  = 1"
			, nativeQuery = true)
	LoginLog findByTxSessionServer(String txSessionServer);
	
	@Modifying
    @Query(value = "update ele_login_log set logout_reason = 2 where logout_reason = 1 and cn_user = :cn_user", nativeQuery = true)
    @Transactional
    void updateLoginLogout(@Param("cn_user") String cn_user);
	
}
