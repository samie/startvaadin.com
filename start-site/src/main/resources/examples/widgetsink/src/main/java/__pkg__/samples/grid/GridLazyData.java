package {{package}}.samples.grid;

import java.util.stream.IntStream;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;

@Sample(title = "Lazy data", description = """
		A fetch callback loads only the rows on screen, a page at a time, so the grid \
		scrolls through a million rows as smoothly as through ten. In a real app the \
		callback passes `query.getOffset()` and `query.getLimit()` to the database.""",
		related = GridSortingFiltering.class)
public class GridLazyData extends Composite<Div> {

	private static final int ROWS = 1_000_000;

	public GridLazyData() {
		Grid<Person> grid = new Grid<>();
		grid.addColumn(Person::name).setHeader("Name");
		grid.addColumn(Person::email).setHeader("Email");
		grid.setItems((query) -> IntStream.range(query.getOffset(), Math.min(ROWS, query.getOffset() + query.getLimit()))
			.mapToObj(DemoData::person), (query) -> ROWS);

		getContent().add(grid);
	}

}
