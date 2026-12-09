package {{package}}.samples.html;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Emphasis;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.ListItem;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.html.UnorderedList;

import {{package}}.Sample;
import {{package}}.samples.markdown.MarkdownBasics;

@Sample(title = "Headings and text", description = """
		Flow has a Java class for each common HTML element: headings, paragraphs, lists, \
		`Span`, `Div` and more. They are the building blocks for your own components.""",
		related = MarkdownBasics.class)
public class HtmlText extends Composite<Div> {

	public HtmlText() {
		getContent().add(new H2("A heading"), new H3("A smaller heading"),
				new Paragraph(new Span("A paragraph with "), new Emphasis("emphasis"), new Span(" in it.")),
				new UnorderedList(new ListItem("First"), new ListItem("Second"), new ListItem("Third")));
	}

}
