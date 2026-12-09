package {{package}}.samples.button;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import {{package}}.EventLog;
import {{package}}.Sample;

@Sample(title = "Disable on click", description = """
		`setDisableOnClick(true)` disables a button in the browser the moment it is clicked, \
		so a slow action can't run twice. Enable it again when the action is done.""",
		related = ButtonShortcuts.class)
public class ButtonDisableOnClick extends Composite<Div> {

	private final EventLog events = new EventLog();

	public ButtonDisableOnClick() {
		HorizontalLayout row = new HorizontalLayout();
		Button send = new Button("Send order");
		send.addThemeVariants(ButtonVariant.PRIMARY);
		send.setDisableOnClick(true);
		send.addClickListener((event) -> this.events.add("Order sent. The button stays disabled."));

		Button reset = new Button("Reset", (event) -> send.setEnabled(true));

		Button disabled = new Button("Always disabled");
		disabled.setEnabled(false);

		row.setWrap(true);
		row.add(send, reset, disabled);

		getContent().add(row, this.events);
	}

}
