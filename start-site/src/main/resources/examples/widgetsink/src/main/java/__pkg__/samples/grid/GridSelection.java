package {{package}}.samples.grid;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;

@Sample(title = "Selection", description = """
		In multi-select mode each row gets a checkbox, and the header one selects all. \
		`addSelectionListener` hears every change; single-select mode works the same way \
		with one row at a time.""", related = GridItemDetails.class)
public class GridSelection extends Composite<Div> {

	public GridSelection() {
		VerticalLayout layout = new VerticalLayout();
		Span selected = new Span("Nothing selected");

		Grid<Person> grid = new Grid<>();
		grid.setSelectionMode(Grid.SelectionMode.MULTI);
		grid.addColumn(Person::name).setHeader("Name");
		grid.addColumn(Person::country).setHeader("Country");
		grid.setItems(DemoData.people());
		grid.addSelectionListener((event) -> selected.setText(event.getAllSelectedItems().size() + " selected"));

		layout.setPadding(false);
		layout.add(grid, selected);

		getContent().add(layout);
	}

}
