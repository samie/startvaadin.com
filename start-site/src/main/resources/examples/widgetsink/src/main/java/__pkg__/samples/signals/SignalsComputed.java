package {{package}}.samples.signals;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.signals.Signal;
import com.vaadin.flow.signals.local.ValueSignal;

import {{package}}.Sample;

@Sample(title = "Computed state", description = """
		A computed signal derives a value from other signals and updates when they change. \
		Here the total follows the quantity, and the button is enabled only while it is \
		within the budget.""")
public class SignalsComputed extends Composite<Div> {

	private static final int PRICE = 12;

	public SignalsComputed() {
		HorizontalLayout row = new HorizontalLayout();
		ValueSignal<Integer> quantity = new ValueSignal<>(1);
		Signal<Integer> total = Signal.computed(() -> quantity.get() == null ? 0 : quantity.get() * PRICE);

		IntegerField amount = new IntegerField("Quantity");
		amount.setStepButtonsVisible(true);
		amount.setMin(0);
		amount.bindValue(quantity, quantity::set);

		Span sum = new Span();
		sum.bindText(total.map((value) -> "Total €" + value));

		Button buy = new Button("Buy");
		buy.addThemeVariants(ButtonVariant.PRIMARY);
		buy.bindEnabled(total.map((value) -> value > 0 && value <= 100));

		row.setAlignItems(FlexComponent.Alignment.BASELINE);
		row.setWrap(true);
		row.add(amount, sum, buy);

		getContent().add(row);
	}

}
