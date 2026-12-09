package {{package}}.samples.virtuallist;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.virtuallist.VirtualList;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;
import {{package}}.samples.grid.GridLazyData;

@Sample(title = "Basics", description = """
		A virtual list renders only the rows on screen, so it scrolls through long lists \
		smoothly. Unlike Grid it has no columns: each item is one line, or any component.""",
		related = GridLazyData.class)
public class VirtualListBasics extends Composite<Div> {

	public VirtualListBasics() {
		VirtualList<Person> virtualList = new VirtualList<>();
		virtualList.setItems(DemoData.people());
		virtualList.setRenderer(Person::name);
		virtualList.setHeight("16rem");

		getContent().add(virtualList);
	}

}
