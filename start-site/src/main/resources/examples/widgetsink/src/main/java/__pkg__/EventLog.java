package {{package}};

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.ListItem;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.html.UnorderedList;

/**
 * The last few things a sample's listeners heard, newest first. Samples use it instead
 * of notifications, so the events stay on screen while you try things out. In your own
 * app, do in the listener whatever the event is for.
 */
public class EventLog extends Composite<Div> {

	private static final int SHOWN = 5;

	private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss");

	private final UnorderedList events = new UnorderedList();

	public EventLog() {
		Span title = new Span("Events");
		title.addClassName("event-log-title");
		getContent().addClassName("event-log");
		getContent().add(title, this.events);
	}

	public void add(String event) {
		Span time = new Span(LocalTime.now().format(TIME));
		time.addClassName("event-time");
		this.events.addComponentAsFirst(new ListItem(time, new Span(event)));
		if (this.events.getComponentCount() > SHOWN) {
			this.events.remove(this.events.getComponentAt(SHOWN));
		}
	}

}
