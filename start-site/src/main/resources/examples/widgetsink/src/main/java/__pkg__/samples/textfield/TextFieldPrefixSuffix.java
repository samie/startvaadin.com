package {{package}}.samples.textfield;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;

import {{package}}.Sample;

@Sample(title = "Prefix, suffix and clear button", description = """
		A prefix or suffix component sits inside the field: an icon that says what to type, \
		or a unit. The clear button empties the field in one click.""")
public class TextFieldPrefixSuffix extends Composite<Div> {

	public TextFieldPrefixSuffix() {
		HorizontalLayout row = new HorizontalLayout();
		TextField search = new TextField("Search");
		search.setPrefixComponent(VaadinIcon.SEARCH.create());
		search.setClearButtonVisible(true);
		search.setValue("Vaadin");

		TextField website = new TextField("Website");
		website.setPrefixComponent(new Span("https://"));

		TextField email = new TextField("Email");
		email.setSuffixComponent(new Span("@example.com"));

		row.setWrap(true);
		row.add(search, website, email);

		getContent().add(row);
	}

}
