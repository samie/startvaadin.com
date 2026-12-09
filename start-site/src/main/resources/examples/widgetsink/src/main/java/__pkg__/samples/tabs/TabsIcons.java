package {{package}}.samples.tabs;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;

import {{package}}.Sample;

@Sample(title = "Icons and badges", description = """
		A tab can hold any components: an icon before the label, a count badge after it.""")
public class TabsIcons extends Composite<Div> {

	public TabsIcons() {
		Tabs tabs = new Tabs();
		Badge count = new Badge("3");
		count.addThemeVariants(BadgeVariant.SMALL);
		tabs.add(new Tab(VaadinIcon.INBOX.create(), new Span("Inbox"), count),
				new Tab(VaadinIcon.STAR.create(), new Span("Starred")),
				new Tab(VaadinIcon.ARCHIVE.create(), new Span("Archive")));

		getContent().add(tabs);
	}

}
