/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.web;

import jakarta.servlet.FilterChain;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import org.springframework.http.HttpHeaders;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

/**
 * Tests for {@link LegacyUiRedirectFilter}.
 *
 * @author Sami Ekblad
 */
class LegacyUiRedirectFilterTests {

	private final LegacyUiRedirectFilter filter = new LegacyUiRedirectFilter();

	private final FilterChain chain = mock(FilterChain.class);

	@ParameterizedTest
	@CsvSource({ "/ui, , /", "/ui/, , /", "/ui/statistics, , /statistics", "/ui/stats, , /stats",
			"/ui/, type=maven-project, /?type=maven-project", "/ui/unknown/page, a=1&b=2, /unknown/page?a=1&b=2" })
	void legacyPathIsRedirectedPermanently(String path, String query, String location) throws Exception {
		MockHttpServletRequest request = new MockHttpServletRequest("GET", path);
		request.setQueryString(query);
		MockHttpServletResponse response = new MockHttpServletResponse();
		this.filter.doFilter(request, response, this.chain);
		assertThat(response.getStatus()).isEqualTo(301);
		assertThat(response.getHeader(HttpHeaders.LOCATION)).isEqualTo(location);
		verify(this.chain, never()).doFilter(any(), any());
	}

	@Test
	void headIsRedirected() throws Exception {
		MockHttpServletResponse response = new MockHttpServletResponse();
		this.filter.doFilter(new MockHttpServletRequest("HEAD", "/ui/"), response, this.chain);
		assertThat(response.getStatus()).isEqualTo(301);
	}

	@ParameterizedTest
	@CsvSource({ "GET, /", "GET, /uix", "GET, /statistics", "GET, /starter.zip", "POST, /ui/" })
	void otherRequestsPassThrough(String method, String path) throws Exception {
		MockHttpServletRequest request = new MockHttpServletRequest(method, path);
		MockHttpServletResponse response = new MockHttpServletResponse();
		this.filter.doFilter(request, response, this.chain);
		verify(this.chain).doFilter(request, response);
		assertThat(response.getHeader(HttpHeaders.LOCATION)).isNull();
	}

	@Test
	void contextPathIsKept() throws Exception {
		MockHttpServletRequest request = new MockHttpServletRequest("GET", "/site/ui/statistics");
		request.setContextPath("/site");
		MockHttpServletResponse response = new MockHttpServletResponse();
		this.filter.doFilter(request, response, this.chain);
		assertThat(response.getHeader(HttpHeaders.LOCATION)).isEqualTo("/site/statistics");
	}

}
