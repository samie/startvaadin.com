/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.ui;

import io.spring.start.site.overlay.SiteProperties;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for {@link BuildInfo}.
 *
 * @author Sami Ekblad
 */
class BuildInfoTests {

	@Test
	void showsNameVersionCommitAndDate() {
		BuildInfo info = new BuildInfo(build("1.0.4982", "6489a0a", "2026-12-15"));
		assertThat(info.getTitleText()).isEqualTo("Vaadin Initializr v1.0.4982");
		assertThat(info.getDetailsText()).isEqualTo("6489a0a · 2026-12-15");
		assertThat(info.getClassNames()).contains("build-info");
	}

	@Test
	void leavesOutMissingAndUnfilteredValues() {
		BuildInfo info = new BuildInfo(build("1.0.@git.total.commit.count@", null, "2026-12-15"));
		assertThat(info.getTitleText()).isEqualTo("Vaadin Initializr");
		assertThat(info.getDetailsText()).isEqualTo("2026-12-15");
	}

	@Test
	void hidesDetailsWhenNoneAreKnown() {
		BuildInfo info = new BuildInfo(build(null, "", null));
		assertThat(info.getDetailsText()).isEmpty();
		assertThat(info.getChildren().filter((child) -> !child.isVisible())).hasSize(1);
	}

	private static SiteProperties.Build build(String version, String commit, String date) {
		SiteProperties.Build build = new SiteProperties.Build();
		build.setVersion(version);
		build.setCommit(commit);
		build.setDate(date);
		return build;
	}

}
