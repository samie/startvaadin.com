package {{package}}.samples.emailfield;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.textfield.EmailField;

import {{package}}.Sample;
import {{package}}.samples.textfield.TextFieldValidation;

@Sample(title = "Validation", description = """
		An email field checks the address format itself and shows an error when the user \
		leaves it. On phones it opens the keyboard with the @ key.""", related = TextFieldValidation.class)
public class EmailFieldValidation extends Composite<Div> {

	public EmailFieldValidation() {
		EmailField emailField = new EmailField();
		emailField.setLabel("Email");
		emailField.setPrefixComponent(VaadinIcon.ENVELOPE.create());
		emailField.setClearButtonVisible(true);
		emailField.setValue("not-an-address");
		emailField.setI18n(new EmailField.EmailFieldI18n().setPatternErrorMessage("Enter a valid email address"));

		getContent().add(emailField);
	}

}
