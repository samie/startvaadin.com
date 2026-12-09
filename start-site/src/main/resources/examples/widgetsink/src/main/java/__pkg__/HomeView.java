package {{package}};

import java.util.Arrays;
import java.util.List;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.card.Card;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Code;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Section;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

/** Every component, as cards grouped by category or as one sortable list ({@code ?view=list}). */
@Route(value = "", layout = WidgetSinkLayout.class)
@PageTitle("Widget Sink")
public class HomeView extends VerticalLayout implements BeforeEnterObserver {

	private final Tab cards = new Tab("Cards");

	private final Tab list = new Tab("List");

	private final Tabs mode = new Tabs(this.cards, this.list);

	private final Div content = new Div();

	public HomeView() {
		this.mode.addSelectedChangeListener((event) -> {
			if (event.isFromClient()) {
				QueryParameters view = (event.getSelectedTab() == this.list) ? QueryParameters.of("view", "list")
						: QueryParameters.empty();
				getUI().ifPresent((ui) -> ui.navigate(HomeView.class, view));
			}
		});
		Div header = new Div(new H1("Widget Sink"), this.mode);
		header.addClassName("view-header");
		Paragraph intro = new Paragraph("Every free Vaadin component as live samples, each with its source, "
				+ "its API and related samples.");
		intro.addClassName("secondary");
		addClassName("page");
		this.content.setWidthFull();
		add(header, intro, this.content);
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		boolean showList = event.getLocation().getQueryParameters().getSingleParameter("view").orElse("").equals("list");
		this.mode.setSelectedTab(showList ? this.list : this.cards);
		this.content.removeAll();
		if (showList) {
			this.content.add(topicList());
		}
		else {
			Arrays.stream(Category.values()).forEach((category) -> {
				List<Topic> topics = Arrays.stream(Topic.values()).filter((topic) -> topic.category() == category).toList();
				if (!topics.isEmpty()) {
					Div grid = new Div();
					grid.addClassName("card-grid");
					topics.forEach((topic) -> grid.add(card(topic)));
					H2 heading = new H2(category.tile(), new Span(category.title()));
					heading.addClassName("category-heading");
					this.content.add(new Section(heading, grid));
				}
			});
		}
	}

	private Component card(Topic topic) {
		Card card = new Card();
		card.setTitle(topic.title(), 3);
		card.setSubtitle(topic.description());
		card.setHeaderPrefix(topic.category().tile());
		card.addClassName("topic-card");
		RouterLink link = new RouterLink(TopicView.class, topic.route());
		link.addClassName("card-link");
		link.add(card);
		return link;
	}

	private Grid<Topic> topicList() {
		Grid<Topic> grid = new Grid<>();
		grid.addComponentColumn((topic) -> new RouterLink(topic.title(), TopicView.class, topic.route()))
			.setHeader("Component")
			.setComparator(Topic::title)
			.setWidth("13rem")
			.setFlexGrow(0);
		grid.addComponentColumn((topic) -> {
			Badge category = new Badge(topic.category().title(), topic.category().icon());
			category.addClassName(topic.category().accent());
			return category;
		}).setHeader("Category").setComparator((topic) -> topic.category().title()).setAutoWidth(true);
		grid.addComponentColumn((topic) -> new Code(topic.api().getFirst().getSimpleName()))
			.setHeader("Java class")
			.setComparator((topic) -> topic.api().getFirst().getSimpleName())
			.setAutoWidth(true);
		grid.addColumn((topic) -> Catalog.samples(topic).size()).setHeader("Samples").setSortable(true).setAutoWidth(true);
		grid.setItems(Topic.values());
		grid.setAllRowsVisible(true);
		return grid;
	}

}
