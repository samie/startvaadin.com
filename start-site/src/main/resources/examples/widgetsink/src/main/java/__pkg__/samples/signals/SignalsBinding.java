package {{package}}.samples.signals;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.checkbox.Switch;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.signals.local.ValueSignal;

import {{package}}.Sample;
import {{package}}.samples.binder.BinderValidation;

@Sample(title = "Bind values", description = """
		A signal holds one piece of UI state, and components bind to it: a field's value, \
		a text, whether something is visible or enabled. Change the signal and every bound \
		component follows, with no listeners to write.""", related = BinderValidation.class)
public class SignalsBinding extends Composite<Div> {

	public SignalsBinding() {
		VerticalLayout layout = new VerticalLayout();
		ValueSignal<String> name = new ValueSignal<>("Ada");
		ValueSignal<Boolean> shout = new ValueSignal<>(false);

		TextField field = new TextField("Name");
		field.setValueChangeMode(ValueChangeMode.EAGER);
		field.bindValue(name, name::set);

		Switch loud = new Switch("Shout");
		loud.bindValue(shout, shout::set);

		Paragraph greeting = new Paragraph();
		greeting.bindText(() -> {
			String text = "Hello, " + name.get() + "!";
			return shout.get() ? text.toUpperCase() : text;
		});

		layout.setPadding(false);
		layout.add(field, loud, greeting);

		getContent().add(layout);
	}

}
