package {{package}}.samples.multiselectcombobox;

import java.util.Set;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.combobox.ComboBoxBasics;

@Sample(title = "Basics", description = """
		A multi-select combo box picks any number of items from a long, filterable list. \
		The selected items show as chips in the field.""", related = ComboBoxBasics.class)
public class MultiSelectComboBoxBasics extends Composite<Div> {

	public MultiSelectComboBoxBasics() {
		MultiSelectComboBox<String> multiSelectComboBox = new MultiSelectComboBox<>();
		multiSelectComboBox.setLabel("Countries");
		multiSelectComboBox.setItems(DemoData.countries());
		multiSelectComboBox.setValue(Set.of("Finland", "Japan"));
		multiSelectComboBox.setSelectedItemsOnTop(true);
		multiSelectComboBox.setWidth("20rem");

		getContent().add(multiSelectComboBox);
	}

}
