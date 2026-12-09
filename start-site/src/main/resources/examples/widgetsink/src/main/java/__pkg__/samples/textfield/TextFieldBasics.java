package {{package}}.samples.textfield;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.TextFieldVariant;

import {{package}}.Sample;

@Sample(title = "Basics", description = """
		Every field has a **label**. A placeholder hints at the format, and helper text \
		explains what the field is for. Read-only and disabled fields show a value that \
		can't be changed.""")
public class TextFieldBasics extends Composite<Div> {

	public TextFieldBasics() {
		HorizontalLayout row = new HorizontalLayout();
		TextField name = new TextField("Name");
		name.setPlaceholder("Ada Lovelace");

		TextField username = new TextField("Username");
		username.setHelperText("Shown to other users");

		TextField code = new TextField("Discount code");
		code.addThemeVariants(TextFieldVariant.ALIGN_CENTER);
		code.setValue("SUMMER");
		code.setReadOnly(true);

		TextField disabled = new TextField("Disabled");
		disabled.setEnabled(false);

		row.setWrap(true);
		row.add(name, username, code, disabled);

		getContent().add(row);
	}

}
