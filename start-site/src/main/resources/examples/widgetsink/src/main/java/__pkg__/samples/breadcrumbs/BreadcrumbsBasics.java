package {{package}}.samples.breadcrumbs;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.breadcrumbs.Breadcrumbs;
import com.vaadin.flow.component.breadcrumbs.BreadcrumbsItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;

import {{package}}.HomeView;
import {{package}}.Sample;

@Sample(title = "Basics", description = """
		Breadcrumbs show where the page sits in the app's hierarchy, and each crumb links \
		up a level. Every sample page here has them above the title. In **router** mode \
		they follow the route hierarchy by themselves.""")
public class BreadcrumbsBasics extends Composite<Div> {

	public BreadcrumbsBasics() {
		Breadcrumbs breadcrumbs = new Breadcrumbs(Breadcrumbs.Mode.MANUAL);
		breadcrumbs.add(new BreadcrumbsItem("Home", HomeView.class, VaadinIcon.HOME.create()),
				new BreadcrumbsItem("Projects", "#projects"), new BreadcrumbsItem("Website", "#website"),
				new BreadcrumbsItem("Settings"));

		getContent().add(breadcrumbs);
	}

}
