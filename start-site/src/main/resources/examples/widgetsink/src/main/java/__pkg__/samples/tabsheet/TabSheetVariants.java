package {{package}}.samples.tabsheet;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.TabSheet;
import com.vaadin.flow.component.tabs.TabSheetVariant;

import {{package}}.Sample;

@Sample(title = "Variants", description = """
		Filled tabs read as buttons, and **no border** drops the frame around the content. \
		Prefix and suffix add components beside the tabs.""")
public class TabSheetVariants extends Composite<Div> {

	public TabSheetVariants() {
		VerticalLayout layout = new VerticalLayout();
		TabSheet filled = sheet();
		filled.addThemeVariants(TabSheetVariant.AURA_TABS_FILLED);

		TabSheet borderless = sheet();
		borderless.addThemeVariants(TabSheetVariant.AURA_NO_BORDER);

		layout.setPadding(false);
		layout.add(filled, borderless);

		getContent().add(layout);
	}

	private TabSheet sheet() {
		TabSheet sheet = new TabSheet();
		sheet.add("Day", new Paragraph("Today's events"));
		sheet.add("Week", new Paragraph("This week's events"));
		sheet.add("Month", new Paragraph("This month's events"));
		sheet.setWidthFull();
		return sheet;
	}

}
