package {{package}}.samples.notification;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import {{package}}.Sample;

@Sample(title = "Positions", description = """
		A notification opens at the bottom start by default. Pick another of the nine \
		positions, and a duration in milliseconds.""")
public class NotificationPositions extends Composite<Div> {

	public NotificationPositions() {
		HorizontalLayout row = new HorizontalLayout();
		row.setWrap(true);
		for (Notification.Position position : Notification.Position.values()) {
			row.add(new Button(position.name(), (event) -> Notification.show(position.name(), 2000, position)));
		}

		getContent().add(row);
	}

}
