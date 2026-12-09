package {{package}}.samples.switchtoggle;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.checkbox.Switch;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.checkbox.CheckboxBasics;

@Sample(title = "Basics", description = """
		A switch turns a setting on or off at once, like a light switch. The change \
		applies without a Save button.""", related = CheckboxBasics.class)
public class SwitchBasics extends Composite<Div> {

	private final EventLog events = new EventLog();

	public SwitchBasics() {
		VerticalLayout layout = new VerticalLayout();
		Switch wifi = new Switch("Wi-Fi");
		wifi.setValue(true);
		wifi.addValueChangeListener((event) -> this.events.add("Wi-Fi " + (event.getValue() ? "on" : "off")));

		Switch bluetooth = new Switch("Bluetooth");
		bluetooth.setHelperText("Needed for headphones");

		Switch airplane = new Switch("Airplane mode");
		airplane.setEnabled(false);

		layout.setPadding(false);
		layout.add(wifi, bluetooth, airplane);

		getContent().add(layout, this.events);
	}

}
