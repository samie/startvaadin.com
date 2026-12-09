package {{package}}.samples.select;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.select.Select;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.combobox.ComboBoxBasics;

@Sample(title = "Basics", description = """
		A select picks one item from a list that opens on click. It can't be typed into; \
		for a long list that the user should filter, use a Combo Box.""", related = ComboBoxBasics.class)
public class SelectBasics extends Composite<Div> {

	public SelectBasics() {
		HorizontalLayout row = new HorizontalLayout();
		Select<String> country = new Select<>();
		country.setLabel("Country");
		country.setItems(DemoData.countries());
		country.setPlaceholder("Choose a country");

		Select<String> sort = new Select<>("Sort by", (event) -> {
		}, "Newest", "Oldest", "Most popular");
		sort.setValue("Newest");

		row.setWrap(true);
		row.add(country, sort);

		getContent().add(row);
	}

}
