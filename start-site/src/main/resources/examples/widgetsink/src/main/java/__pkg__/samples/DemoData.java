package {{package}}.samples;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.stream.IntStream;

/** The same made-up people for every sample that shows data. */
public final class DemoData {

	private static final String[] FIRST = { "Ada", "Alan", "Grace", "Linus", "Margaret", "Tim", "Barbara", "Dennis",
			"Frances", "Ken" };

	private static final String[] LAST = { "Lovelace", "Turing", "Hopper", "Torvalds", "Hamilton", "Berners-Lee",
			"Liskov", "Ritchie", "Allen", "Thompson" };

	private static final String[] COUNTRIES = { "Finland", "Germany", "United States", "Japan", "Brazil", "India" };

	private static final List<Person> PEOPLE = IntStream.range(0, 100).mapToObj(DemoData::person).toList();

	private DemoData() {
	}

	public static List<Person> people() {
		return PEOPLE;
	}

	public static List<String> countries() {
		return List.of(COUNTRIES);
	}

	/** The person at any index, so lazy samples can page through as many as they like. */
	public static Person person(int index) {
		String first = FIRST[index % FIRST.length];
		String last = LAST[(index / FIRST.length + index) % LAST.length];
		String email = (first + "." + last).toLowerCase(Locale.ROOT).replace("-", "") + index + "@example.com";
		return new Person(first + " " + last, email, COUNTRIES[index % COUNTRIES.length],
				LocalDate.of(1950 + index % 50, 1 + index % 12, 1 + index % 28), index % 3 != 0);
	}

}
