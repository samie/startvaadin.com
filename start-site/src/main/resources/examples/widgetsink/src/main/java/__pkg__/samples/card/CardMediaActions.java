package {{package}}.samples.card;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.card.Card;
import com.vaadin.flow.component.card.CardVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;

import {{package}}.EventLog;
import {{package}}.Sample;

@Sample(title = "Media and actions", description = """
		Media goes above the title, and buttons in the footer. The cover media variant \
		lets the media fill the top of the card.""")
public class CardMediaActions extends Composite<Div> {

	private final EventLog events = new EventLog();

	public CardMediaActions() {
		Card card = new Card();
		Div media = new Div(VaadinIcon.SUN_RISE.create());
		media.addClassNames("card-media", "aura-accent-green");
		card.setMedia(media);
		card.addThemeVariants(CardVariant.COVER_MEDIA, CardVariant.ELEVATED);
		card.setTitle("Lapland hiking trip");
		card.setSubtitle("5 days · from €890");

		Button book = new Button("Book", (event) -> this.events.add("Booked"));
		book.addThemeVariants(ButtonVariant.PRIMARY);
		card.addToFooter(book, new Button("Details"));
		card.setMaxWidth("20rem");

		getContent().add(card, this.events);
	}

}
