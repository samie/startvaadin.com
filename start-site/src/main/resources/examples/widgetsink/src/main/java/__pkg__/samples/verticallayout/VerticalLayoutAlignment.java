package {{package}}.samples.verticallayout;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;

import {{package}}.Sample;

@Sample(title = "Alignment", description = """
		In a column, align items places components horizontally: at the start, centred, \
		at the end, or stretched to full width.""")
public class VerticalLayoutAlignment extends Composite<Div> {

	public VerticalLayoutAlignment() {
		VerticalLayout layout = new VerticalLayout();
		VerticalLayout column = new VerticalLayout(new Button("Short"), new Button("A longer button"),
				new Button("Medium one"));
		column.addClassName("layout-demo");

		Select<FlexComponent.Alignment> align = new Select<>();
		align.setLabel("Align items");
		align.setItems(FlexComponent.Alignment.START, FlexComponent.Alignment.CENTER, FlexComponent.Alignment.END,
				FlexComponent.Alignment.STRETCH);
		align.addValueChangeListener((event) -> column.setAlignItems(event.getValue()));
		align.setValue(FlexComponent.Alignment.CENTER);

		layout.setPadding(false);
		layout.add(align, column);

		getContent().add(layout);
	}

}
