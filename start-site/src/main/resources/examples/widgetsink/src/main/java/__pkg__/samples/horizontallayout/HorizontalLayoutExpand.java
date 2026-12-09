package {{package}}.samples.horizontallayout;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;

import {{package}}.Sample;

@Sample(title = "Expand", description = """
		`setFlexGrow` or `expand` lets one component take the room the others leave, like \
		a search field between two buttons.""")
public class HorizontalLayoutExpand extends Composite<Div> {

	public HorizontalLayoutExpand() {
		HorizontalLayout row = new HorizontalLayout();
		Button menu = new Button(VaadinIcon.MENU.create());
		menu.setAriaLabel("Menu");
		TextField search = new TextField();
		search.setPlaceholder("Search");
		search.setAriaLabel("Search");
		Button go = new Button("Search");
		go.addThemeVariants(ButtonVariant.PRIMARY);

		row.setWidthFull();
		row.add(menu, search, go);
		row.expand(search);

		getContent().add(row);
	}

}
