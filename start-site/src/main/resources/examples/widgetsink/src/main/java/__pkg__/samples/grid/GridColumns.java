package {{package}}.samples.grid;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;

@Sample(title = "Columns", description = """
		Drag a header to reorder the columns and drag its edge to resize. The frozen Name \
		column stays put while the others scroll sideways. Row stripes and column borders \
		are theme variants.""")
public class GridColumns extends Composite<Div> {

	public GridColumns() {
		Grid<Person> grid = new Grid<>();
		grid.addColumn(Person::name).setHeader("Name").setFrozen(true).setAutoWidth(true);
		grid.addColumn(Person::email).setHeader("Email").setWidth("18rem");
		grid.addColumn(Person::country).setHeader("Country").setWidth("12rem");
		grid.addColumn(Person::birthday).setHeader("Birthday").setWidth("12rem");
		grid.getColumns().forEach((column) -> column.setResizable(true));
		grid.setColumnReorderingAllowed(true);
		grid.addThemeVariants(GridVariant.ROW_STRIPES, GridVariant.COLUMN_BORDERS);
		grid.setItems(DemoData.people());

		getContent().add(grid);
	}

}
