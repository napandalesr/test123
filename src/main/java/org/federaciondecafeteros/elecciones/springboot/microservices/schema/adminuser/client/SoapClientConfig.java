package org.federaciondecafeteros.elecciones.springboot.microservices.schema.adminuser.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@Configuration
public class SoapClientConfig {

	@Value("${adminuser.name}")
	private String urlAdminUser;
	
    @Bean
    public Jaxb2Marshaller marshaller(){
        Jaxb2Marshaller jaxb2Marshaller = new Jaxb2Marshaller();
        jaxb2Marshaller.setContextPath("com.fedecafe.view.ws.soap");
        return jaxb2Marshaller;
    }

	@Bean
	public SOAPConnector soapConnector(Jaxb2Marshaller marshaller) {
		SOAPConnector client = new SOAPConnector();
		//client.setDefaultUri("https://adminusuariosqa.federaciondecafeteros.org/adminuser/SoapWebService");
		client.setDefaultUri(urlAdminUser);
		client.setMarshaller(marshaller);
		client.setUnmarshaller(marshaller);
		return client;
	}
}