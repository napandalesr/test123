/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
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
@Table(name = "ELE_USUARIOS_X_ROLES")
@XmlRootElement
@NamedQuery(name = "UserRole.findAll", query = "SELECT c FROM UserRole c")
public class UserRole implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @Column(name = "CD_USER_ROLE")
    @SequenceGenerator(name = "ELE_USUARIOS_X_ROLES_SEQ", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ELE_USUARIOS_X_ROLES_SEQ")
    private Long cdUserRole;
    
    @ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="ID_ROL", nullable=false, updatable=false)
    private Role cdRole;
        
    //@ManyToOne(fetch=FetchType.LAZY)
	//@JoinColumn(name="ID_USUARIO", nullable=false, updatable=false)
    //private User cdUser;
    
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="ID_USUARIO", nullable=false, updatable=false)
    private User txDniUser;
    
}
