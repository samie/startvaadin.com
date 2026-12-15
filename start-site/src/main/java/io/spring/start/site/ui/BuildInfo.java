/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.ui;

import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import io.spring.start.site.overlay.SiteProperties;

/**
 * Small, dimmed build information shown in the drawer below the repository link: the
 * application name and version on one line, the commit and build date on the next. Values
 * come from {@link SiteProperties.Build}; missing ones, or ones the build left unfiltered
 * (an IDE run without Maven resource filtering), are left out.
 *
 * @author Sami Ekblad
 */
class BuildInfo extends Div {

	private final Span title = new Span();

	private final Span details = new Span();

	BuildInfo(SiteProperties.Build build) {
		addClassName("build-info");
		this.title.addClassName("build-info-title");
		this.details.addClassNames("build-info-details", "mono");
		String version = valueOf(build.getVersion());
		this.title.setText(join(" ", valueOf(build.getName()), (version != null) ? "v" + version : null));
		this.details.setText(join(" · ", valueOf(build.getCommit()), valueOf(build.getDate())));
		this.details.setVisible(!this.details.getText().isEmpty());
		add(this.title, this.details);
	}

	String getTitleText() {
		return this.title.getText();
	}

	String getDetailsText() {
		return this.details.getText();
	}

	private static String join(String delimiter, String... parts) {
		return Stream.of(parts).filter(Objects::nonNull).collect(Collectors.joining(delimiter));
	}

	// null when blank or still an unfiltered @property@ placeholder
	private static String valueOf(String value) {
		return (value == null || value.isBlank() || value.contains("@")) ? null : value;
	}

}
