package {{package}}.samples.combobox;

import java.util.stream.IntStream;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;
import {{package}}.samples.grid.GridLazyData;

@Sample(title = "Lazy data", description = """
		With a fetch callback the combo box asks for one page of matching items at a time, \
		with the filter text, so the list can be any size. In a real app the callback \
		queries the database.""", related = GridLazyData.class)
public class ComboBoxLazyData extends Composite<Div> {

	public ComboBoxLazyData() {
		ComboBox<String> comboBox = new ComboBox<>();
		comboBox.setLabel("Product code");
		comboBox.setItems((query) -> {
			String filter = query.getFilter().orElse("");
			return IntStream.range(0, 100_000)
				.mapToObj((index) -> String.format("P-%05d", index))
				.filter((code) -> code.contains(filter))
				.skip(query.getOffset())
				.limit(query.getLimit());
		});
		comboBox.setHelperText("100,000 codes, fetched a page at a time");

		getContent().add(comboBox);
	}

}
