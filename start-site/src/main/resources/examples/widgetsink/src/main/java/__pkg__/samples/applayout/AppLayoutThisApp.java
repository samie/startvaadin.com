package {{package}}.samples.applayout;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.markdown.Markdown;

import {{package}}.WidgetSinkLayout;
import {{package}}.Sample;
import {{package}}.SourceView;
import {{package}}.samples.sidenav.SideNavHierarchy;

@Sample(title = "This app", description = """
		App Layout is the frame of this very app: the navbar on top, and the drawer with \
		the side navigation. On a phone the drawer closes into the ☰ button. Its source \
		is below.""", related = SideNavHierarchy.class)
public class AppLayoutThisApp extends Composite<Div> {

	public AppLayoutThisApp() {
		getContent().add(new Markdown("Views use it through `@Route(layout = WidgetSinkLayout.class)`:"),
				new SourceView(WidgetSinkLayout.class));
	}

}
