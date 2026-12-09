package {{package}}.samples.customfield;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.customfield.CustomField;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextField;

import {{package}}.Sample;
import {{package}}.samples.binder.BinderValidation;

@Sample(title = "Composite value", description = """
		A custom field combines several fields into one value with one label, here a \
		phone number from a country code and a number. Binder treats it like any field.""",
		related = BinderValidation.class)
public class CustomFieldComposite extends Composite<Div> {

	public static class PhoneField extends CustomField<String> {

		private final Select<String> code = new Select<>();

		private final TextField number = new TextField();

		public PhoneField(String label) {
			setLabel(label);
			this.code.setItems("+358", "+49", "+1", "+81");
			this.code.setValue("+358");
			this.code.setAriaLabel("Country code");
			this.code.setWidth("6rem");
			this.number.setAriaLabel("Number");
			this.number.setAllowedCharPattern("[\\d ]");
			add(new HorizontalLayout(this.code, this.number));
		}

		@Override
		protected String generateModelValue() {
			return this.code.getValue() + " " + this.number.getValue();
		}

		@Override
		protected void setPresentationValue(String value) {
			String[] parts = value == null ? new String[] { "+358", "" } : value.split(" ", 2);
			this.code.setValue(parts[0]);
			this.number.setValue(parts.length > 1 ? parts[1] : "");
		}

	}

	public CustomFieldComposite() {
		VerticalLayout layout = new VerticalLayout();
		Span value = new Span();
		PhoneField phone = new PhoneField("Phone");
		phone.addValueChangeListener((event) -> value.setText("Value: " + event.getValue()));

		layout.setPadding(false);
		layout.add(phone, value);

		getContent().add(layout);
	}

}
