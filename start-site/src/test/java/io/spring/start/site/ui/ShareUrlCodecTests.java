/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.ui;

import java.util.LinkedHashSet;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Ensures the {@code #!} share-URL contract matches what the React UI documents in
 * {@code USING.adoc}.
 *
 * @author Vaadin UI Migration
 */
class ShareUrlCodecTests {

	@Test
	void encodeProducesHashBangFormat() {
		InitializrFormModel model = new InitializrFormModel();
		model.setType("maven-project");
		model.setLanguage("kotlin");
		model.setBootVersion("3.5.0");
		model.setGroupId("org.acme");
		model.setArtifactId("widget");
		model.setDependencies(new LinkedHashSet<>(java.util.List.of("web", "devtools")));
		String fragment = ShareUrlCodec.encode(model);
		assertThat(fragment).startsWith("#!");
		assertThat(fragment).contains("type=maven-project");
		assertThat(fragment).contains("language=kotlin");
		assertThat(fragment).contains("bootVersion=3.5.0");
		assertThat(fragment).contains("groupId=org.acme");
		assertThat(fragment).contains("artifactId=widget");
		assertThat(fragment).contains("dependencies=web%2Cdevtools");
	}

	@Test
	void decodeRoundtripsAllFields() {
		InitializrFormModel original = new InitializrFormModel();
		original.setType("gradle-project");
		original.setLanguage("java");
		original.setBootVersion("3.4.5");
		original.setGroupId("com.example");
		original.setArtifactId("demo");
		original.setName("Demo");
		original.setDescription("A test");
		original.setPackageName("com.example.demo");
		original.setPackaging("war");
		original.setJavaVersion("21");
		original.setConfigurationFileFormat("yaml");
		original.setExampleId("dashboard");
		original.setServerPort(9090);
		original.setDependencies(new LinkedHashSet<>(java.util.List.of("web", "actuator", "data-jpa")));

		String fragment = ShareUrlCodec.encode(original);
		InitializrFormModel restored = new InitializrFormModel();
		boolean applied = ShareUrlCodec.decodeInto(fragment, restored);
		assertThat(applied).isTrue();
		assertThat(restored.getType()).isEqualTo("gradle-project");
		assertThat(restored.getLanguage()).isEqualTo("java");
		assertThat(restored.getBootVersion()).isEqualTo("3.4.5");
		assertThat(restored.getGroupId()).isEqualTo("com.example");
		assertThat(restored.getArtifactId()).isEqualTo("demo");
		assertThat(restored.getName()).isEqualTo("Demo");
		assertThat(restored.getDescription()).isEqualTo("A test");
		assertThat(restored.getPackageName()).isEqualTo("com.example.demo");
		assertThat(restored.getPackaging()).isEqualTo("war");
		assertThat(restored.getJavaVersion()).isEqualTo("21");
		assertThat(restored.getConfigurationFileFormat()).isEqualTo("yaml");
		assertThat(restored.getExampleId()).isEqualTo("dashboard");
		assertThat(restored.getServerPort()).isEqualTo(9090);
		assertThat(restored.getDependencies()).containsExactly("web", "actuator", "data-jpa");
	}

	@Test
	void theDefaultServerPortStaysOutOfTheLinkAndOldLinksGetIt() {
		InitializrFormModel model = new InitializrFormModel();
		model.setType("maven-project");
		assertThat(ShareUrlCodec.encode(model)).doesNotContain("serverPort");

		InitializrFormModel restored = new InitializrFormModel();
		restored.setServerPort(9090);
		ShareUrlCodec.decodeInto("#!type=maven-project", restored);
		assertThat(restored.getServerPort()).isEqualTo(InitializrFormModel.DEFAULT_SERVER_PORT);
	}

	@Test
	void decodeKeepsJava17() {
		InitializrFormModel model = new InitializrFormModel();
		ShareUrlCodec.decodeInto("#!type=maven-project&javaVersion=17", model);
		assertThat(model.getJavaVersion()).isEqualTo("17");
	}

	@Test
	void decodeKeepsANewerJavaVersion() {
		InitializrFormModel model = new InitializrFormModel();
		ShareUrlCodec.decodeInto("#!type=maven-project&javaVersion=25", model);
		assertThat(model.getJavaVersion()).isEqualTo("25");
	}

	@Test
	void decodeReturnsFalseForBlankAndPlainHash() {
		InitializrFormModel model = new InitializrFormModel();
		assertThat(ShareUrlCodec.decodeInto(null, model)).isFalse();
		assertThat(ShareUrlCodec.decodeInto("", model)).isFalse();
		assertThat(ShareUrlCodec.decodeInto("#", model)).isFalse();
		assertThat(ShareUrlCodec.decodeInto("#!", model)).isFalse();
	}

	@Test
	void decodeIgnoresUnknownKeys() {
		InitializrFormModel model = new InitializrFormModel();
		model.setGroupId("untouched");
		boolean applied = ShareUrlCodec.decodeInto("#!unknown=garbage&type=maven-project", model);
		assertThat(applied).isTrue();
		assertThat(model.getType()).isEqualTo("maven-project");
		assertThat(model.getGroupId()).isEqualTo("untouched");
	}

}
