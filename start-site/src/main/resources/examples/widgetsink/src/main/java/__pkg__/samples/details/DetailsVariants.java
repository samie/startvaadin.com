package {{package}}.samples.details;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.details.DetailsVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;

@Sample(title = "Variants", description = """
		**Filled** gives the details a background, **reverse** moves the toggle to the end, \
		and **small** makes it compact.""")
public class DetailsVariants extends Composite<Div> {

	public DetailsVariants() {
		VerticalLayout layout = new VerticalLayout();
		layout.setPadding(false);
		layout.add(details("Filled", DetailsVariant.FILLED), details("Reverse", DetailsVariant.REVERSE),
				details("Small", DetailsVariant.SMALL));

		getContent().add(layout);
	}

	private Details details(String summary, DetailsVariant variant) {
		Details details = new Details(summary, new Paragraph("Content of the " + summary.toLowerCase() + " details."));
		details.addThemeVariants(variant);
		details.setWidthFull();
		return details;
	}

}
