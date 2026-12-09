package {{package}}.samples.dialog;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;

import {{package}}.Sample;
import {{package}}.samples.confirmdialog.ConfirmDialogBasics;

@Sample(title = "Basics", description = """
		A dialog opens over the page and holds the user's attention until it is closed, \
		with Esc, a click outside or a button.""", related = ConfirmDialogBasics.class)
public class DialogBasics extends Composite<Div> {

	public DialogBasics() {
		Button button = new Button("Open dialog");
		Dialog dialog = new Dialog("Welcome");
		dialog.add(new Paragraph("Press Esc or click outside to close me."));
		button.addClickListener((event) -> dialog.open());

		getContent().add(button);
	}

}
