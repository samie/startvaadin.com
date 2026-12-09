package {{package}}.samples.numberfield;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextFieldVariant;

import {{package}}.Sample;
import {{package}}.samples.textfield.TextFieldPrefixSuffix;

@Sample(title = "Units", description = """
		A prefix or suffix names the unit, and right alignment lines up the digits of \
		numbers in a form.""", related = TextFieldPrefixSuffix.class)
public class NumberFieldUnits extends Composite<Div> {

	public NumberFieldUnits() {
		HorizontalLayout row = new HorizontalLayout();
		NumberField weight = new NumberField("Weight");
		weight.setSuffixComponent(new Span("kg"));
		weight.addThemeVariants(TextFieldVariant.ALIGN_RIGHT);
		weight.setValue(72.5);

		NumberField price = new NumberField("Price");
		price.setPrefixComponent(new Span("€"));
		price.addThemeVariants(TextFieldVariant.ALIGN_RIGHT);
		price.setValue(19.9);

		row.setWrap(true);
		row.add(weight, price);

		getContent().add(row);
	}

}
