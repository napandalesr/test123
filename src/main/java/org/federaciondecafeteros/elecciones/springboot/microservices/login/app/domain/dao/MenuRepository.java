package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao;

import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



@Repository
public interface MenuRepository extends JpaRepository<Menu, String> {
	
	@Query(value = "SELECT Ef.ID_FUNCIONALIDAD\r\n"
				 + "     , Ef.NOMBRE_MENU\r\n"
				 + "     , Ef.DESCRIPCION\r\n"
				 + "     , Ef.TIPO\r\n"
				 + "     , Ef.ID_FUNCION_PADRE\r\n"
				 + "     , Ef.URL\r\n"
				 + "     , Ef.ICONO\r\n"
				 + "     , Ef.RUTA\r\n"
				 + "     , Ef.NU_ORDEN\r\n"
				 + "  FROM Ele_Funcionalidades Ef"
				 + "     , Ele_Funcionalidades_X_Roles Er"
				 + "     , Ele_Roles R\r\n"
				 + " WHERE Ef.Id_Funcionalidad = Er.Id_Funcionalidad\r\n"
				 + "   AND Er.Activo = 1\r\n"
				 + "   AND Er.Id_Rol = R.Id_Rol\r\n"
				 + "   AND R.Nombre_Rol = :txRole\r\n"
				 + "ORDER BY Ef.NU_ORDEN", 
					nativeQuery = true)
					
	List<Menu> findByMenuOption(@Param("txRole") String txRole);
}