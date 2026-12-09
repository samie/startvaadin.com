package {{package}}.samples.listbox;

import java.util.Set;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.listbox.MultiSelectListBox;

import {{package}}.Sample;

@Sample(title = "Multi select", description = """
		`MultiSelectListBox` picks several items. Its value is the `Set` of selected items.""")
public class ListBoxMulti extends Composite<Div> {

	public ListBoxMulti() {
		MultiSelectListBox<String> multiSelectListBox = new MultiSelectListBox<>();
		multiSelectListBox.setAriaLabel("Notify me about");
		multiSelectListBox.setItems("Comments", "Mentions", "New followers", "Weekly digest");
		multiSelectListBox.setValue(Set.of("Comments", "Mentions"));

		getContent().add(multiSelectListBox);
	}

}
