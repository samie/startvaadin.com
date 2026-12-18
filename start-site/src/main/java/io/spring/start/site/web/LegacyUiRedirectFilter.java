/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.web;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpHeaders;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Permanently redirects the Vaadin UI's former {@code /ui/*} mapping to the root, where
 * the UI is served now: {@code /ui/} to {@code /}, {@code /ui/statistics} to
 * {@code /statistics} and so on, keeping the query string. Browsers carry the {@code #!}
 * share fragment across the redirect, so old share links still fill the form. Only
 * {@code GET} and {@code HEAD} are redirected; nothing else was ever served there.
 *
 * @author Sami Ekblad
 */
public class LegacyUiRedirectFilter extends OncePerRequestFilter {

	private static final String LEGACY_PREFIX = "/ui";

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		String target = redirectTarget(request);
		if (target == null) {
			chain.doFilter(request, response);
			return;
		}
		response.setStatus(HttpServletResponse.SC_MOVED_PERMANENTLY);
		response.setHeader(HttpHeaders.LOCATION, target);
	}

	private String redirectTarget(HttpServletRequest request) {
		if (!"GET".equals(request.getMethod()) && !"HEAD".equals(request.getMethod())) {
			return null;
		}
		String contextPath = request.getContextPath();
		String path = request.getRequestURI().substring(contextPath.length());
		if (!path.equals(LEGACY_PREFIX) && !path.startsWith(LEGACY_PREFIX + "/")) {
			return null;
		}
		String rest = path.substring(LEGACY_PREFIX.length());
		String target = contextPath + (rest.isEmpty() ? "/" : rest);
		String query = request.getQueryString();
		return (query != null) ? target + "?" + query : target;
	}

}
