/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.ui;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;

/**
 * The site's two-tone "Vaadin Initializr" wordmark with its "PRO" badge, shared by the
 * views' navbars. See the {@code .app-logo} rules in {@code styles/app.css} (Orbitron
 * display font, Aura accent and text tokens).
 *
 * @author Sami Ekblad
 */
class AppLogo extends H1 {

	AppLogo() {
		addClassName("app-logo");
		Span brand = new Span("Vaadin");
		brand.addClassName("app-logo-brand");
		Span product = new Span("Initializr");
		product.addClassName("app-logo-product");
		Span badge = new Span("PRO");
		badge.addClassName("app-logo-badge");
		add(brand, product, badge);
	}

}
