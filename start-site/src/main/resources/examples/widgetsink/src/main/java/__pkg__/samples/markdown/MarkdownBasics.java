package {{package}}.samples.markdown;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.markdown.Markdown;

import {{package}}.Sample;
import {{package}}.samples.messagelist.MessageListMarkdown;

@Sample(title = "Basics", description = """
		Markdown renders formatted text from Markdown source, safely: any HTML in it is \
		sanitized. Every sample description on this page is Markdown.""",
		related = MessageListMarkdown.class)
public class MarkdownBasics extends Composite<Div> {

	public MarkdownBasics() {
		Markdown markdown = new Markdown("""
				## Release notes

				This release brings **dark mode** and *faster* startup.

				- New `Badge` variants
				- Fixed [issue 42](https://github.com/vaadin)

				| Platform | Status |
				|----------|--------|
				| Web      | Ready  |
				| Mobile   | Beta   |
				""");

		getContent().add(markdown);
	}

}
