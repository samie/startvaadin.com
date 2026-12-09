package {{package}}.samples.splitlayout;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.splitlayout.SplitLayout;

import {{package}}.Sample;

@Sample(title = "Nested", description = """
		Split layouts nest, and a vertical one stacks its parts. Together they make an \
		editor-like layout: a sidebar, and a main area over a console.""")
public class SplitLayoutNested extends Composite<Div> {

	public SplitLayoutNested() {
		SplitLayout splitLayout = new SplitLayout();
		SplitLayout main = new SplitLayout(box("Editor"), box("Console"), SplitLayout.Orientation.VERTICAL);
		main.setSplitterPosition(70);
		splitLayout.addToPrimary(box("Files"));
		splitLayout.addToSecondary(main);
		splitLayout.setSplitterPosition(25);
		splitLayout.setHeight("16rem");

		getContent().add(splitLayout);
	}

	private Div box(String text) {
		Div box = new Div(text);
		box.addClassName("demo-box");
		return box;
	}

}
