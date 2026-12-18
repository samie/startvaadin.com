/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.ui;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ErrorParameter;
import com.vaadin.flow.router.HasErrorParameter;
import com.vaadin.flow.router.NotFoundException;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.server.HttpStatusCode;

/**
 * Page shown for any path that has no view, in place of Vaadin's default "route not
 * found" page: a short explanation and a button back to the generator, under the site's
 * navbar logo (see {@link NotFoundLayout}). The HTML page itself gets its 404 status from
 * {@link NotFoundStatusInitListener}.
 *
 * @author Sami Ekblad
 */
@PageTitle("Page not found · " + Branding.NAME)
@ParentLayout(NotFoundLayout.class)
public class NotFoundView extends Div implements HasErrorParameter<NotFoundException> {

	private final Span path = new Span();

	public NotFoundView() {
		addClassName("not-found");
		Span code = new Span("404");
		code.addClassName("not-found-code");
		H2 title = new H2("Page not found");
		title.addClassName("not-found-title");
		this.path.addClassName("mono");
		Paragraph message = new Paragraph();
		message.addClassName("not-found-message");
		message.add(new Span("There is nothing at "), this.path, new Span(". The link may be outdated."));
		Button back = new Button("Back to the Initializr", new Icon(VaadinIcon.ARROW_LEFT),
				(event) -> getUI().ifPresent((ui) -> ui.navigate(MainView.class)));
		back.addThemeVariants(ButtonVariant.PRIMARY);
		add(code, title, message, back);
	}

	@Override
	public int setErrorParameter(BeforeEnterEvent event, ErrorParameter<NotFoundException> parameter) {
		this.path.setText("/" + event.getLocation().getPath());
		return HttpStatusCode.NOT_FOUND.getCode();
	}

}
