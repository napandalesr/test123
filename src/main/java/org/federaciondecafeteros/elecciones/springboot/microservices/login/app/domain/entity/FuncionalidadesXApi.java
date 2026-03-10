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
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author
 *
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ELE_FUNCIONALIDADES_X_API")
@NamedQuery(name = "FuncionalidadesXApi.findAll", query = "SELECT e FROM FuncionalidadesXApi e")
public class FuncionalidadesXApi implements Serializable {

	    private static final long serialVersionUID = 1L;
	    
	    @Id
		@NotNull
		@Column(name="CD_FUNCIONALIDADES_X_API", unique=true, nullable=false)	
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long cdFuncionalidadesXApi;
	    
	    @Size(max = 200)
	    @Column(name = "RUTA_API")
	    private String rutaApi;
		
		@ManyToOne
		@JoinColumn(name = "ID_FUNCIONALIDAD")		
	    private Funcionalidades funcionalidades;
}
