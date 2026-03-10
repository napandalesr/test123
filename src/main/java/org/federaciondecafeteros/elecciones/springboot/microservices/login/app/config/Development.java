package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.config;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import org.springframework.context.annotation.Profile;

/**
 * @author Rodriguez Prieto, Andret Steven
 *
 */

@Documented
@Retention(RUNTIME)
@Target(TYPE)
@Profile({ "local", "development", "!production" })
public @interface Development {

}