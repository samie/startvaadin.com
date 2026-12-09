package {{package}}.samples.verticallayout;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;

@Sample(title = "Spacing and padding", description = """
		A vertical layout stacks components in a column. Spacing is the gap between them \
		and padding the space around them; both are on by default.""")
public class VerticalLayoutSpacing extends Composite<Div> {

	public VerticalLayoutSpacing() {
		VerticalLayout layout = new VerticalLayout();
		VerticalLayout column = new VerticalLayout(box("One"), box("Two"), box("Three"));
		column.addClassName("layout-demo");

		Checkbox spacing = new Checkbox("Spacing", true);
		spacing.addValueChangeListener((event) -> column.setSpacing(event.getValue()));
		Checkbox padding = new Checkbox("Padding", true);
		padding.addValueChangeListener((event) -> column.setPadding(event.getValue()));

		layout.setPadding(false);
		layout.add(new HorizontalLayout(spacing, padding), column);

		getContent().add(layout);
	}

	private Div box(String text) {
		Div box = new Div(text);
		box.addClassName("demo-box");
		return box;
	}

}
