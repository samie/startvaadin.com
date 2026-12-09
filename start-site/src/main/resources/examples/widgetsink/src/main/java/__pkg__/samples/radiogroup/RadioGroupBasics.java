package {{package}}.samples.radiogroup;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;

import {{package}}.Sample;
import {{package}}.samples.select.SelectBasics;

@Sample(title = "Basics", description = """
		A radio group picks exactly one of a few options, all visible at once. For a \
		longer list, a Select takes less room.""", related = SelectBasics.class)
public class RadioGroupBasics extends Composite<Div> {

	public RadioGroupBasics() {
		HorizontalLayout row = new HorizontalLayout();
		RadioButtonGroup<String> size = new RadioButtonGroup<>("Size");
		size.setItems("Small", "Medium", "Large");
		size.setValue("Medium");

		RadioButtonGroup<String> delivery = new RadioButtonGroup<>("Delivery");
		delivery.setItems("Standard", "Express", "Pick up");
		delivery.setValue("Standard");

		row.setWrap(true);
		row.add(size, delivery);

		getContent().add(row);
	}

}
