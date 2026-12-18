/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.extension.properties;

import io.spring.initializr.generator.project.ProjectDescription;
import io.spring.initializr.generator.project.ProjectGenerationConfiguration;
import io.spring.initializr.generator.spring.properties.ApplicationPropertiesCustomizer;

import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;

/**
 * Writes the server port chosen in the UI (see {@link ServerPortProjectDescription}) to
 * the generated application properties as the default of a {@code PORT} environment
 * variable ({@code server.port=${PORT:8080}}), as Vaadin's own starters do, so hosting
 * platforms that assign the port can still override it. Registered in
 * {@code META-INF/spring.factories} so the upstream
 * {@code DefaultApplicationPropertiesCustomizer} stays untouched.
 *
 * @author Sami Ekblad
 */
@ProjectGenerationConfiguration
class ServerPortProjectGenerationConfiguration {

	// First, so server.port keeps its place above spring.application.name
	@Bean
	@Order(Ordered.HIGHEST_PRECEDENCE)
	ApplicationPropertiesCustomizer serverPortApplicationPropertiesCustomizer(ProjectDescription description) {
		return (properties) -> {
			if (description instanceof ServerPortProjectDescription serverPort && serverPort.getServerPort() != null) {
				properties.add("server.port", "${PORT:" + serverPort.getServerPort() + "}");
			}
		};
	}

}
