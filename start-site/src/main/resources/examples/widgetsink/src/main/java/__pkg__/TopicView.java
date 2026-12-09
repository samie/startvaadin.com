package {{package}};

import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.breadcrumbs.Breadcrumbs;
import com.vaadin.flow.component.breadcrumbs.BreadcrumbsItem;
import com.vaadin.flow.component.card.Card;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Code;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Section;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.NotFoundException;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

/** One component: what it is for, its samples, and where to read more. */
@Route(value = "components/:topic", layout = WidgetSinkLayout.class)
public class TopicView extends VerticalLayout implements BeforeEnterObserver, HasDynamicTitle {

	private String title = "";

	public TopicView() {
		addClassName("page");
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		Topic topic = Catalog.topic(event.getRouteParameters().get("topic").orElse("")).orElse(null);
		if (topic == null) {
			event.rerouteToError(NotFoundException.class);
			return;
		}
		this.title = topic.title();
		removeAll();

		Breadcrumbs trail = new Breadcrumbs(Breadcrumbs.Mode.MANUAL);
		trail.add(new BreadcrumbsItem("Home", HomeView.class), new BreadcrumbsItem(topic.category().title()),
				new BreadcrumbsItem(topic.title()));

		Paragraph description = new Paragraph(topic.description());
		description.addClassName("secondary");

		Div samples = new Div();
		samples.addClassName("card-grid");
		Catalog.samples(topic).forEach((entry) -> {
			Card card = new Card();
			card.setTitle(entry.title(), 3);
			card.addClassName("topic-card");
			card.setSubtitle(firstSentence(entry.info().description()));
			RouterLink link = new RouterLink(SampleView.class, entry.route());
			link.addClassName("card-link");
			link.add(card);
			samples.add(link);
		});

		H1 title = new H1(topic.category().tile(), new Span(topic.title()));
		title.addClassName("title-with-tile");
		add(trail, title, facts(topic), description, links(topic), new Section(new H2("Samples"), samples));
	}

	private static String firstSentence(String markdown) {
		String text = markdown.replace("`", "").replace("**", "").strip();
		int end = text.indexOf(". ");
		return (end < 0) ? text : text.substring(0, end + 1);
	}

	/** The Java class with its API docs, the web component's tag, and the version that introduced it. */
	static Div facts(Topic topic) {
		Class<?> type = topic.api().getFirst();
		Anchor javaClass = new Anchor(topic.apiUrl(type), new Code(type.getName()));
		javaClass.setTarget("_blank");
		Div facts = new Div(javaClass);
		Tag tag = type.getAnnotation(Tag.class);
		if (tag != null) {
			facts.add(new Code("<" + tag.value() + ">"));
		}
		topic.since().ifPresent((version) -> {
			Badge since = new Badge("Since " + version);
			since.addThemeVariants(BadgeVariant.SUCCESS);
			facts.add(since);
		});
		facts.addClassName("facts");
		return facts;
	}

	static Div links(Topic topic) {
		Div links = new Div(new Anchor(topic.docsUrl(), topic.title() + " documentation"));
		topic.api().forEach((type) -> links.add(new Anchor(topic.apiUrl(type), type.getSimpleName() + " API")));
		links.getChildren().forEach((link) -> ((Anchor) link).setTarget("_blank"));
		links.addClassName("links");
		return links;
	}

	@Override
	public String getPageTitle() {
		return this.title + " – Widget Sink";
	}

}
