package {{package}}.samples.notification;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import {{package}}.Sample;

@Sample(title = "Rich content", description = """
		A notification can hold components, such as an Undo button. A duration of 0 keeps \
		it open until the user closes it.""")
public class NotificationRichContent extends Composite<Div> {

	public NotificationRichContent() {
		Button button = new Button("Archive message", VaadinIcon.ARCHIVE.create());
		button.addClickListener((event) -> {
			Notification notification = new Notification();
			notification.setDuration(0);
			Button undo = new Button("Undo", (click) -> {
				notification.close();
				Notification.show("Message restored");
			});
			undo.addThemeVariants(ButtonVariant.PRIMARY);
			Button close = new Button(VaadinIcon.CLOSE_SMALL.create(), (click) -> notification.close());
			close.addThemeVariants(ButtonVariant.TERTIARY);
			close.setAriaLabel("Close");
			HorizontalLayout content = new HorizontalLayout(new Span("Message archived"), undo, close);
			content.setAlignItems(FlexComponent.Alignment.CENTER);
			notification.add(content);
			notification.open();
		});

		getContent().add(button);
	}

}
