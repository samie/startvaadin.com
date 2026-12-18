/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.extension.dependency.vaadin;

import io.spring.initializr.generator.buildsystem.DependencyScope;
import io.spring.initializr.generator.buildsystem.gradle.GradleBuild;
import io.spring.initializr.generator.buildsystem.gradle.GradleBuildSystem;
import io.spring.initializr.generator.buildsystem.gradle.GradleDependency;
import io.spring.initializr.generator.buildsystem.maven.MavenBuild;
import io.spring.initializr.generator.buildsystem.maven.MavenBuildSystem;
import io.spring.initializr.generator.buildsystem.maven.MavenDependency;
import io.spring.initializr.generator.condition.ConditionalOnBuildSystem;
import io.spring.initializr.generator.condition.ConditionalOnLanguage;
import io.spring.initializr.generator.condition.ConditionalOnRequestedDependency;
import io.spring.initializr.generator.language.java.JavaLanguage;
import io.spring.initializr.generator.project.ProjectDescription;
import io.spring.initializr.generator.project.ProjectGenerationConfiguration;
import io.spring.initializr.generator.spring.build.BuildCustomizer;
import io.spring.initializr.generator.spring.properties.ApplicationPropertiesCustomizer;
import io.spring.initializr.generator.version.VersionReference;

import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;

/**
 * What the Vaadin overlay adds to a generated Vaadin project: Dev Tunnel, browserless
 * tests, agent configuration, an {@code AppShell} and the application properties Vaadin's
 * own starters ship. Kept apart from the upstream
 * {@link VaadinProjectGenerationConfiguration} and registered in
 * {@code META-INF/spring.factories}, so the upstream files stay untouched.
 *
 * @author Sami Ekblad
 */
@ProjectGenerationConfiguration
@ConditionalOnRequestedDependency("vaadin")
class VaadinOverlayProjectGenerationConfiguration {

	@Bean
	@ConditionalOnBuildSystem(MavenBuildSystem.ID)
	BuildCustomizer<MavenBuild> vaadinOverlayMavenBuildCustomizer() {
		return (build) -> {
			build.dependencies()
				.add("dev-tunnel",
						MavenDependency.withCoordinates("org.parttio", "dev-tunnel")
							.version(VersionReference.ofValue(VaadinDevTunnel.VERSION))
							.optional(true));
			build.dependencies()
				.add("browserless-test-spring", MavenDependency.withCoordinates("com.vaadin", "browserless-test-spring")
					.scope(DependencyScope.TEST_COMPILE));
		};
	}

	@Bean
	@ConditionalOnBuildSystem(GradleBuildSystem.ID)
	BuildCustomizer<GradleBuild> vaadinOverlayGradleBuildCustomizer() {
		return (build) -> {
			build.dependencies()
				.add("dev-tunnel",
						GradleDependency.withCoordinates("org.parttio", "dev-tunnel")
							.version(VersionReference.ofValue(VaadinDevTunnel.VERSION))
							.configuration("developmentOnly"));
			build.dependencies()
				.add("browserless-test-spring",
						GradleDependency.withCoordinates("com.vaadin", "browserless-test-spring")
							.scope(DependencyScope.TEST_COMPILE));
		};
	}

	// Quiets Atmosphere (Vaadin's push transport) as Vaadin's own starters do. Ordered
	// just
	// before upstream's vaadin.launch-browser, which has the default (lowest) precedence.
	@Bean
	@Order(Ordered.LOWEST_PRECEDENCE - 1)
	ApplicationPropertiesCustomizer vaadinOverlayApplicationPropertiesCustomizer() {
		return (properties) -> properties.add("logging.level.org.atmosphere", "warn");
	}

	@Bean
	VaadinAgentConfigProjectContributor vaadinAgentConfigProjectContributor() {
		return new VaadinAgentConfigProjectContributor();
	}

	@Bean
	@ConditionalOnLanguage(JavaLanguage.ID)
	VaadinAppShellProjectContributor vaadinAppShellProjectContributor(ProjectDescription description) {
		return new VaadinAppShellProjectContributor(description.getPackageName());
	}

}
