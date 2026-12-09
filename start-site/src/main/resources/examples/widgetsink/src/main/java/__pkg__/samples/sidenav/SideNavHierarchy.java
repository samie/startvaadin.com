package {{package}}.samples.sidenav;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;

import {{package}}.Sample;

@Sample(title = "Hierarchy and badges", description = """
		Side navigation lists an app's views, with icons, nested items and a suffix such \
		as a count badge. The drawer of this app is one. These items point nowhere.""")
public class SideNavHierarchy extends Composite<Div> {

	public SideNavHierarchy() {
		SideNav sideNav = new SideNav();
		sideNav.setLabel("Mail");
		SideNavItem inbox = new SideNavItem("Inbox", "#inbox", VaadinIcon.INBOX.create());
		Badge unread = new Badge("12");
		unread.addThemeVariants(BadgeVariant.FILLED, BadgeVariant.SMALL);
		inbox.setSuffixComponent(unread);

		SideNavItem folders = new SideNavItem("Folders");
		folders.setPrefixComponent(VaadinIcon.FOLDER.create());
		folders.addItem(new SideNavItem("Work", "#work"), new SideNavItem("Travel", "#travel"));
		folders.setExpanded(true);

		sideNav.addItem(inbox, new SideNavItem("Sent", "#sent", VaadinIcon.PAPERPLANE.create()), folders);
		sideNav.setWidth("16rem");

		getContent().add(sideNav);
	}

}
