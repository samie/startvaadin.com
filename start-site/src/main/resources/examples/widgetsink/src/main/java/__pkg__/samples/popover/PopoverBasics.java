package {{package}}.samples.popover;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.popover.Popover;
import com.vaadin.flow.component.popover.PopoverPosition;

import {{package}}.Sample;
import {{package}}.samples.dialog.DialogBasics;

@Sample(title = "Basics", description = """
		A popover opens next to its target on click and holds interactive content, here \
		the columns to show. It closes on a click outside.""", related = DialogBasics.class)
public class PopoverBasics extends Composite<Div> {

	public PopoverBasics() {
		Button columns = new Button("Columns", VaadinIcon.COG.create());

		CheckboxGroup<String> shown = new CheckboxGroup<>("Show columns", "Name", "Email", "Country", "Birthday");
		shown.select("Name", "Email");

		Popover popover = new Popover(shown);
		popover.setTarget(columns);
		popover.setPosition(PopoverPosition.BOTTOM_START);
		popover.setAriaLabel("Columns");

		getContent().add(columns, popover);
	}

}
