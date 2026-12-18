/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.ui;

import com.vaadin.flow.router.RouteConfiguration;
import com.vaadin.flow.server.HttpStatusCode;
import com.vaadin.flow.server.ServiceInitEvent;
import com.vaadin.flow.server.VaadinRequest;
import com.vaadin.flow.server.VaadinResponse;
import com.vaadin.flow.server.VaadinServiceInitListener;
import com.vaadin.flow.server.communication.IndexHtmlResponse;

/**
 * Gives the HTML page of a path without a view an HTTP 404 status. Vaadin serves the same
 * host page for every path and resolves the route in a later request, so without this the
 * page that renders {@link NotFoundView} would answer 200: a "soft 404" that search
 * engines would index and crawlers would follow.
 *
 * @author Sami Ekblad
 */
public class NotFoundStatusInitListener implements VaadinServiceInitListener {

	@Override
	public void serviceInit(ServiceInitEvent event) {
		RouteConfiguration routes = RouteConfiguration.forRegistry(event.getSource().getRouter().getRegistry());
		event.addIndexHtmlRequestListener((response) -> setStatus(response, routes));
	}

	private void setStatus(IndexHtmlResponse response, RouteConfiguration routes) {
		VaadinRequest request = response.getVaadinRequest();
		VaadinResponse vaadinResponse = response.getVaadinResponse();
		if (request == null || vaadinResponse == null) {
			return;
		}
		if (!isRoute(routes, request.getPathInfo())) {
			vaadinResponse.setStatus(HttpStatusCode.NOT_FOUND.getCode());
		}
	}

	static boolean isRoute(RouteConfiguration routes, String pathInfo) {
		String path = (pathInfo != null) ? pathInfo.replaceAll("^/+|/+$", "") : "";
		return routes.getRoute(path).isPresent();
	}

}
