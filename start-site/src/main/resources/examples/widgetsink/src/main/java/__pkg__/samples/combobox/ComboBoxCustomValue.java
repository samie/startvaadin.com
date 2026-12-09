package {{package}}.samples.combobox;

import java.util.ArrayList;
import java.util.List;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;

import {{package}}.EventLog;
import {{package}}.Sample;

@Sample(title = "Custom values", description = """
		With `setAllowCustomValue(true)` the user can type a value that isn't in the list. \
		The custom value listener decides what to do with it, here add it as a new item.""")
public class ComboBoxCustomValue extends Composite<Div> {

	private final EventLog events = new EventLog();

	public ComboBoxCustomValue() {
		ComboBox<String> comboBox = new ComboBox<>();
		List<String> tags = new ArrayList<>(List.of("bug", "feature", "question"));
		comboBox.setLabel("Tag");
		comboBox.setItems(tags);
		comboBox.setAllowCustomValue(true);
		comboBox.setHelperText("Type a new tag and press Enter");
		comboBox.addCustomValueSetListener((event) -> {
			tags.add(event.getDetail());
			comboBox.setItems(tags);
			comboBox.setValue(event.getDetail());
			this.events.add("Added tag " + event.getDetail());
		});

		getContent().add(comboBox, this.events);
	}

}
