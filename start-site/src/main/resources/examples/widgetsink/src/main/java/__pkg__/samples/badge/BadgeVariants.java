package {{package}}.samples.badge;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import {{package}}.Sample;
import {{package}}.samples.grid.GridRenderers;

@Sample(title = "Variants", description = """
		A badge labels a status or a category. Success, warning and error say how things \
		stand, **filled** makes a badge louder, and the `aura-accent-*` class names give it \
		any of the theme's colours.""", related = GridRenderers.class)
public class BadgeVariants extends Composite<Div> {

	public BadgeVariants() {
		HorizontalLayout row = new HorizontalLayout();
		row.setWrap(true);
		row.add(new Badge("Default"), badge("Success", BadgeVariant.SUCCESS), badge("Warning", BadgeVariant.WARNING),
				badge("Error", BadgeVariant.ERROR), badge("Contrast", BadgeVariant.CONTRAST),
				badge("Filled", BadgeVariant.FILLED), accent("Purple", "aura-accent-purple"),
				accent("Orange", "aura-accent-orange"));

		getContent().add(row);
	}

	private Badge badge(String text, BadgeVariant variant) {
		Badge badge = new Badge(text);
		badge.addThemeVariants(variant);
		return badge;
	}

	private Badge accent(String text, String className) {
		Badge badge = new Badge(text);
		badge.addClassName(className);
		return badge;
	}

}
