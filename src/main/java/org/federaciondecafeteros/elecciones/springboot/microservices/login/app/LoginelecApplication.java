package org.federaciondecafeteros.elecciones.springboot.microservices.login.app;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.config.RibbonConfiguration;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.security.JWTAuthorizationFilter;
//import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.security.JWTAuthorizationFilter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.hystrix.EnableHystrix;
import org.springframework.cloud.netflix.ribbon.RibbonAutoConfiguration;
import org.springframework.cloud.netflix.ribbon.RibbonClients;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author Jsalina529
 *
 */

@EnableFeignClients
@EnableHystrix
@EnableDiscoveryClient
@AutoConfigureAfter(RibbonAutoConfiguration.class)
@RibbonClients(defaultConfiguration = RibbonConfiguration.class) 
@SpringBootApplication
public class LoginelecApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoginelecApplication.class, args);
		System.out.println("  .   ______   __    __  __  __   __  ______  __    __  __ _ _");
		System.out.println(" /\\\\ |  ____| |  |  |  ||  ||  \\ |  ||  ____||  |  |  | \\ \\ \\ \\");
		System.out.println("( ( )| |      |  |__|  ||  ||   \\|  || |  __ |  |  |  |  \\ \\ \\ \\");
		System.out.println(" \\\\/ | |      |   __   ||  ||       || | |  ||  |  |  |   ) ) ) )");
		System.out.println("  '  | |____  |  |  |  ||  ||  |\\   || |_|  ||  |__   |  / / / /");
		System.out.println(" ====|______| |__|  |__||__||__| \\__||______||________| /_/_/_/");
		
	}
	
	/*
	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				//registry.addMapping("/**").allowedOrigins("/**").allowedMethods("*").allowedHeaders("*");
				registry.addMapping("/**").allowedOrigins("http://localhost:3000");
			}
		};
	}
	
	
	
	@Bean
    public CorsFilter corsFilter() {
        final UrlBasedCorsConfigurationSource source=new UrlBasedCorsConfigurationSource();
        final CorsConfiguration config=new CorsConfiguration();
        config.setAllowCredentials(true);
        config.addAllowedHeader("*");
        config.addAllowedOrigin("*");
        config.addAllowedMethod("OPTIONS");
        config.addAllowedMethod("POST");
        config.addAllowedMethod("GET");
        config.addAllowedMethod("PUT");
        config.addAllowedMethod("DELETE");
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter((CorsConfigurationSource) source);

    }
    */
	
	@EnableWebSecurity
	@Configuration
	class WebSecurityConfig extends WebSecurityConfigurerAdapter {
		
		@Override
		protected void configure(HttpSecurity http) throws Exception {
			http.csrf().disable()
//				.addFilterAfter(new JWTAuthorizationFilter(), UsernamePasswordAuthenticationFilter.class)
				.authorizeRequests()
//				.antMatchers(HttpMethod.POST, "/v1.0/login").permitAll()
//				.antMatchers(HttpMethod.POST, "/v1.0/recoverpassword").permitAll()
				.antMatchers(HttpMethod.POST, "/**").permitAll()
				.antMatchers(HttpMethod.GET, "/actuator/health").permitAll()
				.antMatchers(HttpMethod.GET, "/actuator").permitAll()
//				.anyRequest().authenticated();
				.antMatchers("/employee/me").authenticated();
		}
	}
	
	
}
