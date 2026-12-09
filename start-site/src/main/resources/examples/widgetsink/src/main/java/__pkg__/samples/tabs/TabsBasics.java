package {{package}}.samples.tabs;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;

import {{package}}.Sample;
import {{package}}.samples.tabsheet.TabSheetBasics;

@Sample(title = "Basics", description = """
		Tabs only switch the selection; you decide what changes. To show a different view \
		per tab, Tab Sheet does the switching for you. Home in this app uses tabs for \
		Cards and List.""", related = TabSheetBasics.class)
public class TabsBasics extends Composite<Div> {

	public TabsBasics() {
		VerticalLayout layout = new VerticalLayout();
		Span content = new Span("Showing: Details");
		Tabs tabs = new Tabs(new Tab("Details"), new Tab("Payment"), new Tab("Shipping"));
		tabs.addSelectedChangeListener((event) -> content.setText("Showing: " + event.getSelectedTab().getLabel()));

		layout.setPadding(false);
		layout.add(tabs, content);

		getContent().add(layout);
	}

}
