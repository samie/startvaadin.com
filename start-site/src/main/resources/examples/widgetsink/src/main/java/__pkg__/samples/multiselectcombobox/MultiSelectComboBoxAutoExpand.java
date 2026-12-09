package {{package}}.samples.multiselectcombobox;

import java.util.Set;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;

@Sample(title = "Auto expand", description = """
		By default chips that don't fit collapse into a counter. With auto expand the field \
		grows instead, so every chip stays visible.""")
public class MultiSelectComboBoxAutoExpand extends Composite<Div> {

	public MultiSelectComboBoxAutoExpand() {
		MultiSelectComboBox<String> multiSelectComboBox = new MultiSelectComboBox<>();
		multiSelectComboBox.setLabel("Skills");
		multiSelectComboBox.setItems("Java", "Kotlin", "SQL", "CSS", "TypeScript", "Docker", "Kubernetes", "Spring");
		multiSelectComboBox.setValue(Set.of("Java", "SQL", "CSS", "Docker", "Spring"));
		multiSelectComboBox.setAutoExpand(MultiSelectComboBox.AutoExpandMode.BOTH);
		multiSelectComboBox.setWidth("20rem");

		getContent().add(multiSelectComboBox);
	}

}
