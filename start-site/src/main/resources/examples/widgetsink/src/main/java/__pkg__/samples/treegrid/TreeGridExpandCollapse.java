package {{package}}.samples.treegrid;

import java.nio.file.Path;
import java.util.List;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.treegrid.TreeGrid;

import {{package}}.Sample;

@Sample(title = "Expand and collapse", description = """
		`expandRecursively` and `collapseRecursively` open or close a whole branch from \
		code. Here the tree is a folder structure.""")
public class TreeGridExpandCollapse extends Composite<Div> {

	public TreeGridExpandCollapse() {
		VerticalLayout layout = new VerticalLayout();
		List<Path> roots = List.of(Path.of("src"), Path.of("pom.xml"));
		TreeGrid<Path> files = new TreeGrid<>();
		files.addHierarchyColumn((path) -> path.getFileName().toString()).setHeader("Name");
		files.setItems(roots, (path) -> switch (path.toString()) {
			case "src" -> List.of(path.resolve("main"), path.resolve("test"));
			case "src/main" -> List.of(path.resolve("java"), path.resolve("resources"));
			case "src/test" -> List.of(path.resolve("java"));
			default -> List.of();
		});

		Button expand = new Button("Expand all", (event) -> files.expandRecursively(roots, 5));
		Button collapse = new Button("Collapse all", (event) -> files.collapseRecursively(roots, 5));

		layout.setPadding(false);
		layout.add(new HorizontalLayout(expand, collapse), files);

		getContent().add(layout);
	}

}
