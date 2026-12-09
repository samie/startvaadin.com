package {{package}}.samples.grid;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.dataview.GridListDataView;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;

@Sample(title = "Sorting and filtering", description = """
		Click a column header to sort, Shift-click to sort by several columns. The filter \
		field narrows the rows as you type, through the grid's list data view.""")
public class GridSortingFiltering extends Composite<Div> {

	public GridSortingFiltering() {
		VerticalLayout layout = new VerticalLayout();
		Grid<Person> grid = new Grid<>();
		grid.addColumn(Person::name).setHeader("Name").setSortable(true);
		grid.addColumn(Person::email).setHeader("Email").setSortable(true);
		grid.addColumn(Person::country).setHeader("Country").setSortable(true);
		grid.setMultiSort(true);
		GridListDataView<Person> people = grid.setItems(DemoData.people());

		TextField filter = new TextField();
		filter.setPlaceholder("Filter by name or country");
		filter.setAriaLabel("Filter");
		filter.setPrefixComponent(VaadinIcon.SEARCH.create());
		filter.setClearButtonVisible(true);
		filter.setValueChangeMode(ValueChangeMode.EAGER);
		filter.addValueChangeListener((event) -> people.setFilter((person) -> {
			String text = event.getValue().toLowerCase();
			return person.name().toLowerCase().contains(text) || person.country().toLowerCase().contains(text);
		}));

		layout.setPadding(false);
		layout.add(filter, grid);

		getContent().add(layout);
	}

}
