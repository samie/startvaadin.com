package {{package}}.samples.virtuallist;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.virtuallist.VirtualList;
import com.vaadin.flow.data.renderer.ComponentRenderer;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;
import {{package}}.samples.combobox.ComboBoxItemRenderer;

@Sample(title = "Rich items", description = """
		A `ComponentRenderer` builds each row from components, for a list of contacts with \
		avatars.""", related = ComboBoxItemRenderer.class)
public class VirtualListRichItems extends Composite<Div> {

	public VirtualListRichItems() {
		VirtualList<Person> virtualList = new VirtualList<>();
		virtualList.setItems(DemoData.people());
		virtualList.setRenderer(new ComponentRenderer<>((person) -> {
			Span details = new Span(person.email() + " · " + person.country());
			details.addClassName("secondary");
			HorizontalLayout row = new HorizontalLayout(new Avatar(person.name()),
					new Div(new Div(person.name()), details));
			row.setAlignItems(FlexComponent.Alignment.CENTER);
			row.setPadding(true);
			return row;
		}));
		virtualList.setHeight("20rem");

		getContent().add(virtualList);
	}

}
