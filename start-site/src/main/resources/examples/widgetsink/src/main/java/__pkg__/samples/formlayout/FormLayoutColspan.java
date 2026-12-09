package {{package}}.samples.formlayout;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;

import {{package}}.Sample;

@Sample(title = "Responsive steps and column span", description = """
		Responsive steps set the number of columns per width: one on a phone, two from \
		500 px. `setColspan` lets a field span both columns.""")
public class FormLayoutColspan extends Composite<Div> {

	public FormLayoutColspan() {
		FormLayout formLayout = new FormLayout();
		formLayout.setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1), new FormLayout.ResponsiveStep("500px", 2));
		TextArea description = new TextArea("Description");
		formLayout.add(new TextField("Title"), new TextField("Category"), description, new TextField("Owner"),
				new TextField("Due"));
		formLayout.setColspan(description, 2);

		getContent().add(formLayout);
	}

}
