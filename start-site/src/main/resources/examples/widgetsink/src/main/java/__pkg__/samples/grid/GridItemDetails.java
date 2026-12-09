package {{package}}.samples.grid;

import java.time.format.DateTimeFormatter;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.data.renderer.ComponentRenderer;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;

@Sample(title = "Item details", description = """
		Click a row to open its details below it, rendered by `setItemDetailsRenderer`. \
		Click it again to close them.""")
public class GridItemDetails extends Composite<Div> {

	public GridItemDetails() {
		Grid<Person> grid = new Grid<>();
		grid.addColumn(Person::name).setHeader("Name");
		grid.addColumn(Person::country).setHeader("Country");
		grid.setItemDetailsRenderer(new ComponentRenderer<>((person) -> new Div(
				person.name() + " lives in " + person.country() + ", writes to " + person.email()
						+ " and was born on " + person.birthday().format(DateTimeFormatter.ISO_LOCAL_DATE) + ".")));
		grid.setItems(DemoData.people());

		getContent().add(grid);
	}

}
