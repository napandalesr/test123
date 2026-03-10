package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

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
@Table(name = "ELE_COMITE_DEPARTAMENTAL")
@XmlRootElement
@NamedQuery(name="ComiteDepartamental.findAll", query="SELECT c FROM ComiteDepartamental c")
public class ComiteDepartamental implements Serializable {
	
    private static final long serialVersionUID = 1L;
    
    @Id
	@Column(name="ID_COMITE_DEPARTAMENTAL", unique=true, nullable=false)
	private Long idComiteDepartamental;

	@Column(name="TX_NOMBRE_COMITE", nullable=false, length=50)
	private String txNombreComite;

    
}
