/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.overlay;

import java.util.Map;

import org.junit.jupiter.api.Test;

import org.springframework.boot.SpringApplication;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.StandardEnvironment;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for {@link OverlayEnvironmentPostProcessor}.
 *
 * @author Sami Ekblad
 */
class OverlayEnvironmentPostProcessorTests {

	@Test
	void overlaySettingsAreAdded() {
		StandardEnvironment environment = new StandardEnvironment();
		new OverlayEnvironmentPostProcessor().postProcessEnvironment(environment, new SpringApplication());
		assertThat(environment.getProperty("server.mime-mappings.webmanifest")).isEqualTo("application/manifest+json");
		assertThat(environment.getProperty("application.statistics.file")).isEqualTo("statistics/statistics.json");
	}

	@Test
	void buildInfoIsFilteredFromThePom() {
		StandardEnvironment environment = new StandardEnvironment();
		new OverlayEnvironmentPostProcessor().postProcessEnvironment(environment, new SpringApplication());
		assertThat(environment.getProperty("application.build.name")).isEqualTo("Vaadin Initializr");
		assertThat(environment.getProperty("application.build.version")).matches("\\d+\\.\\d+\\.\\d+");
		assertThat(environment.getProperty("application.build.commit")).matches("[0-9a-f]{7,}");
		assertThat(environment.getProperty("application.build.date")).matches("\\d{4}-\\d{2}-\\d{2}");
	}

	@Test
	void anyOtherSourceOverridesTheOverlay() {
		StandardEnvironment environment = new StandardEnvironment();
		environment.getPropertySources()
			.addFirst(new MapPropertySource("test", Map.of("application.statistics.file", "")));
		new OverlayEnvironmentPostProcessor().postProcessEnvironment(environment, new SpringApplication());
		assertThat(environment.getProperty("application.statistics.file")).isEmpty();
	}

	@Test
	void overlayIsAddedOnce() {
		StandardEnvironment environment = new StandardEnvironment();
		OverlayEnvironmentPostProcessor processor = new OverlayEnvironmentPostProcessor();
		processor.postProcessEnvironment(environment, new SpringApplication());
		int sources = environment.getPropertySources().size();
		processor.postProcessEnvironment(environment, new SpringApplication());
		assertThat(environment.getPropertySources().size()).isEqualTo(sources);
	}

}
