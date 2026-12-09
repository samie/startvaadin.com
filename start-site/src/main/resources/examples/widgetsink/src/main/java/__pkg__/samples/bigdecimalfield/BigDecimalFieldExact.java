package {{package}}.samples.bigdecimalfield;

import java.math.BigDecimal;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.BigDecimalField;

import {{package}}.Sample;
import {{package}}.samples.numberfield.NumberFieldUnits;

@Sample(title = "Exact decimals", description = """
		A `BigDecimal` keeps every digit the user typed, with no floating-point rounding, \
		which money and measurements need.""", related = NumberFieldUnits.class)
public class BigDecimalFieldExact extends Composite<Div> {

	public BigDecimalFieldExact() {
		VerticalLayout layout = new VerticalLayout();
		Span total = new Span();
		BigDecimalField amount = new BigDecimalField("Amount");
		amount.setPrefixComponent(new Span("€"));
		amount.addValueChangeListener((event) -> total.setText(event.getValue() == null ? ""
				: "Three times that is exactly " + event.getValue().multiply(BigDecimal.valueOf(3))));
		amount.setValue(new BigDecimal("0.10"));

		layout.setPadding(false);
		layout.add(amount, total);

		getContent().add(layout);
	}

}
