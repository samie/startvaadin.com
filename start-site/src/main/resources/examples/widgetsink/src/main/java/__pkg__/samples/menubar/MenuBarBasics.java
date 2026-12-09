package {{package}}.samples.menubar;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.contextmenu.SubMenu;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;
import {{package}}.samples.contextmenu.ContextMenuBasics;

@Sample(title = "Basics", description = """
		A menu bar groups commands into top-level items and submenus. When there is not \
		enough room, the items that don't fit move into an overflow menu.""",
		related = ContextMenuBasics.class)
public class MenuBarBasics extends Composite<Div> {

	public MenuBarBasics() {
		VerticalLayout layout = new VerticalLayout();
		Span selected = new Span("Pick a command");
		MenuBar menu = new MenuBar();

		MenuItem file = menu.addItem("File");
		SubMenu fileMenu = file.getSubMenu();
		fileMenu.addItem("New", (event) -> selected.setText("New"));
		fileMenu.addItem("Open…", (event) -> selected.setText("Open"));
		SubMenu export = fileMenu.addItem("Export").getSubMenu();
		export.addItem("PDF", (event) -> selected.setText("Export PDF"));
		export.addItem("CSV", (event) -> selected.setText("Export CSV"));

		MenuItem edit = menu.addItem("Edit");
		edit.getSubMenu().addItem("Undo", (event) -> selected.setText("Undo"));
		edit.getSubMenu().addItem("Redo", (event) -> selected.setText("Redo"));

		menu.addItem("Share", (event) -> selected.setText("Share"));
		menu.addItem("Help", (event) -> selected.setText("Help"));

		layout.setPadding(false);
		layout.add(menu, selected);

		getContent().add(layout);
	}

}
