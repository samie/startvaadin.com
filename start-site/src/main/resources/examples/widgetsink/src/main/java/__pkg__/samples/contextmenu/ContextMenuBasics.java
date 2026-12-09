package {{package}}.samples.contextmenu;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.html.Div;

import {{package}}.EventLog;
import {{package}}.Sample;

@Sample(title = "Basics", description = """
		A context menu opens on right-click, or long-press on a touch screen, over its \
		target. Items can have submenus, as in Menu Bar.""")
public class ContextMenuBasics extends Composite<Div> {

	private final EventLog events = new EventLog();

	public ContextMenuBasics() {
		Div target = new Div("Right-click here");
		target.addClassName("drop-zone");

		ContextMenu menu = new ContextMenu(target);
		menu.addItem("Copy", (event) -> this.events.add("Copied"));
		menu.addItem("Paste", (event) -> this.events.add("Pasted"));
		menu.addSeparator();
		menu.addItem("Share").getSubMenu().addItem("By email", (event) -> this.events.add("Sharing by email"));
		getContent().add(target, this.events);
	}

}
