package {{package}}.samples.icon;

import java.util.Arrays;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;

import {{package}}.Sample;
import {{package}}.samples.button.ButtonIcons;

@Sample(title = "Vaadin icons", description = """
		`VaadinIcon` has over 600 icons, and `create()` makes a component of one. Filter \
		them by name to find the one you need.""", related = ButtonIcons.class)
public class IconVaadinIcons extends Composite<Div> {

	public IconVaadinIcons() {
		Div icons = new Div();
		icons.addClassName("icon-grid");
		TextField filter = new TextField();
		filter.setPlaceholder("Filter icons, e.g. arrow");
		filter.setAriaLabel("Filter icons");
		filter.setValueChangeMode(ValueChangeMode.LAZY);
		filter.addValueChangeListener((event) -> show(icons, event.getValue()));
		show(icons, "user");
		filter.setValue("user");
		getContent().add(filter, icons);
	}

	private void show(Div icons, String filter) {
		icons.removeAll();
		Arrays.stream(VaadinIcon.values())
			.filter((icon) -> icon.name().contains(filter.toUpperCase().replace(' ', '_')))
			.limit(60)
			.forEach((icon) -> {
				Icon shown = icon.create();
				shown.setTooltipText(icon.name());
				icons.add(new Div(shown, new Span(icon.name())));
			});
	}

}
