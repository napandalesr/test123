package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
*
* @author Hector Andres Sanchez
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ELE_FUNCIONALIDADES")
@NamedQuery(name="Funcionalidades.findAll", query="SELECT d FROM Funcionalidades d")
public class Funcionalidades implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@NotNull
	@Column(name="ID_FUNCIONALIDAD", unique=true, nullable=false)	
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idFuncionalidad;
	
	@Column(name="NOMBRE_MENU")
	@NotNull
	private String nombreMenu;
	
	@Column(name="DESCRIPCION")
	@NotNull
	private String descripcion;
		
	@Column(name="TIPO")
	@NotNull
	@Size(max=1)
	private String Tipo;
	
	@Column(name="ID_FUNCION_PADRE")
	private Long idFuncionPadre;
	
	@Column(name="URL")
	private String url;
	
	@Column(name="ICONO")
	@Size(max=50)
	private String icono;
	
	@Column(name="RUTA")
	private String ruta;
	
	@Column(name="NU_ORDEN")
	private Integer nuOrden;
}
