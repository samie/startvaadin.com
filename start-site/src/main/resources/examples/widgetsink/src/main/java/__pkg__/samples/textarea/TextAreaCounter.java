package {{package}}.samples.textarea;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.value.ValueChangeMode;

import {{package}}.Sample;
import {{package}}.samples.textfield.TextFieldValueChangeMode;

@Sample(title = "Character counter", description = """
		`setMaxLength` stops typing at the limit. An eager value change mode updates the \
		count in the helper text on every keystroke.""", related = TextFieldValueChangeMode.class)
public class TextAreaCounter extends Composite<Div> {

	private static final int LIMIT = 140;

	public TextAreaCounter() {
		TextArea textArea = new TextArea();
		textArea.setLabel("Status");
		textArea.setWidthFull();
		textArea.setMaxLength(LIMIT);
		textArea.setValueChangeMode(ValueChangeMode.EAGER);
		textArea.setHelperText("0/" + LIMIT);
		textArea.addValueChangeListener((event) -> textArea.setHelperText(event.getValue().length() + "/" + LIMIT));

		getContent().add(textArea);
	}

}
