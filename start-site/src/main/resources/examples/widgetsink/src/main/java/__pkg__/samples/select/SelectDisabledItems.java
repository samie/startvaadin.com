package {{package}}.samples.select;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.select.Select;

import {{package}}.Sample;

@Sample(title = "Separators and disabled items", description = """
		Components added between items group them, here with a separator. \
		`setItemEnabledProvider` greys out an item that can't be picked now, and an empty \
		selection lets the user go back to none.""")
public class SelectDisabledItems extends Composite<Div> {

	public SelectDisabledItems() {
		Select<String> select = new Select<>();
		select.setLabel("Shipping");
		select.setItems("Standard", "Express", "Same day", "Pick up in store");
		select.addComponents("Same day", new Hr());
		select.setItemEnabledProvider((item) -> !"Same day".equals(item));
		select.setEmptySelectionAllowed(true);
		select.setEmptySelectionCaption("Not decided");
		select.setHelperText("Same day isn't available for this address");

		getContent().add(select);
	}

}
