package {{package}}.samples.checkbox;

import java.util.Set;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;
import {{package}}.samples.checkboxgroup.CheckboxGroupBasics;

@Sample(title = "Select all", description = """
		An **indeterminate** checkbox shows that only some of the items below it are \
		selected. Click it to select all or none.""", related = CheckboxGroupBasics.class)
public class CheckboxSelectAll extends Composite<Div> {

	private static final Set<String> TOPPINGS = Set.of("Cheese", "Tomato", "Basil", "Olives");

	public CheckboxSelectAll() {
		VerticalLayout layout = new VerticalLayout();
		CheckboxGroup<String> toppings = new CheckboxGroup<>();
		toppings.setAriaLabel("Toppings");
		toppings.setItems(TOPPINGS);
		toppings.setValue(Set.of("Cheese", "Tomato"));

		Checkbox all = new Checkbox("All toppings");
		all.addValueChangeListener((event) -> {
			if (event.isFromClient()) {
				toppings.setValue(event.getValue() ? TOPPINGS : Set.of());
			}
		});
		toppings.addValueChangeListener((event) -> {
			all.setValue(event.getValue().size() == TOPPINGS.size());
			all.setIndeterminate(!event.getValue().isEmpty() && event.getValue().size() < TOPPINGS.size());
		});
		all.setIndeterminate(true);

		layout.setPadding(false);
		layout.add(all, toppings);

		getContent().add(layout);
	}

}
