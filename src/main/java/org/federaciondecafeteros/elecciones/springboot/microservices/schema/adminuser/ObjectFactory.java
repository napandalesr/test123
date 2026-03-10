
package org.federaciondecafeteros.elecciones.springboot.microservices.schema.adminuser;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.fedecafe.view.ws.soap package. 
 * &lt;p&gt;An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _SoapResponseDto_QNAME = new QName("http://soap.ws.view.fedecafe.com/", "soapResponseDto");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.fedecafe.view.ws.soap
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link SoapResponseDto }
     * 
     */
    public SoapResponseDto createSoapResponseDto() {
        return new SoapResponseDto();
    }

    /**
     * Create an instance of {@link UserDto }
     * 
     */
    public UserDto createUserDto() {
        return new UserDto();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SoapResponseDto }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link SoapResponseDto }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.ws.view.fedecafe.com/", name = "soapResponseDto")
    public JAXBElement<SoapResponseDto> createSoapResponseDto(SoapResponseDto value) {
        return new JAXBElement<SoapResponseDto>(_SoapResponseDto_QNAME, SoapResponseDto.class, null, value);
    }

}
