package {{package}}.samples.textfield;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;

import {{package}}.Sample;

@Sample(title = "Validation", description = """
		The field checks its own constraints: required, minimum and maximum length, and a \
		pattern. It shows the matching error message from `TextFieldI18n` when the user \
		leaves the field. Type something, then clear it, to see them.""")
public class TextFieldValidation extends Composite<Div> {

	public TextFieldValidation() {
		HorizontalLayout row = new HorizontalLayout();
		TextField name = new TextField("Name");
		name.setRequiredIndicatorVisible(true);
		name.setMinLength(2);
		name.setI18n(new TextField.TextFieldI18n().setRequiredErrorMessage("Enter your name")
			.setMinLengthErrorMessage("At least 2 characters"));

		TextField postalCode = new TextField("Postal code");
		postalCode.setPattern("\\d{5}");
		postalCode.setAllowedCharPattern("\\d");
		postalCode.setMaxLength(5);
		postalCode.setHelperText("Five digits");
		postalCode.setI18n(new TextField.TextFieldI18n().setPatternErrorMessage("Use five digits"));

		row.setWrap(true);
		row.add(name, postalCode);

		getContent().add(row);
	}

}
