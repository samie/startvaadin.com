package {{package}}.samples.checkbox;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;
import {{package}}.samples.switchtoggle.SwitchBasics;

@Sample(title = "Basics", description = """
		A checkbox is a yes or no choice that takes effect when the form is submitted. For \
		a setting that applies at once, use a Switch.""", related = SwitchBasics.class)
public class CheckboxBasics extends Composite<Div> {

	public CheckboxBasics() {
		VerticalLayout layout = new VerticalLayout();
		Checkbox terms = new Checkbox("I accept the terms and conditions");
		terms.setRequiredIndicatorVisible(true);

		Checkbox newsletter = new Checkbox("Send me the newsletter", true);
		newsletter.setHelperText("About once a month");

		Checkbox disabled = new Checkbox("Disabled");
		disabled.setEnabled(false);

		layout.setPadding(false);
		layout.add(terms, newsletter, disabled);

		getContent().add(layout);
	}

}
