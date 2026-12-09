package {{package}}.samples.passwordfield;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.data.value.ValueChangeMode;

import {{package}}.Sample;

@Sample(title = "Strength hint", description = """
		A badge as the helper component tells how strong the password is while the user \
		types.""")
public class PasswordFieldStrength extends Composite<Div> {

	public PasswordFieldStrength() {
		PasswordField passwordField = new PasswordField();
		Badge strength = new Badge("Too short");
		strength.addThemeVariants(BadgeVariant.ERROR);

		passwordField.setLabel("New password");
		passwordField.setValueChangeMode(ValueChangeMode.EAGER);
		passwordField.setHelperComponent(strength);
		passwordField.addValueChangeListener((event) -> {
			int length = event.getValue().length();
			strength.setText(length < 8 ? "Too short" : length < 12 ? "Fair" : "Strong");
			strength.setThemeVariant(BadgeVariant.ERROR, length < 8);
			strength.setThemeVariant(BadgeVariant.WARNING, length >= 8 && length < 12);
			strength.setThemeVariant(BadgeVariant.SUCCESS, length >= 12);
		});

		getContent().add(passwordField);
	}

}
