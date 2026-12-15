/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.overlay;

import java.io.IOException;
import java.io.UncheckedIOException;

import org.springframework.boot.EnvironmentPostProcessor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.PropertiesPropertySourceLoader;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MutablePropertySources;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.ClassPathResource;

/**
 * Adds {@value #LOCATION} to the environment with the lowest precedence, so the overlay's
 * application settings live outside the upstream {@code application.yml}. Also adds the
 * build-time filtered {@value #BUILD_INFO_LOCATION}, when present. Registered in
 * {@code META-INF/spring.factories}, a file upstream does not have.
 *
 * @author Sami Ekblad
 */
public class OverlayEnvironmentPostProcessor implements EnvironmentPostProcessor {

	/**
	 * Classpath location of the overlay's application settings.
	 */
	public static final String LOCATION = "overlay-application.yml";

	/**
	 * Classpath location of the site's build information, filtered from
	 * {@code start-site/pom.xml} properties at build time.
	 */
	public static final String BUILD_INFO_LOCATION = "site-build-info.properties";

	@Override
	public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
		MutablePropertySources sources = environment.getPropertySources();
		if (sources.contains(LOCATION)) {
			return;
		}
		try {
			for (PropertySource<?> source : new YamlPropertySourceLoader().load(LOCATION,
					new ClassPathResource(LOCATION))) {
				sources.addLast(source);
			}
			ClassPathResource buildInfo = new ClassPathResource(BUILD_INFO_LOCATION);
			if (buildInfo.exists()) {
				for (PropertySource<?> source : new PropertiesPropertySourceLoader().load(BUILD_INFO_LOCATION,
						buildInfo)) {
					sources.addLast(source);
				}
			}
		}
		catch (IOException ex) {
			throw new UncheckedIOException(ex);
		}
	}

}
