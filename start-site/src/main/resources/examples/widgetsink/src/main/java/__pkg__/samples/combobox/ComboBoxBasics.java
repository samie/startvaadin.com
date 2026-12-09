package {{package}}.samples.combobox;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;

@Sample(title = "Basics", description = """
		A combo box filters its items as the user types. The item label generator decides \
		what shows for each item and what the filter matches.""")
public class ComboBoxBasics extends Composite<Div> {

	public ComboBoxBasics() {
		ComboBox<Person> comboBox = new ComboBox<>();
		comboBox.setLabel("Assignee");
		comboBox.setItems(DemoData.people());
		comboBox.setItemLabelGenerator(Person::name);
		comboBox.setPlaceholder("Type a name");
		comboBox.setClearButtonVisible(true);

		getContent().add(comboBox);
	}

}
