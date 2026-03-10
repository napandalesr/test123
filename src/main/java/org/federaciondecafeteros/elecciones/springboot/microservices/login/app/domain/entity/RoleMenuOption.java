/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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
 * @author jsalina529
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ELE_FUNCIONALIDADES_X_ROLES")
@XmlRootElement
@NamedQuery(name = "RoleMenuOption.findAll", query = "SELECT c FROM RoleMenuOption c")
public class RoleMenuOption implements Serializable {
	
    private static final long serialVersionUID = 1L;
    
    @Id
    @Column(name = "cd_FUNCIONALIDADES_X_ROLES")
    private Long cdRoleMenuOption;
    
    @Column(name = "ID_ROL")
    private Long cdRole;
    
    @Column(name = "ID_FUNCIONALIDAD")
    private Long cdMenuOption;
    
}
