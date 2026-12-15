/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.extension.build.maven;

import io.spring.initializr.generator.buildsystem.maven.MavenBuild;
import io.spring.initializr.generator.buildsystem.maven.MavenBuildSystem;
import io.spring.initializr.generator.condition.ConditionalOnBuildSystem;
import io.spring.initializr.generator.project.ProjectGenerationConfiguration;
import io.spring.initializr.generator.spring.build.BuildCustomizer;

import org.springframework.context.annotation.Bean;

/**
 * What the Vaadin overlay adds to every generated Maven project. Kept apart from the
 * upstream {@link MavenProjectGenerationConfiguration} and registered in
 * {@code META-INF/spring.factories}, so the upstream files stay untouched.
 *
 * @author Sami Ekblad
 */
@ProjectGenerationConfiguration
@ConditionalOnBuildSystem(MavenBuildSystem.ID)
class MavenOverlayProjectGenerationConfiguration {

	@Bean
	PomProvenanceCommentProjectContributor pomProvenanceCommentProjectContributor() {
		return new PomProvenanceCommentProjectContributor();
	}

	// A plain "mvn" runs the app
	@Bean
	BuildCustomizer<MavenBuild> springBootRunDefaultGoalCustomizer() {
		return (build) -> build.settings().defaultGoal("spring-boot:run");
	}

}
