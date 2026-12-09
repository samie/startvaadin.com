package {{package}}.samples.menubar;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.contextmenu.SubMenu;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;

@Sample(title = "Checkable items", description = """
		A checkable item toggles a setting. `setKeepOpen(true)` leaves the menu open, so \
		the user can flip several options in a row.""")
public class MenuBarCheckable extends Composite<Div> {

	public MenuBarCheckable() {
		VerticalLayout layout = new VerticalLayout();
		Span state = new Span();
		MenuBar menu = new MenuBar();
		SubMenu view = menu.addItem("View").getSubMenu();
		for (String option : new String[] { "Show toolbar", "Show status bar", "Word wrap" }) {
			MenuItem item = view.addItem(option);
			item.setCheckable(true);
			item.setKeepOpen(true);
			item.addClickListener((event) -> state.setText(option + (item.isChecked() ? " on" : " off")));
		}

		layout.setPadding(false);
		layout.add(menu, state);

		getContent().add(layout);
	}

}
