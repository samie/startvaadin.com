package {{package}}.samples.details;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;
import {{package}}.samples.accordion.AccordionBasics;

@Sample(title = "Basics", description = """
		Details hides content behind a summary the user clicks to expand. Use it for \
		information most people don't need.""", related = AccordionBasics.class)
public class DetailsBasics extends Composite<Div> {

	public DetailsBasics() {
		VerticalLayout layout = new VerticalLayout();
		Details shipping = new Details("Shipping and returns",
				new Paragraph("Free shipping on orders over €50. Return within 30 days."));
		Details care = new Details("Care instructions", new Paragraph("Machine wash at 30 °C."));
		care.setOpened(true);

		layout.setPadding(false);
		layout.add(shipping, care);

		getContent().add(layout);
	}

}
