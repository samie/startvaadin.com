package {{package}}.samples.treegrid;

import java.util.List;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.treegrid.TreeGrid;

import {{package}}.Sample;
import {{package}}.samples.grid.GridColumns;

@Sample(title = "Hierarchy", description = """
		A tree grid is a Grid whose rows have children. Give it the root items and a \
		function that returns each item's children; the hierarchy column shows the toggles.""",
		related = GridColumns.class)
public class TreeGridHierarchy extends Composite<Div> {

	public record Department(String name, int people, List<Department> teams) {

		Department(String name, int people) {
			this(name, people, List.of());
		}

	}

	public TreeGridHierarchy() {
		TreeGrid<TreeGridHierarchy.Department> treeGrid = new TreeGrid<>();
		treeGrid.addHierarchyColumn(Department::name).setHeader("Department");
		treeGrid.addColumn(Department::people).setHeader("People");
		List<Department> company = List.of(
				new Department("Engineering", 42,
						List.of(new Department("Frontend", 12), new Department("Backend", 18),
								new Department("Platform", 12))),
				new Department("Sales", 20, List.of(new Department("Europe", 11), new Department("Americas", 9))),
				new Department("Support", 8));
		treeGrid.setItems(company, Department::teams);
		treeGrid.expand(company.getFirst());

		getContent().add(treeGrid);
	}

}
