package {{package}}.samples.splitlayout;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.splitlayout.SplitLayout;

import {{package}}.Sample;

@Sample(title = "Basics", description = """
		A split layout puts two components side by side with a splitter the user drags to \
		share the room between them.""")
public class SplitLayoutBasics extends Composite<Div> {

	public SplitLayoutBasics() {
		SplitLayout splitLayout = new SplitLayout();
		Div primary = new Div("Drag the splitter");
		Div secondary = new Div("to resize");
		primary.addClassName("demo-box");
		secondary.addClassName("demo-box");
		splitLayout.addToPrimary(primary);
		splitLayout.addToSecondary(secondary);
		splitLayout.setSplitterPosition(30);
		splitLayout.setHeight("12rem");

		getContent().add(splitLayout);
	}

}
