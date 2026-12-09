package {{package}}.samples.tooltip;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.shared.Tooltip;

import {{package}}.Sample;

@Sample(title = "Positions", description = """
		`getTooltip()` gives the component's tooltip for further settings, such as its \
		position next to the target.""")
public class TooltipPositions extends Composite<Div> {

	public TooltipPositions() {
		HorizontalLayout row = new HorizontalLayout();
		row.setWrap(true);
		for (Tooltip.TooltipPosition position : new Tooltip.TooltipPosition[] { Tooltip.TooltipPosition.TOP,
				Tooltip.TooltipPosition.BOTTOM, Tooltip.TooltipPosition.START, Tooltip.TooltipPosition.END }) {
			Button button = new Button(position.name());
			button.setTooltipText("Tooltip at " + position.name().toLowerCase());
			button.getTooltip().setPosition(position);
			row.add(button);
		}

		getContent().add(row);
	}

}
