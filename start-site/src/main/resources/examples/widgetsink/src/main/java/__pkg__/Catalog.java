package {{package}};

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.router.RouteParameters;

/** Every sample of every {@link Topic}, in order, and the links between them. */
public final class Catalog {

	private static final List<Entry> SAMPLES = Arrays.stream(Topic.values())
		.flatMap((topic) -> topic.samples().stream().map((type) -> new Entry(topic, type)))
		.toList();

	private Catalog() {
	}

	public static List<Entry> samples() {
		return SAMPLES;
	}

	public static List<Entry> samples(Topic topic) {
		return SAMPLES.stream().filter((entry) -> entry.topic() == topic).toList();
	}

	public static Optional<Topic> topic(String id) {
		return Arrays.stream(Topic.values()).filter((topic) -> topic.id().equals(id)).findFirst();
	}

	public static Optional<Entry> find(String topicId, String sampleId) {
		return SAMPLES.stream()
			.filter((entry) -> entry.topic().id().equals(topicId) && entry.id().equals(sampleId))
			.findFirst();
	}

	public static Entry of(Class<?> type) {
		return SAMPLES.stream()
			.filter((entry) -> entry.type() == type)
			.findFirst()
			.orElseThrow(() -> new IllegalArgumentException(type.getSimpleName() + " is not listed in a Topic"));
	}

	/** The samples this one names as related, then the ones that name this one. */
	public static List<Entry> related(Entry entry) {
		Stream<Entry> named = Arrays.stream(entry.info().related()).map(Catalog::of);
		Stream<Entry> namedBy = SAMPLES.stream()
			.filter((other) -> Arrays.asList(other.info().related()).contains(entry.type()));
		return Stream.concat(named, namedBy).filter((other) -> other != entry).distinct().toList();
	}

	public static Entry next(Entry entry) {
		return SAMPLES.get((SAMPLES.indexOf(entry) + 1) % SAMPLES.size());
	}

	public static Entry previous(Entry entry) {
		return SAMPLES.get((SAMPLES.indexOf(entry) + SAMPLES.size() - 1) % SAMPLES.size());
	}

	public record Entry(Topic topic, Class<? extends Component> type) {

		public Sample info() {
			return this.type.getAnnotation(Sample.class);
		}

		public String title() {
			return info().title();
		}

		/** The sample's path segment: the class name after the topic, e.g. ButtonIcons is "icons". */
		public String id() {
			String name = this.type.getSimpleName().substring(this.topic.classPrefix().length());
			return name.replaceAll("([a-z0-9])([A-Z])", "$1-$2").toLowerCase(Locale.ROOT);
		}

		public RouteParameters route() {
			return new RouteParameters(Map.of("topic", this.topic.id(), "sample", id()));
		}

		public boolean matches(String filter) {
			String classes = this.type.getSimpleName() + " "
					+ String.join(" ", this.topic.api().stream().map(Class::getSimpleName).toList());
			String text = (this.topic.title() + " " + title() + " " + classes + " " + info().description())
				.toLowerCase(Locale.ROOT);
			return text.contains(filter.toLowerCase(Locale.ROOT));
		}

	}

}
