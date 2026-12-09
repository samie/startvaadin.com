package {{package}}.samples.contextmenu;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.contextmenu.GridContextMenu;
import com.vaadin.flow.component.html.Div;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;
import {{package}}.samples.grid.GridSelection;

@Sample(title = "On grid rows", description = """
		`grid.addContextMenu()` knows which row was clicked, so each command acts on that \
		person. Right-click a row.""", related = GridSelection.class)
public class ContextMenuGridRows extends Composite<Div> {

	private final EventLog events = new EventLog();

	public ContextMenuGridRows() {
		Grid<Person> grid = new Grid<>();
		grid.addColumn(Person::name).setHeader("Name");
		grid.addColumn(Person::email).setHeader("Email");
		grid.setItems(DemoData.people());

		GridContextMenu<Person> menu = grid.addContextMenu();
		menu.addItem("Email", (event) -> event.getItem()
			.ifPresent((person) -> this.events.add("Writing to " + person.email())));
		menu.addItem("Remove", (event) -> event.getItem()
			.ifPresent((person) -> this.events.add(person.name() + " removed")));

		getContent().add(grid, this.events);
	}

}
