package {{package}}.samples.badge;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import {{package}}.Sample;
import {{package}}.samples.tabs.TabsIcons;

@Sample(title = "Icons and numbers", description = """
		A badge can carry an icon, a number, or both. A **dot** marks something new without \
		a text. Give an icon-only badge an accessible name.""", related = TabsIcons.class)
public class BadgeIconsNumbers extends Composite<Div> {

	public BadgeIconsNumbers() {
		HorizontalLayout row = new HorizontalLayout();
		Badge verified = new Badge("Verified", VaadinIcon.CHECK.create());
		verified.addThemeVariants(BadgeVariant.SUCCESS);

		Badge messages = new Badge("Messages", 5);

		Badge count = new Badge("Unread", 12);
		count.addThemeVariants(BadgeVariant.NUMBER_ONLY, BadgeVariant.FILLED);

		Badge alert = new Badge("Alert", VaadinIcon.EXCLAMATION.create());
		alert.addThemeVariants(BadgeVariant.ICON_ONLY, BadgeVariant.ERROR);

		Badge dot = new Badge("New");
		dot.addThemeVariants(BadgeVariant.DOT);

		row.setAlignItems(FlexComponent.Alignment.CENTER);
		row.setWrap(true);
		row.add(verified, messages, count, alert, dot);

		getContent().add(row);
	}

}
