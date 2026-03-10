/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author jsalinas529
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ELE_FUNCIONALIDADES")
@XmlRootElement
@NamedQuery(name = "Menu.findAll", query = "SELECT c FROM Menu c")
public class Menu implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @Column(name = "ID_FUNCIONALIDAD", nullable = false)
    private Long cdMenuOption;
    
    @Size(min = 1, max = 100)
    @Column(name = "NOMBRE_MENU", nullable = false)
    private String txLabel;
    
    @Size(max = 500)
    @Column(name = "DESCRIPCION")
    private String txDescription;
       
    @Size(max = 1)
    @Column(name = "TIPO")
    private String txType;
    
    @Column(name = "ID_FUNCION_PADRE")
    private Long cdParent;
    
    @Size(max = 100)
    @Column(name = "URL")
    private String txUrl;
                
    @Size(max = 50)
    @Column(name = "ICONO")
    private String txIcon;
    
    @Size(max = 200)
    @Column(name = "RUTA")
    private String txto;
    
    @Basic(optional = false)
    @Column(name = "NU_ORDEN", nullable = false)
    private Integer nuOrder;
/*

    

    

    
    @Size(max = 1)
    @Column(name = "TX_STATE")
    private String txState;
    
*/
    
}
