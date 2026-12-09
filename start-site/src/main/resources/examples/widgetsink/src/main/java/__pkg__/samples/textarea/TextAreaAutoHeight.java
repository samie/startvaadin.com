package {{package}}.samples.textarea;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.textfield.TextArea;

import {{package}}.Sample;

@Sample(title = "Auto height", description = """
		A text area grows with its content, between `setMinRows` and `setMaxRows` lines, \
		and scrolls after that.""")
public class TextAreaAutoHeight extends Composite<Div> {

	public TextAreaAutoHeight() {
		TextArea textArea = new TextArea();
		textArea.setLabel("Comment");
		textArea.setWidthFull();
		textArea.setMinRows(2);
		textArea.setMaxRows(6);
		textArea.setValue("Type a few lines.\nThe field grows with them.");

		getContent().add(textArea);
	}

}
