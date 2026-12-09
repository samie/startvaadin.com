package {{package}}.samples.messageinput;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.messages.MessageInput;
import com.vaadin.flow.component.messages.MessageList;
import com.vaadin.flow.component.messages.MessageListItem;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;
import {{package}}.samples.messagelist.MessageListBasics;

@Sample(title = "Chat", description = """
		A message input sends what the user types with Enter or the Send button. Together \
		with a message list it makes a chat; here a bot repeats your message.""",
		related = MessageListBasics.class)
public class MessageInputChat extends Composite<Div> {

	public MessageInputChat() {
		VerticalLayout layout = new VerticalLayout();
		List<MessageListItem> messages = new ArrayList<>();
		MessageList list = new MessageList();
		MessageInput input = new MessageInput();
		input.addSubmitListener((event) -> {
			messages.add(new MessageListItem(event.getValue(), Instant.now(), "You"));
			MessageListItem reply = new MessageListItem("You said: " + event.getValue(), Instant.now(), "Echo bot");
			reply.setUserColorIndex(2);
			messages.add(reply);
			list.setItems(messages);
		});
		input.setWidthFull();

		layout.setPadding(false);
		layout.add(list, input);

		getContent().add(layout);
	}

}
