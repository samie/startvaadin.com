package {{package}}.samples.login;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.login.LoginOverlay;

import {{package}}.EventLog;
import {{package}}.Sample;

@Sample(title = "Full-page overlay", description = """
		The login overlay covers the whole page with a title and description, for an app \
		that needs a login before anything else. Any username and password work here.""")
public class LoginFullPage extends Composite<Div> {

	private final EventLog events = new EventLog();

	public LoginFullPage() {
		Button button = new Button("Open login");
		LoginOverlay login = new LoginOverlay();
		login.setTitle("Widget Sink");
		login.setDescription("Every Vaadin component in one app");
		login.addLoginListener((event) -> {
			login.close();
			this.events.add("Signed in as " + event.getUsername());
		});
		button.addClickListener((event) -> login.setOpened(true));

		getContent().add(button, this.events);
	}

}
