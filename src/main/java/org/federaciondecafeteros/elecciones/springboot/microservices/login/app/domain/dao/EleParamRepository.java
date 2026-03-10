package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao;

import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.EleParam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



@Repository
public interface EleParamRepository extends JpaRepository<EleParam, Long> {
	
	List<EleParam> findAll();
	
	EleParam findByTxLlave(@Param("txLlave") String txLlave);
	
}