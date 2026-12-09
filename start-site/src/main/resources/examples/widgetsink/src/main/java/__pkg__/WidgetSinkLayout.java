package {{package}};

import java.util.Arrays;

import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.KeyModifier;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dependency.JavaScript;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.Platform;

/**
 * The app's frame: the light/dark setting on top, and the drawer with the logo that
 * leads home and the Vaadin version the app runs on, the sample search, and every category, component and sample as a tree.
 * The drawer toggle shows only where the drawer opens over the content (styles.css). side-nav-keys.js adds the arrow keys of a tree to it.
 */
@JavaScript("context://side-nav-keys.js")
public class WidgetSinkLayout extends AppLayout {

	public WidgetSinkLayout() {
		RouterLink brand = new RouterLink(HomeView.class);
		brand.add(VaadinIcon.CUBES.create(), new Span("Widget Sink"));
		Platform.getVaadinVersion().ifPresent((version) -> {
			Span versionLabel = new Span(version);
			versionLabel.addClassName("version");
			brand.add(versionLabel);
		});
		brand.addClassName("brand");
		Header drawerHeader = new Header(brand, search());
		drawerHeader.addClassName("drawer-header");
		Scroller menu = new Scroller(tree());
		menu.addClassName("drawer-menu");
		addToDrawer(drawerHeader, menu);

		Div tools = new Div(new ColorSchemeSelect());
		tools.addClassName("navbar-tools");
		addToNavbar(new DrawerToggle(), tools);
		setPrimarySection(Section.DRAWER);
	}

	private ComboBox<Catalog.Entry> search() {
		ComboBox<Catalog.Entry> search = new ComboBox<>();
		search.setAriaLabel("Search samples");
		search.setPlaceholder("Search samples");
		search.setPrefixComponent(VaadinIcon.SEARCH.create());
		search.setItems((entry, filter) -> entry.matches(filter), Catalog.samples());
		search.setItemLabelGenerator((entry) -> entry.topic().title() + ": " + entry.title());
		search.addFocusShortcut(Key.KEY_K, KeyModifier.CONTROL);
		search.addValueChangeListener((event) -> {
			if (event.getValue() != null) {
				search.getUI().ifPresent((ui) -> ui.navigate(SampleView.class, event.getValue().route()));
				search.clear();
			}
		});
		search.addClassName("search");
		return search;
	}

	private SideNav tree() {
		SideNav nav = new SideNav();
		nav.addItem(new SideNavItem("Home", HomeView.class, VaadinIcon.HOME.create()));
		for (Category category : Category.values()) {
			SideNavItem categoryItem = new SideNavItem(category.title());
			categoryItem.setPrefixComponent(category.icon());
			Arrays.stream(Topic.values()).filter((topic) -> topic.category() == category).forEach((topic) -> {
				SideNavItem topicItem = new SideNavItem(topic.title(), TopicView.class, topic.route());
				Catalog.samples(topic)
					.forEach((entry) -> topicItem.addItem(new SideNavItem(entry.title(), SampleView.class, entry.route())));
				categoryItem.addItem(topicItem);
			});
			if (!categoryItem.getItems().isEmpty()) {
				nav.addItem(categoryItem);
			}
		}
		return nav;
	}

}
