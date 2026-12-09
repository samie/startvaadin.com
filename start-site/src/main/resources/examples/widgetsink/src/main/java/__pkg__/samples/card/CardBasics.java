package {{package}}.samples.card;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.card.Card;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.icon.VaadinIcon;

import {{package}}.Sample;

@Sample(title = "Basics", description = """
		A card groups content about one thing: a title and subtitle, a prefix and suffix in \
		the header, and any content below.""")
public class CardBasics extends Composite<Div> {

	public CardBasics() {
		Card card = new Card();
		card.setTitle("Quarterly report");
		card.setSubtitle("Updated today");
		card.setHeaderPrefix(VaadinIcon.FILE_TEXT_O.create());
		Badge status = new Badge("Draft");
		status.addThemeVariants(BadgeVariant.WARNING);
		card.setHeaderSuffix(status);
		card.add(new Paragraph("Revenue grew 12 % over the last quarter, mostly from new customers in Europe."));
		card.setMaxWidth("24rem");

		getContent().add(card);
	}

}
