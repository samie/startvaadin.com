package {{package}}.samples.slider;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.slider.IntegerRangeSlider;

import {{package}}.Sample;

@Sample(title = "Range", description = """
		A range slider has two handles for a start and an end value, for example a price \
		filter.""")
public class SliderRange extends Composite<Div> {

	public SliderRange() {
		VerticalLayout layout = new VerticalLayout();
		Span range = new Span();
		IntegerRangeSlider price = new IntegerRangeSlider("Price", 0, 500);
		price.setStep(10);
		price.setMinMaxVisible(true);
		price.setValueAlwaysVisible(true);
		price.setWidth("20rem");
		price.addValueChangeListener((event) -> range.setText("Between €" + event.getValue().start() + " and €"
				+ event.getValue().end()));

		layout.setPadding(false);
		layout.add(price, range);

		getContent().add(layout);
	}

}
