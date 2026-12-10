/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.ui;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import io.spring.initializr.generator.project.ProjectDescription;
import io.spring.initializr.generator.version.Version;
import io.spring.initializr.metadata.DefaultMetadataElement;
import io.spring.initializr.metadata.Dependency;
import io.spring.initializr.metadata.DependencyGroup;
import io.spring.initializr.metadata.InitializrMetadata;
import io.spring.initializr.metadata.InitializrMetadataProvider;
import io.spring.initializr.web.project.DefaultProjectRequestToDescriptionConverter;
import io.spring.initializr.web.project.ProjectGenerationInvoker;
import io.spring.initializr.web.project.ProjectGenerationResult;
import io.spring.initializr.web.project.ProjectRequest;
import io.spring.initializr.web.project.WebProjectRequest;
import io.spring.start.site.extension.properties.ServerPortProjectDescription;
import io.spring.start.site.stats.StatisticsService;
import io.spring.start.site.ui.examples.Example;
import io.spring.start.site.ui.examples.ExampleCatalog;
import io.spring.start.site.ui.examples.ExampleOverlay;
import io.spring.start.site.ui.examples.ExampleProjectGenerationInvoker;

import org.springframework.context.ApplicationContext;
import org.springframework.util.StringUtils;

/**
 * Bridge between the Vaadin UI and the Initializr core. Wraps
 * {@link InitializrMetadataProvider} for read access to the catalog and
 * {@link ProjectGenerationInvoker} for in-JVM project generation, so the UI does not have
 * to round-trip through {@code /metadata/client} or {@code /starter.zip}.
 *
 * @author Vaadin UI Migration
 */
public class InitializrUiService {

	private final InitializrMetadataProvider metadataProvider;

	private final ProjectGenerationInvoker<ProjectRequest> invoker;

	private final ProjectGenerationInvoker<ProjectRequest> exampleInvoker;

	private final ExampleOverlay exampleOverlay = new ExampleOverlay();

	/** Request parameter that carries the server port from the form to generation. */
	static final String SERVER_PORT_PARAMETER = "serverPort";

	public InitializrUiService(InitializrMetadataProvider metadataProvider, ApplicationContext applicationContext) {
		this.metadataProvider = metadataProvider;
		this.invoker = new ProjectGenerationInvoker<>(applicationContext, InitializrUiService::toDescription);
		this.exampleInvoker = new ExampleProjectGenerationInvoker(applicationContext,
				InitializrUiService::toDescription);
	}

	/**
	 * Convert a request the standard way, into a description that also carries the server
	 * port from the request's {@value #SERVER_PORT_PARAMETER} parameter.
	 * @param request the request built from the form
	 * @param metadata the metadata to resolve the request against
	 * @return the project description
	 */
	private static ProjectDescription toDescription(ProjectRequest request, InitializrMetadata metadata) {
		ServerPortProjectDescription description = new ServerPortProjectDescription();
		new DefaultProjectRequestToDescriptionConverter().convert(request, description, metadata);
		if (request instanceof WebProjectRequest webRequest
				&& webRequest.getParameters().get(SERVER_PORT_PARAMETER) instanceof Integer port) {
			description.setServerPort(port);
		}
		return description;
	}

	public InitializrMetadata getMetadata() {
		return this.metadataProvider.get();
	}

	public List<DefaultMetadataElement> getTypes() {
		// Like start.spring.io, offer only full projects: the build-file-only types
		// (pom.xml, build.gradle) would drop the Application UI Sample Code template.
		return getMetadata().getTypes()
			.getContent()
			.stream()
			.filter((type) -> "project".equals(type.getTags().get("format")))
			.map(InitializrUiService::toDefaultElement)
			.toList();
	}

	public List<DefaultMetadataElement> getLanguages() {
		return getMetadata().getLanguages().getContent();
	}

	public List<DefaultMetadataElement> getBootVersions() {
		return getMetadata().getBootVersions().getContent();
	}

	public List<DefaultMetadataElement> getPackagings() {
		return getMetadata().getPackagings().getContent();
	}

	public List<DefaultMetadataElement> getJavaVersions() {
		return getMetadata().getJavaVersions().getContent();
	}

	public List<DefaultMetadataElement> getConfigurationFileFormats() {
		return getMetadata().getConfigurationFileFormats().getContent();
	}

	public List<Example> getExamples() {
		return ExampleCatalog.all();
	}

	public InitializrFormModel defaultFormModel() {
		InitializrFormModel model = new InitializrFormModel();
		// Opinionated defaults for this Vaadin-focused instance: a ready-to-generate
		// Maven / Java 21 project with the Vaadin starter preselected. Mirrors the
		// canonical bookmark shared with users. The Spring Boot version tracks the live
		// default (latest release from api.spring.io).
		model.setType("maven-project");
		model.setLanguage("java");
		model.setBootVersion(defaultId(getBootVersions(), null));
		model.setPackaging("jar");
		model.setJavaVersion(String.valueOf(InitializrFormModel.MINIMUM_JAVA_VERSION));
		model.setConfigurationFileFormat("properties");
		model.setGroupId("org.vaadin.example");
		model.setArtifactId("vaadin-demo");
		model.setName("vaadin-demo");
		model.setDescription("Demo project for Spring Boot and Vaadin");
		model.setPackageName("org.vaadin.example");
		model.getDependencies().add("vaadin");
		return model;
	}

	/**
	 * Return all dependency groups, with each entry tagged as valid/invalid for the
	 * supplied Spring Boot version. Mirrors the React UI: incompatible dependencies are
	 * shown but disabled (with a "Requires Spring Boot …" hint), never hidden.
	 * @param bootVersionId currently-selected Spring Boot version (may be null). When
	 * null, every entry is reported as valid.
	 * @return all dependency groups in catalog order; each {@code items} list preserves
	 * catalog order too.
	 */
	public List<DependencyGroupEntry> dependencyGroups(String bootVersionId) {
		Version bootVersion = (StringUtils.hasText(bootVersionId)) ? Version.safeParse(bootVersionId) : null;
		List<DependencyGroupEntry> result = new ArrayList<>();
		for (DependencyGroup group : getMetadata().getDependencies().getContent()) {
			List<DependencyEntry> items = new ArrayList<>();
			for (Dependency dependency : group.getContent()) {
				items.add(toEntry(dependency, bootVersion));
			}
			result.add(new DependencyGroupEntry(group.getName(), items));
		}
		return result;
	}

	public Optional<Dependency> getDependency(String id) {
		return Optional.ofNullable(getMetadata().getDependencies().get(id));
	}

	/**
	 * Name of the catalog group a dependency belongs to, such as "Developer Tools" or
	 * "Vaadin Add-ons", shown as its source badge.
	 * @param id the dependency id
	 * @return the group name, or empty if no group lists the dependency
	 */
	public Optional<String> groupName(String id) {
		return getMetadata().getDependencies()
			.getContent()
			.stream()
			.filter((group) -> group.getContent().stream().anyMatch((dependency) -> dependency.getId().equals(id)))
			.map(DependencyGroup::getName)
			.findFirst();
	}

	/**
	 * Compatibility hint for a single dependency at the supplied boot version. Used by
	 * the chip list to flag an already-selected dependency as no-longer-compatible when
	 * the user switches the Spring Boot version.
	 * @param dependency the dependency to check.
	 * @param bootVersionId currently-selected Spring Boot version (may be null).
	 * @return {@code null} when compatible (or when no boot version is in play); a
	 * user-facing "Requires Spring Boot …" message otherwise.
	 */
	public String incompatibilityHint(Dependency dependency, String bootVersionId) {
		Version bootVersion = (StringUtils.hasText(bootVersionId)) ? Version.safeParse(bootVersionId) : null;
		return toEntry(dependency, bootVersion).invalidMessage();
	}

	private static DependencyEntry toEntry(Dependency dependency, Version bootVersion) {
		if (bootVersion == null || dependency.match(bootVersion)) {
			return new DependencyEntry(dependency, true, null);
		}
		String requirement = (dependency.getVersionRequirement() != null) ? dependency.getVersionRequirement()
				: dependency.getCompatibilityRange();
		String message = (requirement != null && !requirement.isBlank()) ? "Requires Spring Boot " + requirement
				: "Not compatible with the selected Spring Boot version";
		return new DependencyEntry(dependency, false, message);
	}

	public byte[] generateZip(InitializrFormModel model) {
		ProjectGenerationResult result = generate(model, "generate");
		try {
			return zip(result.getRootDirectory());
		}
		finally {
			cleanTempFiles(result.getRootDirectory());
		}
	}

	/**
	 * Generate the project and return its files as text for the Explore UI.
	 * @param model current form state.
	 * @return map of relative path → file content (text). Binary files are surfaced with
	 * a placeholder value to keep the Explore UI consistent.
	 */
	public Map<String, String> explore(InitializrFormModel model) {
		ProjectGenerationResult result = generate(model, "explore");
		try {
			return walkAsText(result.getRootDirectory());
		}
		finally {
			cleanTempFiles(result.getRootDirectory());
		}
	}

	private ProjectGenerationResult generate(InitializrFormModel model, String uiAction) {
		WebProjectRequest request = new WebProjectRequest();
		request.initialize(getMetadata());
		request.getParameters().put(StatisticsService.UI_ACTION_PARAMETER, uiAction);
		request.getParameters().put(SERVER_PORT_PARAMETER, model.getServerPort());
		request.setType(model.getType());
		request.setLanguage(model.getLanguage());
		request.setBootVersion(model.getBootVersion());
		request.setGroupId(model.getGroupId());
		request.setArtifactId(model.getArtifactId());
		request.setName(model.getName());
		request.setDescription(model.getDescription());
		request.setPackageName(model.getPackageName());
		request.setPackaging(model.getPackaging());
		request.setJavaVersion(model.getJavaVersion());
		request.setConfigurationFileFormat(model.getConfigurationFileFormat());
		request.setBaseDir(model.getArtifactId());
		Example example = ExampleCatalog.find(model.getExampleId());
		Set<String> dependencies = new LinkedHashSet<>(model.getDependencies());
		if (example != null) {
			dependencies.addAll(example.dependencies());
		}
		request.setDependencies(new ArrayList<>(dependencies));
		ProjectGenerationInvoker<ProjectRequest> generator = (example != null) ? this.exampleInvoker : this.invoker;
		ProjectGenerationResult result = generator.invokeProjectStructureGeneration(request);
		if (example != null) {
			Path projectDirectory = StringUtils.hasText(model.getArtifactId())
					? result.getRootDirectory().resolve(model.getArtifactId()) : result.getRootDirectory();
			String name = StringUtils.hasText(model.getName()) ? model.getName() : model.getArtifactId();
			this.exampleOverlay.apply(projectDirectory, example,
					new ExampleOverlay.Project(model.getPackageName(), name, model.getDescription()));
		}
		return result;
	}

	private void cleanTempFiles(Path root) {
		// Each invoker only knows its own temporary files; the other one ignores the path
		this.invoker.cleanTempFiles(root);
		this.exampleInvoker.cleanTempFiles(root);
	}

	private byte[] zip(Path root) {
		try (ByteArrayOutputStream buffer = new ByteArrayOutputStream();
				ZipOutputStream zip = new ZipOutputStream(buffer);
				Stream<Path> walk = Files.walk(root)) {
			for (Path path : (Iterable<Path>) walk::iterator) {
				if (path.equals(root)) {
					continue;
				}
				String entryName = root.relativize(path).toString().replace('\\', '/');
				if (Files.isDirectory(path)) {
					zip.putNextEntry(new ZipEntry(entryName + "/"));
					zip.closeEntry();
				}
				else {
					zip.putNextEntry(new ZipEntry(entryName));
					Files.copy(path, zip);
					zip.closeEntry();
				}
			}
			zip.finish();
			return buffer.toByteArray();
		}
		catch (IOException ex) {
			throw new UncheckedIOException(ex);
		}
	}

	private Map<String, String> walkAsText(Path root) {
		Map<String, String> files = new LinkedHashMap<>();
		try (Stream<Path> walk = Files.walk(root)) {
			for (Path path : (Iterable<Path>) walk::iterator) {
				if (Files.isDirectory(path) || path.equals(root)) {
					continue;
				}
				String relative = root.relativize(path).toString().replace('\\', '/');
				if (isLikelyText(path)) {
					files.put(relative, Files.readString(path, StandardCharsets.UTF_8));
				}
				else {
					files.put(relative, "(binary file, %d bytes)".formatted(Files.size(path)));
				}
			}
		}
		catch (IOException ex) {
			throw new UncheckedIOException(ex);
		}
		return files;
	}

	private static boolean isLikelyText(Path path) {
		String name = path.getFileName().toString();
		return !name.endsWith(".jar") && !name.endsWith(".class") && !name.endsWith(".png") && !name.endsWith(".jpg")
				&& !name.endsWith(".gif") && !name.endsWith(".ico");
	}

	private static String defaultId(List<DefaultMetadataElement> elements, String fallback) {
		return elements.stream()
			.filter(DefaultMetadataElement::isDefault)
			.map(DefaultMetadataElement::getId)
			.findFirst()
			.orElse(fallback);
	}

	private static DefaultMetadataElement toDefaultElement(io.spring.initializr.metadata.Type type) {
		DefaultMetadataElement element = new DefaultMetadataElement();
		element.setId(type.getId());
		element.setName(type.getName());
		element.setDefault(type.isDefault());
		return element;
	}

	/**
	 * View of a single dependency for the picker / chip list, decorated with the
	 * Spring-Boot-version compatibility verdict.
	 *
	 * @param dependency the underlying Initializr {@link Dependency}.
	 * @param valid whether the dependency is compatible with the supplied Spring Boot
	 * version. {@code true} when no boot version is in play.
	 * @param invalidMessage user-facing hint when {@code valid} is {@code false} (e.g.
	 * {@code "Requires Spring Boot >=3.5.0 and <4.1.0-M1"}); {@code null} otherwise.
	 */
	public record DependencyEntry(Dependency dependency, boolean valid, String invalidMessage) {
	}

	/**
	 * Catalog group of {@link DependencyEntry dependencies} for the picker.
	 *
	 * @param name display name of the group (e.g. {@code "Web"}).
	 * @param items dependencies in this group, decorated with compatibility verdict.
	 */
	public record DependencyGroupEntry(String name, List<DependencyEntry> items) {
	}

}
