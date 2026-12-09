package {{package}}.samples.confirmdialog;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.Div;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.dialog.DialogBasics;

@Sample(title = "Basics", description = """
		A confirm dialog asks one question with up to three answers: confirm, reject and \
		cancel. Here, save changes before leaving?""", related = DialogBasics.class)
public class ConfirmDialogBasics extends Composite<Div> {

	private final EventLog events = new EventLog();

	public ConfirmDialogBasics() {
		Button button = new Button("Leave page");
		ConfirmDialog dialog = new ConfirmDialog("Unsaved changes", "Do you want to save your changes before leaving?",
				"Save", (event) -> this.events.add("Saved"));
		dialog.setRejectable(true);
		dialog.setRejectText("Discard");
		dialog.addRejectListener((event) -> this.events.add("Discarded"));
		dialog.setCancelable(true);
		button.addClickListener((event) -> dialog.open());

		getContent().add(button, this.events);
	}

}
