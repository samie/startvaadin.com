package {{package}}.samples.notification;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import {{package}}.Sample;
import {{package}}.samples.badge.BadgeVariants;

@Sample(title = "Variants", description = """
		Notifications tell the user what just happened, then go away. Variants mark them \
		as information, success, warning or error.""", related = BadgeVariants.class)
public class NotificationVariants extends Composite<Div> {

	public NotificationVariants() {
		HorizontalLayout row = new HorizontalLayout();
		row.setWrap(true);
		row.add(button("Info", NotificationVariant.INFO, "3 new messages"),
				button("Success", NotificationVariant.SUCCESS, "Changes saved"),
				button("Warning", NotificationVariant.WARNING, "Your session expires in 5 minutes"),
				button("Error", NotificationVariant.ERROR, "Could not connect to the server"));

		getContent().add(row);
	}

	private Button button(String label, NotificationVariant variant, String message) {
		return new Button(label, (event) -> Notification.show(message).addThemeVariants(variant));
	}

}
