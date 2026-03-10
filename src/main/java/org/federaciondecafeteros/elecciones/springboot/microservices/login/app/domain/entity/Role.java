/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author jsalina529
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ELE_ROLES")
@XmlRootElement
@NamedQuery(name = "Role.findAll", query = "SELECT c FROM Role c")
public class Role implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "ID_ROL")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long cdRole;

	@Size(max = 100)
	@Column(name = "NOMBRE_ROL", nullable = false)
	private String txRole;

	
	/*
	@Column(name = "NU_PRIORITY", nullable = false)
	private Integer nuPriority;

	@Size(max = 50)
	@Column(name = "TX_NAME")
	private String txName;

	@Size(max = 20)
	@Column(name = "TX_CN_CREATION_USER", nullable = false)
	private String txCreationUser;

	@Size(max = 20)
	@Column(name = "TX_CN_UPDATE_USER")
	private String txUpdateUser;

	@Column(name = "DT_CREATION", nullable = false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date dtCreation;

	@Column(name = "DT_UPDATE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dtUpdate;
*/
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "cdRole")
	private List<UserRole> listUserRole;

}
