package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Hector Andres Trujillo
 *
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ELE_FUNCIONALIDADES_X_ROLES")
@NamedQuery(name = "FuncionalidadesXRoles.findAll", query = "SELECT e FROM FuncionalidadesXRoles e")
public class FuncionalidadesXRoles implements Serializable {

	    private static final long serialVersionUID = 1L;
	    
	    @Id
	    @Column(name = "CD_FUNCIONALIDADES_X_ROLES")
	    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="ELE_FUNC_X_ROLES_SEQ")
		@SequenceGenerator(name="ELE_FUNC_X_ROLES_SEQ", allocationSize = 1, initialValue = 1)
	    private Long cdFuncionalidadesXRoles;
		
	    @Column(name = "ACTIVO")
	    @Size(max = 1)
	    private Integer activo;
	    
	    @Size(max = 1)
	    @Column(name = "PERMISO")
	    private String permiso;
	    
	    @ManyToOne
		@JoinColumn(name = "ID_ROL")
	    private Role roles;
		
		@ManyToOne
		@JoinColumn(name = "ID_FUNCIONALIDAD")		
	    private Funcionalidades funcionalidades;
}
