/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
*
* @author Eperez
*/


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ELE_USUARIOS")
@XmlRootElement
@NamedQuery(name = "User.findAll", query = "SELECT c FROM User c")
public class User implements Serializable {

   private static final long serialVersionUID = 1L;
   
   @Id
   @Column(name = "ID_USUARIO")
   private String txDniUser;
   
   @Column(name = "CD_USUARIO")
   private Long cdUser;
   
   @Size(max = 50)
   @Column(name = "NOMBRES", nullable = false)
   private String txFirstName;
   
   @Size(max = 50)
   @Column(name = "APELLIDOS", nullable = false)
   private String txLastName;
   
   @Size(max = 50)
   @Column(name = "EMAIL")
   private String txEmail;
   
   @Column(name = "FECHA_CREACION", nullable = false)
   @Temporal(TemporalType.TIMESTAMP)
   private Date dtCreation;
           
   
   @Size(max = 20)
   @Column(name = "USUARIO_CREACION", nullable = false)
   private String txCreationUser;
   
   @Column(name = "FECHA_ULTIMA_MODIFICACION")
   @Temporal(TemporalType.TIMESTAMP)
   private Date dtUpdate;
   
   @Size(max = 20)
   @Column(name = "USUARIO_ULTIMA_MODIFICACION")
   private String txUpdateUser;
   
   @Column(name = "ESTADO", nullable = false)
   private Long nuActive;
   

   @Column(name = "RENOVAR_CONTRASENA")
   private Long nuResetPassword;
   
   @Column(name = "INTENTOS_LOGIN")
   private Long nuIntentosLogin;
   
   @Column(name = "FECHA_BLOQUEO_LOGIN")
   @Temporal(TemporalType.TIMESTAMP)
   private Date dtBloqueoLogin;
             
   //@OneToMany(cascade = CascadeType.ALL, mappedBy="cdUser")
   //private List<UserRole> listUserRole;
   
   @OneToOne(cascade = CascadeType.ALL, mappedBy="txDniUser", fetch = FetchType.LAZY)
   private UserRole userRole;
    
}
