package {{package}}.samples.contextmenu;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.html.Div;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.avatar.AvatarBasics;

@Sample(title = "Open on click", description = """
		`setOpenOnClick(true)` opens the menu with a normal click, a common pattern for a \
		user menu behind an avatar.""", related = AvatarBasics.class)
public class ContextMenuOpenOnClick extends Composite<Div> {

	private final EventLog events = new EventLog();

	public ContextMenuOpenOnClick() {
		Avatar avatar = new Avatar("Ada Lovelace");
		avatar.setTooltipEnabled(true);

		ContextMenu menu = new ContextMenu(avatar);
		menu.setOpenOnClick(true);
		menu.addItem("Profile", (event) -> this.events.add("Profile"));
		menu.addItem("Settings", (event) -> this.events.add("Settings"));
		menu.addSeparator();
		menu.addItem("Sign out", (event) -> this.events.add("Signed out"));
		getContent().add(avatar, this.events);
	}

}
