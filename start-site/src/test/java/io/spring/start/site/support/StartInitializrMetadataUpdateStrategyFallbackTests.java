/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.support;

import java.io.IOException;

import io.spring.initializr.generator.test.InitializrMetadataTestBuilder;
import io.spring.initializr.metadata.InitializrMetadata;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import org.springframework.http.HttpMethod;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withException;

/**
 * Fallback tests for {@link StartInitializrMetadataUpdateStrategy}, kept apart from the
 * upstream tests so that class stays untouched.
 *
 * @author Sami Ekblad
 */
class StartInitializrMetadataUpdateStrategyFallbackTests {

	@Test
	void transientFetchFailureFallsBackToExistingMetadata() {
		RestClient.Builder builder = RestClient.builder();
		MockRestServiceServer mockServer = MockRestServiceServer.bindTo(builder).build();
		InitializrMetadata metadata = new InitializrMetadataTestBuilder().addBootVersion("3.5.0", true).build();
		StartInitializrMetadataUpdateStrategy provider = new StartInitializrMetadataUpdateStrategy(builder.build(),
				new JsonMapper());
		mockServer.expect(requestTo(metadata.getConfiguration().getEnv().getSpringBootMetadataUrl()))
			.andExpect(method(HttpMethod.GET))
			.andRespond(withException(new IOException("Connection reset")));
		InitializrMetadata[] updated = new InitializrMetadata[1];
		assertThatCode(() -> updated[0] = provider.update(metadata)).doesNotThrowAnyException();
		// The transient failure must not wipe the versions: the existing list is
		// retained.
		assertThat(updated[0].getBootVersions().getContent()).singleElement()
			.satisfies((version) -> assertThat(version.getId()).isEqualTo("3.5.0"));
	}

}
