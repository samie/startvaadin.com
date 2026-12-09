package {{package}}.samples.dialog;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextField;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.binder.BinderValidation;

@Sample(title = "Header and footer", description = """
		A dialog with a form: the title and a close button in the header, the actions in \
		the footer with the primary one last.""", related = BinderValidation.class)
public class DialogHeaderFooter extends Composite<Div> {

	private final EventLog events = new EventLog();

	public DialogHeaderFooter() {
		Button button = new Button("New contact");
		Dialog dialog = new Dialog("New contact");
		Button close = new Button(VaadinIcon.CLOSE.create(), (event) -> dialog.close());
		close.addThemeVariants(ButtonVariant.TERTIARY);
		close.setAriaLabel("Close");
		dialog.getHeader().add(close);

		TextField name = new TextField("Name");
		dialog.add(new VerticalLayout(name, new EmailField("Email")));

		Button save = new Button("Save", (event) -> {
			this.events.add("Saved " + name.getValue());
			dialog.close();
		});
		save.addThemeVariants(ButtonVariant.PRIMARY);
		dialog.getFooter().add(new Button("Cancel", (event) -> dialog.close()), save);
		button.addClickListener((event) -> dialog.open());

		getContent().add(button, this.events);
	}

}
