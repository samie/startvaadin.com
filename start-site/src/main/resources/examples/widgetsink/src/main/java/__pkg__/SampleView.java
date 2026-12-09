package {{package}};

import java.util.List;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.breadcrumbs.Breadcrumbs;
import com.vaadin.flow.component.breadcrumbs.BreadcrumbsItem;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Switch;
import com.vaadin.flow.component.html.Aside;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.ListItem;
import com.vaadin.flow.component.html.Section;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.html.UnorderedList;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.component.tabs.TabSheet;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.NotFoundException;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.VaadinService;

/**
 * One sample: the live example and its source, as tabs or side by side, with links to
 * related samples, the component's other samples, its documentation and its API.
 */
@Route(value = "components/:topic/:sample", layout = WidgetSinkLayout.class)
public class SampleView extends VerticalLayout implements BeforeEnterObserver, HasDynamicTitle {

	private final Switch sideBySide = new Switch("Side by side");

	private final Div main = new Div();

	private Component example;

	private SourceView source;

	private String title = "";


	public SampleView() {
		this.sideBySide.addValueChangeListener((event) -> showExampleAndSource());
		this.main.addClassName("sample-main");
		addClassName("page");
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		Catalog.Entry entry = Catalog
			.find(event.getRouteParameters().get("topic").orElse(""), event.getRouteParameters().get("sample").orElse(""))
			.orElse(null);
		if (entry == null) {
			event.rerouteToError(NotFoundException.class);
			return;
		}
		this.title = entry.title() + " – " + entry.topic().title();
		this.example = VaadinService.getCurrent().getInstantiator().createComponent(entry.type());
		this.source = new SourceView(entry.type());
		showExampleAndSource();

		Div layout = new Div(this.main, aside(entry));
		layout.addClassName("sample-layout");
		removeAll();
		add(breadcrumbs(entry), header(entry), TopicView.facts(entry.topic()), new Markdown(entry.info().description()),
				layout);
	}

	private void showExampleAndSource() {
		Div stage = new Div(this.example);
		stage.addClassName("sample-stage");
		this.main.removeAll();
		if (this.sideBySide.getValue()) {
			SplitLayout split = new SplitLayout(stage, this.source);
			split.setSplitterPosition(50);
			this.main.add(split);
		}
		else {
			TabSheet tabs = new TabSheet();
			tabs.add("Example", stage);
			tabs.add("Source", this.source);
			this.main.add(tabs);
		}
	}

	private Breadcrumbs breadcrumbs(Catalog.Entry entry) {
		Breadcrumbs trail = new Breadcrumbs(Breadcrumbs.Mode.MANUAL);
		trail.add(new BreadcrumbsItem("Home", HomeView.class), new BreadcrumbsItem(entry.topic().category().title()),
				new BreadcrumbsItem(entry.topic().title(), TopicView.class, entry.topic().route()),
				new BreadcrumbsItem(entry.title()));
		return trail;
	}

	private Div header(Catalog.Entry entry) {
		Div pager = new Div(pageButton("Previous sample", VaadinIcon.ARROW_LEFT, Catalog.previous(entry)),
				pageButton("Next sample", VaadinIcon.ARROW_RIGHT, Catalog.next(entry)));
		pager.addClassName("pager");
		Div tools = new Div(this.sideBySide, pager);
		tools.addClassName("sample-tools");
		H1 title = new H1(entry.topic().category().tile(), new Span(entry.topic().title() + ": " + entry.title()));
		title.addClassName("title-with-tile");
		Div header = new Div(title, tools);
		header.addClassName("view-header");
		return header;
	}

	private Button pageButton(String label, VaadinIcon icon, Catalog.Entry target) {
		Button button = new Button(icon.create(),
				(event) -> getUI().ifPresent((ui) -> ui.navigate(SampleView.class, target.route())));
		button.addThemeVariants(ButtonVariant.TERTIARY);
		button.setAriaLabel(label);
		button.setTooltipText(label + ": " + target.topic().title() + ", " + target.title());
		return button;
	}

	private Aside aside(Catalog.Entry entry) {
		Aside aside = new Aside();
		aside.addClassName("sample-aside");
		List<Catalog.Entry> related = Catalog.related(entry);
		if (!related.isEmpty()) {
			aside.add(section("Related samples", related, true));
		}
		List<Catalog.Entry> more = Catalog.samples(entry.topic()).stream().filter((other) -> other != entry).toList();
		aside.add(section("More " + entry.topic().title() + " samples", more, false));
		aside.add(new Section(new H2("Read more"), TopicView.links(entry.topic())));
		return aside;
	}

	private Section section(String heading, List<Catalog.Entry> entries, boolean withTopic) {
		UnorderedList list = new UnorderedList();
		entries.forEach((other) -> list.add(new ListItem(new RouterLink(
				withTopic ? other.topic().title() + ": " + other.title() : other.title(), SampleView.class,
				other.route()))));
		return new Section(new H2(heading), list);
	}

	@Override
	public String getPageTitle() {
		return this.title + " – Widget Sink";
	}

}
