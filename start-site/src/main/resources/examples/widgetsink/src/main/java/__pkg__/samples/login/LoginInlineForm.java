package {{package}}.samples.login;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.login.LoginForm;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.passwordfield.PasswordFieldReveal;

@Sample(title = "Inline form", description = """
		The login form has the username and password fields, the button and the error \
		message in one component. Here any password but "secret" fails; a real app hands \
		the form to Spring Security.""", related = PasswordFieldReveal.class)
public class LoginInlineForm extends Composite<Div> {

	private final EventLog events = new EventLog();

	public LoginInlineForm() {
		LoginForm loginForm = new LoginForm();
		loginForm.setForgotPasswordButtonVisible(false);
		loginForm.addLoginListener((event) -> {
			if ("secret".equals(event.getPassword())) {
				this.events.add("Welcome, " + event.getUsername());
			}
			else {
				loginForm.setError(true);
				loginForm.setEnabled(true);
			}
		});

		getContent().add(loginForm, this.events);
	}

}
