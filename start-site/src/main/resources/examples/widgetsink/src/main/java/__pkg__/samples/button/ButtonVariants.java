package {{package}}.samples.button;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import {{package}}.EventLog;
import {{package}}.Sample;

@Sample(title = "Variants", description = """
		A **primary** button marks the main action of a view; use one per view. The default \
		button is for secondary actions, and **tertiary** for the least important ones. \
		Success, warning and error colour a button by what it does.""", related = ButtonIcons.class)
public class ButtonVariants extends Composite<Div> {

	private final EventLog events = new EventLog();

	public ButtonVariants() {
		HorizontalLayout row = new HorizontalLayout();
		Button save = new Button("Save", (event) -> this.events.add("Saved"));
		save.addThemeVariants(ButtonVariant.PRIMARY);

		Button cancel = new Button("Cancel");

		Button help = new Button("Help");
		help.addThemeVariants(ButtonVariant.TERTIARY);

		Button approve = new Button("Approve");
		approve.addThemeVariants(ButtonVariant.SUCCESS);

		Button archive = new Button("Archive");
		archive.addThemeVariants(ButtonVariant.WARNING);

		Button delete = new Button("Delete");
		delete.addThemeVariants(ButtonVariant.ERROR);

		Button small = new Button("Small");
		small.addThemeVariants(ButtonVariant.SMALL);

		row.setWrap(true);
		row.add(save, cancel, help, approve, archive, delete, small);

		getContent().add(row, this.events);
	}

}
