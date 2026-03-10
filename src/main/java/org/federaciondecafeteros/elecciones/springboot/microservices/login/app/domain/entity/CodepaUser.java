package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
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
@Table(name = "ELE_CODEPA_X_USUARIOS")
@XmlRootElement
@NamedQuery(name="CodepaUser.findAll", query="SELECT c FROM CodepaUser c")
public class CodepaUser implements Serializable {
	
    private static final long serialVersionUID = 1L;
    
    @Id
    @SequenceGenerator(name="ELE_CODEPA_X_USUARIOS_SEQ", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="ELE_CODEPA_X_USUARIOS_SEQ")
   	@Column(name="ID_CODEPA_X_USUARIOS", nullable=false)
   	private Long idCodepaUser;
    
	@Column(name="ID_COMITE", nullable=false)
	private Long idComite;
	
	@Column(name="ID_USUARIO", nullable=false, length=20)
	private String idUsuario;
    
}
