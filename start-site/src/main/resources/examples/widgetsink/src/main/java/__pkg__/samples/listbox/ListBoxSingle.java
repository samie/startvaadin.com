package {{package}}.samples.listbox;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.listbox.ListBox;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;
import {{package}}.samples.radiogroup.RadioGroupBasics;

@Sample(title = "Single select", description = """
		A list box shows all its items at once and picks one of them, like a radio group \
		that looks like a menu.""", related = RadioGroupBasics.class)
public class ListBoxSingle extends Composite<Div> {

	public ListBoxSingle() {
		VerticalLayout layout = new VerticalLayout();
		Span chosen = new Span();
		ListBox<String> folders = new ListBox<>();
		folders.setAriaLabel("Folder");
		folders.setItems("Inbox", "Drafts", "Sent", "Archive");
		folders.addValueChangeListener((event) -> chosen.setText("Showing " + event.getValue()));
		folders.setValue("Inbox");

		layout.setPadding(false);
		layout.add(folders, chosen);

		getContent().add(layout);
	}

}
