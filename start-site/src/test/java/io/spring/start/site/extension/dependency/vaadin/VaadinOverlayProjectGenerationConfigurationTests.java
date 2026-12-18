/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.extension.dependency.vaadin;

import io.spring.initializr.web.project.ProjectRequest;
import io.spring.start.site.SupportedBootVersion;
import io.spring.start.site.extension.AbstractExtensionTests;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for {@link VaadinOverlayProjectGenerationConfiguration}.
 *
 * @author Sami Ekblad
 */
class VaadinOverlayProjectGenerationConfigurationTests extends AbstractExtensionTests {

	private static final SupportedBootVersion BOOT_VERSION = SupportedBootVersion.latest();

	@Test
	void mavenBuildWithVaadinAddsDevTunnelAsOptionalDependency() {
		ProjectRequest request = createProjectRequest(BOOT_VERSION, "vaadin");
		assertThat(mavenPom(request)).containsIgnoringWhitespaces("""
				<dependency>
					<groupId>org.parttio</groupId>
					<artifactId>dev-tunnel</artifactId>
					<version>%s</version>
					<optional>true</optional>
				</dependency>
				""".formatted(VaadinDevTunnel.VERSION));
	}

	@Test
	void mavenBuildWithVaadinAddsBrowserlessTestDependency() {
		ProjectRequest request = createProjectRequest(BOOT_VERSION, "vaadin");
		assertThat(mavenPom(request)).hasDependency("com.vaadin", "browserless-test-spring", null, "test");
	}

	@Test
	void gradleBuildWithVaadinAddsDevTunnelAndBrowserlessTest() {
		ProjectRequest request = createProjectRequest(BOOT_VERSION, "vaadin", "data-jpa");
		assertThat(gradleBuild(request))
			.contains("developmentOnly 'org.parttio:dev-tunnel:" + VaadinDevTunnel.VERSION + "'")
			.contains("testImplementation 'com.vaadin:browserless-test-spring'");
	}

	@Test
	void mavenBuildWithoutVaadinDoesNotAddDevTunnel() {
		assertThat(mavenPom(createProjectRequest("data-jpa"))).doesNotContain("dev-tunnel")
			.doesNotContain("browserless-test-spring");
	}

	@Test
	void javaProjectWithVaadinGetsAppShellWithAuraAndColorScheme() {
		ProjectRequest request = createProjectRequest(BOOT_VERSION, "vaadin");
		assertThat(generateProject(request)).textFile("src/main/java/com/example/demo/AppShell.java")
			.contains("package com.example.demo;")
			.contains("@StyleSheet(Aura.STYLESHEET)")
			.contains("@StyleSheet(\"styles.css\")")
			.contains("@ColorScheme(ColorScheme.Value.LIGHT_DARK)")
			.contains("implements AppShellConfigurator");
		assertThat(generateProject(request)).containsFiles("src/main/resources/META-INF/resources/styles.css");
	}

	@Test
	void kotlinProjectWithVaadinDoesNotGetJavaAppShell() {
		ProjectRequest request = createProjectRequest(BOOT_VERSION, "vaadin");
		request.setLanguage("kotlin");
		assertThat(generateProject(request)).doesNotContainFiles("src/main/java/com/example/demo/AppShell.java",
				"src/main/kotlin/com/example/demo/AppShell.java");
	}

	@Test
	void projectWithoutVaadinDoesNotGetAppShell() {
		assertThat(generateProject(createProjectRequest("data-jpa")))
			.doesNotContainFiles("src/main/java/com/example/demo/AppShell.java");
	}

	@Test
	void projectWithVaadinQuietsAtmosphereLoggingAndLaunchesBrowser() {
		ProjectRequest request = createProjectRequest(BOOT_VERSION, "vaadin");
		assertThat(generateProject(request)).textFile("src/main/resources/application.properties")
			.containsSubsequence("logging.level.org.atmosphere=warn", "vaadin.launch-browser=true");
	}

	@Test
	void projectWithoutVaadinDoesNotQuietAtmosphereLogging() {
		assertThat(generateProject(createProjectRequest("data-jpa")))
			.textFile("src/main/resources/application.properties")
			.doesNotContain("org.atmosphere");
	}

}
