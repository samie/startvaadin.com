package {{package}}.samples.tooltip;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;

import {{package}}.Sample;
import {{package}}.samples.button.ButtonIcons;

@Sample(title = "Basics", description = """
		Most components have `setTooltipText`. A tooltip shows on hover and keyboard \
		focus, so it suits extra hints, and names for icon-only buttons.""", related = ButtonIcons.class)
public class TooltipBasics extends Composite<Div> {

	public TooltipBasics() {
		HorizontalLayout row = new HorizontalLayout();
		Button print = new Button(VaadinIcon.PRINT.create());
		print.setAriaLabel("Print");
		print.setTooltipText("Print");

		TextField code = new TextField("Promo code");
		code.setTooltipText("Find the code in your welcome email");

		row.setAlignItems(FlexComponent.Alignment.BASELINE);
		row.setWrap(true);
		row.add(print, code);

		getContent().add(row);
	}

}
