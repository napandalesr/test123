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

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
*
* @author
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ELE_PARAM")
@NamedQuery(name="EleParam.findAll", query="SELECT d FROM EleParam d")
public class EleParam implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@NotNull
	@Column(name="ID_ELE_PARAM", unique=true, nullable=false)	
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idParam;
	
	@Column(name="TX_LLAVE")
	@NotNull
	private String txLlave;
	
	@Column(name="TX_VALOR")
	@NotNull
	private String txValor;
		
	@Column(name="TX_DESCRIPCION")
	@NotNull
	private String txDescripcion;
	
}
