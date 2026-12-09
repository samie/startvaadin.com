package {{package}}.samples.textfield;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;

import {{package}}.Sample;
import {{package}}.samples.grid.GridSortingFiltering;

@Sample(title = "Value change modes", description = """
		By default the server hears about a new value when the field loses focus. \
		**Eager** sends every keystroke, which suits live filtering. **Lazy** waits until \
		the user pauses typing.""", related = GridSortingFiltering.class)
public class TextFieldValueChangeMode extends Composite<Div> {

	public TextFieldValueChangeMode() {
		VerticalLayout layout = new VerticalLayout();
		layout.setPadding(false);
		layout.add(field("On change (default)", ValueChangeMode.ON_CHANGE), field("Eager", ValueChangeMode.EAGER),
				field("Lazy, after 500 ms", ValueChangeMode.LAZY));

		getContent().add(layout);
	}

	private TextField field(String label, ValueChangeMode mode) {
		Span heard = new Span();
		TextField field = new TextField(label);
		field.setValueChangeMode(mode);
		field.setHelperComponent(heard);
		field.addValueChangeListener((event) -> heard.setText("Server got: " + event.getValue()));
		return field;
	}

}
