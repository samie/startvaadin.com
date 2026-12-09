package {{package}}.samples.combobox;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.renderer.ComponentRenderer;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;
import {{package}}.samples.grid.GridRenderers;

@Sample(title = "Item renderer", description = """
		A renderer shows rich items in the overlay: an avatar, the name and the email. The \
		field itself still shows the plain label.""", related = GridRenderers.class)
public class ComboBoxItemRenderer extends Composite<Div> {

	public ComboBoxItemRenderer() {
		ComboBox<Person> comboBox = new ComboBox<>();
		comboBox.setLabel("Reviewer");
		comboBox.setItems(DemoData.people());
		comboBox.setItemLabelGenerator(Person::name);
		comboBox.setRenderer(new ComponentRenderer<>((person) -> {
			Span email = new Span(person.email());
			email.addClassName("secondary");
			HorizontalLayout item = new HorizontalLayout(new Avatar(person.name()), new Div(new Div(person.name()), email));
			item.setAlignItems(FlexComponent.Alignment.CENTER);
			return item;
		}));
		comboBox.setWidth("20rem");

		getContent().add(comboBox);
	}

}
