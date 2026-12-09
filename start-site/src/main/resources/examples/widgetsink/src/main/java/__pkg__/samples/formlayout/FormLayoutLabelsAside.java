package {{package}}.samples.formlayout;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;

import {{package}}.Sample;

@Sample(title = "Labels aside", description = """
		With labels aside, each label sits to the left of its field while there is room, \
		and moves above it on a narrow screen. Form items carry the labels.""")
public class FormLayoutLabelsAside extends Composite<Div> {

	public FormLayoutLabelsAside() {
		FormLayout formLayout = new FormLayout();
		formLayout.setAutoResponsive(true);
		formLayout.setLabelsAside(true);
		formLayout.setExpandFields(true);
		formLayout.addFormItem(new TextField(), "Name");
		formLayout.addFormItem(new EmailField(), "Email");
		formLayout.addFormItem(new TextArea(), "Message");

		getContent().add(formLayout);
	}

}
