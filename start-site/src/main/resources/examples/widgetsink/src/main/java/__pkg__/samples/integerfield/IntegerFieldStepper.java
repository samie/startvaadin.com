package {{package}}.samples.integerfield;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextFieldVariant;

import {{package}}.Sample;
import {{package}}.samples.numberfield.NumberFieldStep;

@Sample(title = "Stepper", description = """
		An integer field accepts whole numbers only. With centred text and step buttons it \
		works as a quantity stepper.""", related = NumberFieldStep.class)
public class IntegerFieldStepper extends Composite<Div> {

	public IntegerFieldStepper() {
		IntegerField integerField = new IntegerField();
		integerField.setLabel("Quantity");
		integerField.setMin(1);
		integerField.setMax(10);
		integerField.setValue(2);
		integerField.setStepButtonsVisible(true);
		integerField.addThemeVariants(TextFieldVariant.ALIGN_CENTER);
		integerField.setHelperText("1 to 10");

		getContent().add(integerField);
	}

}
