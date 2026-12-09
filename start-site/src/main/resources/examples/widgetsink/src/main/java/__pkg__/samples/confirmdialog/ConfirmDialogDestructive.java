package {{package}}.samples.confirmdialog;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.Div;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.button.ButtonVariants;

@Sample(title = "Destructive action", description = """
		Before something that can't be undone, ask first. The confirm button gets the \
		error colour and says exactly what will happen.""", related = ButtonVariants.class)
public class ConfirmDialogDestructive extends Composite<Div> {

	private final EventLog events = new EventLog();

	public ConfirmDialogDestructive() {
		Button button = new Button("Delete project");
		button.addThemeVariants(ButtonVariant.ERROR);
		ConfirmDialog dialog = new ConfirmDialog();
		dialog.setHeader("Delete \"Website\"?");
		dialog.setText("The project and its 42 files are deleted for good.");
		dialog.setCancelable(true);
		dialog.setConfirmText("Delete");
		dialog.setConfirmButtonTheme("error primary");
		dialog.addConfirmListener((event) -> this.events.add("Project deleted"));
		button.addClickListener((event) -> dialog.open());

		getContent().add(button, this.events);
	}

}
