package {{package}}.samples.passwordfield;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.PasswordField;

import {{package}}.Sample;
import {{package}}.samples.login.LoginInlineForm;

@Sample(title = "Reveal button", description = """
		The eye button shows the password as plain text while the user checks it. Hide it \
		with `setRevealButtonVisible(false)` where that is not wanted.""", related = LoginInlineForm.class)
public class PasswordFieldReveal extends Composite<Div> {

	public PasswordFieldReveal() {
		HorizontalLayout row = new HorizontalLayout();
		PasswordField password = new PasswordField("Password");
		password.setValue("correct horse");

		PasswordField pin = new PasswordField("PIN");
		pin.setRevealButtonVisible(false);
		pin.setAllowedCharPattern("\\d");
		pin.setMaxLength(4);

		row.setWrap(true);
		row.add(password, pin);

		getContent().add(row);
	}

}
