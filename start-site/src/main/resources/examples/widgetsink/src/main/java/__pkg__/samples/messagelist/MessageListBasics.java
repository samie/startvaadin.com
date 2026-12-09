package {{package}}.samples.messagelist;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.messages.MessageList;
import com.vaadin.flow.component.messages.MessageListItem;

import {{package}}.Sample;
import {{package}}.samples.messageinput.MessageInputChat;

@Sample(title = "Basics", description = """
		A message list shows a conversation: each message with its author, avatar colour \
		and time.""", related = MessageInputChat.class)
public class MessageListBasics extends Composite<Div> {

	public MessageListBasics() {
		MessageList messageList = new MessageList();
		Instant now = Instant.now();
		messageList.setItems(message("Is the release on track?", now.minus(20, ChronoUnit.MINUTES), "Ada Lovelace", 1),
				message("Yes, the last bug is fixed.", now.minus(12, ChronoUnit.MINUTES), "Alan Turing", 3),
				message("Great, ship it!", now.minus(3, ChronoUnit.MINUTES), "Ada Lovelace", 1));

		getContent().add(messageList);
	}

	private MessageListItem message(String text, Instant time, String user, int color) {
		MessageListItem item = new MessageListItem(text, time, user);
		item.setUserColorIndex(color);
		return item;
	}

}
