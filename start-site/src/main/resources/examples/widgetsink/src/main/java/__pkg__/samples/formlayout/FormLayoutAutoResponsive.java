package {{package}}.samples.formlayout;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextField;

import {{package}}.Sample;

@Sample(title = "Auto-responsive", description = """
		An auto-responsive form layout fits as many columns as there is room for, up to \
		the maximum. Form rows keep related fields on the same line. Resize the window to \
		see the columns change.""")
public class FormLayoutAutoResponsive extends Composite<Div> {

	public FormLayoutAutoResponsive() {
		FormLayout formLayout = new FormLayout();
		formLayout.setAutoResponsive(true);
		formLayout.setMaxColumns(3);
		formLayout.setExpandFields(true);
		formLayout.addFormRow(new TextField("First name"), new TextField("Last name"));
		formLayout.addFormRow(new EmailField("Email"), new DatePicker("Birthday"));
		formLayout.addFormRow(new TextField("Street"), new TextField("Postal code"), new TextField("City"));

		getContent().add(formLayout);
	}

}
