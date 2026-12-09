package {{package}}.samples.dialog;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;

import {{package}}.Sample;

@Sample(title = "Draggable and resizable", description = """
		A non-modal dialog that the user can drag by its header and resize from its edges, \
		and still use the page behind it.""")
public class DialogDraggable extends Composite<Div> {

	public DialogDraggable() {
		Button button = new Button("Open notes");
		Dialog dialog = new Dialog("Notes");
		dialog.add(new Paragraph("Drag me by the title, resize me from the corner."));
		dialog.setModal(false);
		dialog.setDraggable(true);
		dialog.setResizable(true);
		dialog.setWidth("20rem");
		dialog.getFooter().add(new Button("Close", (event) -> dialog.close()));
		button.addClickListener((event) -> dialog.open());

		getContent().add(button);
	}

}
