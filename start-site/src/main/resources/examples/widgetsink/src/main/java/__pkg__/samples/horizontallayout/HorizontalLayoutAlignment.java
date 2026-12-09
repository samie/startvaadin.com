package {{package}}.samples.horizontallayout;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextArea;

import {{package}}.Sample;
import {{package}}.samples.verticallayout.VerticalLayoutAlignment;

@Sample(title = "Alignment", description = """
		A horizontal layout lines components up in a row. Justify content spreads them \
		along the row and align items places them across it. Pick the values to try them.""",
		related = VerticalLayoutAlignment.class)
public class HorizontalLayoutAlignment extends Composite<Div> {

	public HorizontalLayoutAlignment() {
		VerticalLayout layout = new VerticalLayout();
		TextArea tall = new TextArea("Tall");
		HorizontalLayout row = new HorizontalLayout(new Button("One"), tall, new Button("Three"));
		row.setWidthFull();
		row.addClassName("layout-demo");

		Select<FlexComponent.JustifyContentMode> justify = new Select<>();
		justify.setLabel("Justify content");
		justify.setItems(FlexComponent.JustifyContentMode.values());
		justify.addValueChangeListener((event) -> row.setJustifyContentMode(event.getValue()));
		justify.setValue(FlexComponent.JustifyContentMode.START);

		Select<FlexComponent.Alignment> align = new Select<>();
		align.setLabel("Align items");
		align.setItems(FlexComponent.Alignment.START, FlexComponent.Alignment.CENTER, FlexComponent.Alignment.END,
				FlexComponent.Alignment.STRETCH, FlexComponent.Alignment.BASELINE);
		align.addValueChangeListener((event) -> row.setAlignItems(event.getValue()));
		align.setValue(FlexComponent.Alignment.BASELINE);

		HorizontalLayout controls = new HorizontalLayout(justify, align);
		controls.setWrap(true);
		layout.setPadding(false);
		layout.add(controls, row);

		getContent().add(layout);
	}

}
