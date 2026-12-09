package {{package}}.samples.html;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Table;

import {{package}}.Sample;
import {{package}}.samples.grid.GridSortingFiltering;

@Sample(title = "Table", description = """
		`Table` builds a plain HTML table, for a few rows of static data. For lots of data, \
		sorting or selection, use Grid.""", related = GridSortingFiltering.class)
public class HtmlTable extends Composite<Div> {

	public HtmlTable() {
		Table table = new Table();
		table.setCaptionText("Opening hours");
		table.addHeaderRow("Day", "Opens", "Closes");
		table.addRow("Monday to Friday", "8:00", "20:00");
		table.addRow("Saturday", "10:00", "18:00");
		table.addRow("Sunday", "12:00", "16:00");
		table.addClassName("html-table");

		getContent().add(table);
	}

}
