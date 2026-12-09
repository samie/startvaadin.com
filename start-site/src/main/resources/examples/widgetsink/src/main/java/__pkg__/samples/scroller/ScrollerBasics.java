package {{package}}.samples.scroller;

import java.util.stream.IntStream;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;

@Sample(title = "Basics", description = """
		A scroller gives its content a scroll bar when it doesn't fit its height. Set the \
		scroll direction to vertical, horizontal or both.""")
public class ScrollerBasics extends Composite<Div> {

	public ScrollerBasics() {
		Scroller scroller = new Scroller();
		VerticalLayout content = new VerticalLayout();
		IntStream.rangeClosed(1, 20).forEach((line) -> content.add(new Paragraph("Paragraph " + line)));
		scroller.setContent(content);
		scroller.setScrollDirection(Scroller.ScrollDirection.VERTICAL);
		scroller.setHeight("14rem");
		scroller.addClassName("layout-demo");

		getContent().add(scroller);
	}

}
