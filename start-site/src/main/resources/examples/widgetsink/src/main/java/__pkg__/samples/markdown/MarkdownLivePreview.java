package {{package}}.samples.markdown;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.value.ValueChangeMode;

import {{package}}.Sample;

@Sample(title = "Live preview", description = """
		Type Markdown on the left and see it rendered on the right. A lazy value change \
		mode updates the preview when you pause.""")
public class MarkdownLivePreview extends Composite<Div> {

	public MarkdownLivePreview() {
		SplitLayout splitLayout = new SplitLayout();
		Markdown preview = new Markdown();
		TextArea source = new TextArea("Markdown");
		source.setWidthFull();
		source.setValueChangeMode(ValueChangeMode.LAZY);
		source.addValueChangeListener((event) -> preview.setContent(event.getValue()));
		source.setValue("# Hello\n\nWrite **bold**, *italic* and `code`.\n\n1. One\n2. Two");

		splitLayout.addToPrimary(source);
		splitLayout.addToSecondary(preview);
		splitLayout.setHeight("16rem");

		getContent().add(splitLayout);
	}

}
