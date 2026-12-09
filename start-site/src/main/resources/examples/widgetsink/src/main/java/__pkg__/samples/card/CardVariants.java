package {{package}}.samples.card;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.card.Card;
import com.vaadin.flow.component.card.CardVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;

import {{package}}.Sample;

@Sample(title = "Variants", description = """
		**Outlined** draws a border, **elevated** a shadow, and **horizontal** puts the \
		media beside the content instead of above it.""")
public class CardVariants extends Composite<Div> {

	public CardVariants() {
		getContent().addClassName("card-grid");
		getContent().add(card("Outlined", CardVariant.OUTLINED), card("Elevated", CardVariant.ELEVATED),
				card("Horizontal", CardVariant.HORIZONTAL));
	}

	private Card card(String title, CardVariant variant) {
		Card card = new Card();
		card.setTitle(title);
		card.setSubtitle("CardVariant." + variant.name());
		card.setMedia(VaadinIcon.PICTURE.create());
		card.addThemeVariants(variant);
		return card;
	}

}
