package {{package}}.samples.numberfield;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.NumberField;

import {{package}}.Sample;

@Sample(title = "Step and limits", description = """
		Min, max and step constrain the value. The step buttons and the arrow keys move \
		it by one step.""")
public class NumberFieldStep extends Composite<Div> {

	public NumberFieldStep() {
		HorizontalLayout row = new HorizontalLayout();
		NumberField rating = new NumberField("Rating");
		rating.setMin(0);
		rating.setMax(5);
		rating.setStep(0.5);
		rating.setStepButtonsVisible(true);
		rating.setValue(3.5);
		rating.setHelperText("0 to 5, in halves");

		row.setWrap(true);
		row.add(rating);

		getContent().add(row);
	}

}
