/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.ui;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Mutable POJO bound to the Vaadin form by {@code Binder}. Mirrors the React
 * {@code Initializr.js} reducer's {@code values} shape.
 *
 * @author Vaadin UI Migration
 */
public class InitializrFormModel {

	private String type;

	private String language;

	private String bootVersion;

	private String groupId;

	private String artifactId;

	private String name;

	private String description;

	private String packageName;

	private String packaging;

	/**
	 * The lowest Java version Vaadin supports, and the form's default. Older versions are
	 * still offered for projects without Vaadin; with Vaadin, the generator raises them
	 * to this version (see {@code VaadinVersionProjectDescriptionCustomizer}).
	 */
	public static final int MINIMUM_JAVA_VERSION = 21;

	private String javaVersion;

	private String configurationFileFormat;

	private String exampleId;

	/** The port the generated application listens on, written as {@code server.port}. */
	public static final int DEFAULT_SERVER_PORT = 8080;

	private Integer serverPort = DEFAULT_SERVER_PORT;

	private Set<String> dependencies = new LinkedHashSet<>();

	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = toProjectType(type);
	}

	/**
	 * Map a build-file-only type to the matching full project type. The form offers only
	 * full projects, but share links and saved preferences may still carry the old ids.
	 * @param type a project type id
	 * @return the full project type for {@code maven-build} and {@code gradle-build},
	 * otherwise {@code type} unchanged
	 */
	public static String toProjectType(String type) {
		if ("maven-build".equals(type)) {
			return "maven-project";
		}
		if ("gradle-build".equals(type)) {
			return "gradle-project";
		}
		return type;
	}

	public String getLanguage() {
		return this.language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getBootVersion() {
		return this.bootVersion;
	}

	public void setBootVersion(String bootVersion) {
		this.bootVersion = bootVersion;
	}

	public String getGroupId() {
		return this.groupId;
	}

	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}

	public String getArtifactId() {
		return this.artifactId;
	}

	public void setArtifactId(String artifactId) {
		this.artifactId = artifactId;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPackageName() {
		return this.packageName;
	}

	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

	public String getPackaging() {
		return this.packaging;
	}

	public void setPackaging(String packaging) {
		this.packaging = packaging;
	}

	public String getJavaVersion() {
		return this.javaVersion;
	}

	public void setJavaVersion(String javaVersion) {
		this.javaVersion = javaVersion;
	}

	public Integer getServerPort() {
		return this.serverPort;
	}

	public void setServerPort(Integer serverPort) {
		this.serverPort = serverPort;
	}

	public String getConfigurationFileFormat() {
		return this.configurationFileFormat;
	}

	public void setConfigurationFileFormat(String configurationFileFormat) {
		this.configurationFileFormat = configurationFileFormat;
	}

	public String getExampleId() {
		return this.exampleId;
	}

	public void setExampleId(String exampleId) {
		this.exampleId = exampleId;
	}

	public Set<String> getDependencies() {
		return this.dependencies;
	}

	public void setDependencies(Set<String> dependencies) {
		this.dependencies = (dependencies != null) ? new LinkedHashSet<>(dependencies) : new LinkedHashSet<>();
	}

}
