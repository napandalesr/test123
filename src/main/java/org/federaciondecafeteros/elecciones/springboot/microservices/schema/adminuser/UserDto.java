
package org.federaciondecafeteros.elecciones.springboot.microservices.schema.adminuser;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Clase Java para userDto complex type.
 * 
 * &lt;p&gt;El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="userDto"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;sequence&amp;gt;
 *         &amp;lt;element name="rolesList" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="txDocument" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="txEmail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *         &amp;lt;element name="txFullNameUser" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&amp;gt;
 *       &amp;lt;/sequence&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "userDto", propOrder = {
    "rolesList",
    "txDocument",
    "txEmail",
    "txFullNameUser"
})
public class UserDto {

    @XmlElement(nillable = true)
    protected List<String> rolesList;
    protected String txDocument;
    protected String txEmail;
    protected String txFullNameUser;

    /**
     * Gets the value of the rolesList property.
     * 
     * &lt;p&gt;
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a &lt;CODE&gt;set&lt;/CODE&gt; method for the rolesList property.
     * 
     * &lt;p&gt;
     * For example, to add a new item, do as follows:
     * &lt;pre&gt;
     *    getRolesList().add(newItem);
     * &lt;/pre&gt;
     * 
     * 
     * &lt;p&gt;
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getRolesList() {
        if (rolesList == null) {
            rolesList = new ArrayList<String>();
        }
        return this.rolesList;
    }

    /**
     * Obtiene el valor de la propiedad txDocument.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTxDocument() {
        return txDocument;
    }

    /**
     * Define el valor de la propiedad txDocument.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTxDocument(String value) {
        this.txDocument = value;
    }

    /**
     * Obtiene el valor de la propiedad txEmail.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTxEmail() {
        return txEmail;
    }

    /**
     * Define el valor de la propiedad txEmail.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTxEmail(String value) {
        this.txEmail = value;
    }

    /**
     * Obtiene el valor de la propiedad txFullNameUser.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTxFullNameUser() {
        return txFullNameUser;
    }

    /**
     * Define el valor de la propiedad txFullNameUser.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTxFullNameUser(String value) {
        this.txFullNameUser = value;
    }

}
