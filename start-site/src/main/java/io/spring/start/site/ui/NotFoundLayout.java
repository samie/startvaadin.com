/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.ui;

import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.router.RouterLink;

/**
 * App layout of {@link NotFoundView}: the site's navbar logo, linking home, and the
 * visitor's saved light/dark preference, like the other views. A layout of its own
 * because an error view that is itself a router layout gets its content replaced by
 * Vaadin's client-side router outlet.
 *
 * @author Sami Ekblad
 */
public class NotFoundLayout extends AppLayout {

	private final Preferences preferences;

	public NotFoundLayout(Preferences preferences) {
		this.preferences = preferences;
		RouterLink home = new RouterLink(MainView.class);
		home.add(new AppLogo());
		home.addClassName("app-logo-link");
		home.getElement().setAttribute("aria-label", "Vaadin Initializr home");
		addToNavbar(home);
	}

	@Override
	protected void onAttach(AttachEvent attachEvent) {
		super.onAttach(attachEvent);
		this.preferences.loadTheme((theme) -> ThemeSupport.applyColorScheme(this, ThemeSupport.isDark(theme)));
	}

}
