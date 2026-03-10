package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao;

import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.ComiteDepartamental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComiteDptalRepository extends JpaRepository<ComiteDepartamental, Long>{
	
	List<ComiteDepartamental> findAll();
	
	ComiteDepartamental findByIdComiteDepartamental(Long idComiteDepartamental);
	
}
