package {{package}}.samples.menubar;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.menubar.MenuBarVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.button.ButtonIcons;

@Sample(title = "Icons and variants", description = """
		Menu items take icons, and an icon-only item needs an `aria-label`. The same \
		variants as Button apply: here a **primary** bar and a **tertiary** toolbar.""",
		related = ButtonIcons.class)
public class MenuBarIcons extends Composite<Div> {

	private final EventLog events = new EventLog();

	public MenuBarIcons() {
		VerticalLayout layout = new VerticalLayout();
		MenuBar actions = new MenuBar();
		actions.addThemeVariants(MenuBarVariant.PRIMARY);
		actions.addItem("Save", (event) -> this.events.add("Saved"));
		MenuItem more = actions.addItem(VaadinIcon.CHEVRON_DOWN.create());
		more.setAriaLabel("More save options");
		more.getSubMenu().addItem("Save as draft", (event) -> this.events.add("Saved as draft"));
		more.getSubMenu().addItem("Save and close", (event) -> this.events.add("Saved and closed"));

		MenuBar toolbar = new MenuBar();
		toolbar.addThemeVariants(MenuBarVariant.TERTIARY);
		for (VaadinIcon icon : new VaadinIcon[] { VaadinIcon.BOLD, VaadinIcon.ITALIC, VaadinIcon.UNDERLINE }) {
			MenuItem item = toolbar.addItem(icon.create(), (event) -> this.events.add(icon.name()));
			item.setAriaLabel(icon.name().toLowerCase());
		}

		layout.setPadding(false);
		layout.add(actions, toolbar);

		getContent().add(layout, this.events);
	}

}
