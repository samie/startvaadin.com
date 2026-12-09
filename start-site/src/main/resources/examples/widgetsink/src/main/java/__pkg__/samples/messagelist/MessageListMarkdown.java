package {{package}}.samples.messagelist;

import java.time.Instant;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.messages.MessageList;
import com.vaadin.flow.component.messages.MessageListItem;

import {{package}}.Sample;

@Sample(title = "Markdown messages", description = """
		With `setMarkdown(true)` messages render Markdown, which suits answers from an AI \
		assistant with lists and code.""")
public class MessageListMarkdown extends Composite<Div> {

	public MessageListMarkdown() {
		MessageList messageList = new MessageList();
		messageList.setMarkdown(true);
		MessageListItem question = new MessageListItem("How do I show a notification?", Instant.now(), "You");
		MessageListItem answer = new MessageListItem("""
				Call the static helper:

				```java
				Notification.show("Saved");
				```

				For **variants**, keep the returned notification and call `addThemeVariants`.""", Instant.now(),
				"Assistant");
		answer.setUserColorIndex(4);
		messageList.setItems(question, answer);

		getContent().add(messageList);
	}

}
