package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao;

import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	
	List<User> findAll();
	
	User findByCdUser(@Param("cdUser") Long cdUser);
	
	User findByTxDniUser(@Param("txDniUser") String txDniUser);
	
	@Query(value="SELECT u FROM User u "
			+"WHERE (:dniUser is null OR u.txDniUser = :dniUser) "
			+"AND (:firstName is null OR UPPER(u.txFirstName) LIKE UPPER(concat('%', :firstName,'%'))) "
			+"AND (:lastName is null OR UPPER(u.txLastName) LIKE UPPER(concat('%', :lastName,'%'))) "
			+"ORDER BY u.txFirstName, u.txLastName "
			,countQuery = "SELECT count(*) FROM User u "
			+"WHERE (:dniUser is null OR u.txDniUser = :dniUser) "
			+"AND (:firstName is null OR UPPER(u.txFirstName) LIKE UPPER(concat('%', :firstName,'%'))) "
			+"AND (:lastName is null OR UPPER(u.txLastName) LIKE UPPER(concat('%', :lastName,'%'))) ", nativeQuery=false) 
	Page<User> findByUserFilter(
			@Param("dniUser") String dniUser,
			@Param("firstName") String firstName,
			@Param("lastName") String lastName,
			Pageable pageable);
	
	@Query(value="select ROUND(60 * (24 * (sysdate - FECHA_BLOQUEO_LOGIN))) as diff_min "
			+ "     from ele_usuarios "
			+ "    where id_usuario = :dniUser", nativeQuery=true)
	Long getTimeBloq(@Param("dniUser") String dniUser);
	
	@Query(value="SELECT ELE_USUARIOS_SEQ.nextval FROM dual", nativeQuery=true)
	Long getSeqUsuarios();
	
}