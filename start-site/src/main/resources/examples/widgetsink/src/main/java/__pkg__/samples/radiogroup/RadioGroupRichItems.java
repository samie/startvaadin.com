package {{package}}.samples.radiogroup;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.data.renderer.ComponentRenderer;

import {{package}}.Sample;

@Sample(title = "Rich items", description = """
		A `ComponentRenderer` turns each option into any component, here a plan name with \
		its price and description.""")
public class RadioGroupRichItems extends Composite<Div> {

	public record Plan(String name, String price, String description) {
	}

	public RadioGroupRichItems() {
		RadioButtonGroup<RadioGroupRichItems.Plan> radioButtonGroup = new RadioButtonGroup<>();
		radioButtonGroup.setLabel("Plan");
		radioButtonGroup.setItems(new Plan("Free", "€0", "For trying things out"), new Plan("Team", "€12", "For small teams"),
				new Plan("Business", "€29", "With priority support"));
		radioButtonGroup.setRenderer(new ComponentRenderer<>((plan) -> {
			Span price = new Span(plan.price() + " / month");
			price.addClassName("secondary");
			return new Div(new Div(plan.name() + " · " + plan.description()), price);
		}));

		getContent().add(radioButtonGroup);
	}

}
