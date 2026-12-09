package {{package}}.samples.tabs;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;

import {{package}}.Sample;
import {{package}}.samples.sidenav.SideNavHierarchy;

@Sample(title = "Vertical", description = """
		Vertical tabs stack in a column, for a settings page with many sections. For app \
		navigation, use Side Nav.""", related = SideNavHierarchy.class)
public class TabsVertical extends Composite<Div> {

	public TabsVertical() {
		Tabs tabs = new Tabs();
		tabs.add(new Tab("Account"), new Tab("Privacy"), new Tab("Notifications"), new Tab("Billing"));
		tabs.setOrientation(Tabs.Orientation.VERTICAL);

		getContent().add(tabs);
	}

}
