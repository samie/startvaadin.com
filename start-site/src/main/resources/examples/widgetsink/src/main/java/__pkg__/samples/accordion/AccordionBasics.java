package {{package}}.samples.accordion;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextField;

import {{package}}.Sample;
import {{package}}.samples.details.DetailsBasics;
import {{package}}.samples.tabsheet.TabSheetBasics;

@Sample(title = "Basics", description = """
		An accordion is a stack of details where only one panel is open at a time. It \
		splits a long form or a set of topics into steps.""", related = { DetailsBasics.class, TabSheetBasics.class })
public class AccordionBasics extends Composite<Div> {

	public AccordionBasics() {
		Accordion accordion = new Accordion();
		accordion.add("Personal information", new VerticalLayout(new TextField("Name"), new EmailField("Email")));
		accordion.add("Billing address", new VerticalLayout(new TextField("Street"), new TextField("City")));
		accordion.add("Payment", new Paragraph("Pay by card or invoice."));
		accordion.setWidthFull();

		getContent().add(accordion);
	}

}
