package {{package}}.samples.popover;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.popover.Popover;

import {{package}}.Sample;
import {{package}}.samples.tooltip.TooltipBasics;

@Sample(title = "On hover", description = """
		A popover can also open on hover and focus, like a rich tooltip: a profile card \
		for a name.""", related = TooltipBasics.class)
public class PopoverHover extends Composite<Div> {

	public PopoverHover() {
		Button name = new Button("Grace Hopper");
		name.addThemeVariants(ButtonVariant.TERTIARY);

		Popover card = new Popover(new VerticalLayout(new Avatar("Grace Hopper"), new Span("Grace Hopper"),
				new Span("Rear admiral, computer scientist")));
		card.setTarget(name);
		card.setOpenOnClick(false);
		card.setOpenOnHover(true);
		card.setOpenOnFocus(true);

		getContent().add(new Span("Hover or focus the name: "), name, card);
	}

}
