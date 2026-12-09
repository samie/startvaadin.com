package {{package}}.samples.tabsheet;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.TabSheet;

import {{package}}.Sample;
import {{package}}.samples.tabs.TabsBasics;

@Sample(title = "Basics", description = """
		A tab sheet shows one of several views at a time, with tabs to switch between them. \
		Each tab's content is attached only when it is selected. This page uses one for \
		Example and Source.""", related = TabsBasics.class)
public class TabSheetBasics extends Composite<Div> {

	public TabSheetBasics() {
		TabSheet tabSheet = new TabSheet();
		tabSheet.add("Overview", new Paragraph("A summary of the project."));
		tabSheet.add(new Tab(VaadinIcon.USERS.create(), new Span("Team")),
				new Paragraph("Ada, Alan and Grace."));
		tabSheet.add("Settings", new Paragraph("Notifications and access."));
		tabSheet.setWidthFull();

		getContent().add(tabSheet);
	}

}
