package {{package}}.samples.slider;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.slider.IntegerSlider;

import {{package}}.Sample;
import {{package}}.samples.integerfield.IntegerFieldStepper;

@Sample(title = "Basics", description = """
		A slider picks a number from a range by dragging. Show the min and max labels, and \
		the current value while dragging.""", related = IntegerFieldStepper.class)
public class SliderBasics extends Composite<Div> {

	public SliderBasics() {
		VerticalLayout layout = new VerticalLayout();
		Span volume = new Span();
		IntegerSlider slider = new IntegerSlider("Volume", 0, 100);
		slider.setStep(5);
		slider.setMinMaxVisible(true);
		slider.addValueChangeListener((event) -> volume.setText("Volume " + event.getValue() + " %"));
		slider.setValue(40);
		slider.setWidth("20rem");

		layout.setPadding(false);
		layout.add(slider, volume);

		getContent().add(layout);
	}

}
