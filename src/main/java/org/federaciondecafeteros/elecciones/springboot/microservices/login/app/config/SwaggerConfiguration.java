package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * @author Rodriguez Prieto, Andret Steven
 *
 */

@Configuration
@Profile("swagger && !production")
@EnableSwagger2
public class SwaggerConfiguration {

	@Bean
	public Docket swaggerGrowerApi10() {
		return new Docket(DocumentationType.SWAGGER_2).useDefaultResponseMessages(false)
				.directModelSubstitute(Object.class, Void.class).groupName("login-api-1.0").select()
				.apis(RequestHandlerSelectors.basePackage(
						"org.federaciondecafeteros.regulacion.springboot.microservices.login.app.web.v10"))
				.paths(PathSelectors.any()).build().apiInfo(new ApiInfoBuilder().version("1.0").title("Login API")
						.description("Documentation API Login v1.0").build());
	}

}
