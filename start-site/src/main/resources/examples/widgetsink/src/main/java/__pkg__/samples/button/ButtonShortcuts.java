package {{package}}.samples.button;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.KeyModifier;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.textfield.TextFieldValidation;

@Sample(title = "Keyboard shortcuts", description = """
		`addClickShortcut` clicks a button from the keyboard: Enter submits the field, and \
		Ctrl+S (⌘S on a Mac) saves from anywhere on the page.""", related = TextFieldValidation.class)
public class ButtonShortcuts extends Composite<Div> {

	private final EventLog events = new EventLog();

	public ButtonShortcuts() {
		HorizontalLayout row = new HorizontalLayout();
		TextField search = new TextField("Search");

		Button find = new Button("Find", (event) -> this.events.add("Searching for " + search.getValue()));
		find.addThemeVariants(ButtonVariant.PRIMARY);
		find.addClickShortcut(Key.ENTER);

		Button save = new Button("Save", (event) -> this.events.add("Saved with a shortcut or a click"));
		save.addClickShortcut(Key.KEY_S, KeyModifier.CONTROL);
		save.addClickShortcut(Key.KEY_S, KeyModifier.META);
		save.setTooltipText("Ctrl+S");

		row.setWrap(true);
		row.setAlignItems(FlexComponent.Alignment.BASELINE);
		row.add(search, find, save);

		getContent().add(row, this.events);
	}

}
