package {{package}}.samples.button;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import {{package}}.EventLog;
import {{package}}.Sample;

@Sample(title = "Icons", description = """
		An icon makes a button quicker to recognise. A button with only an icon needs an \
		`aria-label` for screen readers and a tooltip for everyone else.""")
public class ButtonIcons extends Composite<Div> {

	private final EventLog events = new EventLog();

	public ButtonIcons() {
		HorizontalLayout row = new HorizontalLayout();
		Button download = new Button("Download", VaadinIcon.DOWNLOAD.create());

		Button next = new Button("Next", VaadinIcon.ARROW_RIGHT.create());
		next.setIconAfterText(true);

		Button edit = new Button(VaadinIcon.EDIT.create(), (event) -> this.events.add("Edit"));
		edit.setAriaLabel("Edit");
		edit.setTooltipText("Edit");

		Button delete = new Button(VaadinIcon.TRASH.create());
		delete.addThemeVariants(ButtonVariant.TERTIARY, ButtonVariant.ERROR);
		delete.setAriaLabel("Delete");
		delete.setTooltipText("Delete");

		row.setWrap(true);
		row.setAlignItems(FlexComponent.Alignment.CENTER);
		row.add(download, next, edit, delete);

		getContent().add(row, this.events);
	}

}
