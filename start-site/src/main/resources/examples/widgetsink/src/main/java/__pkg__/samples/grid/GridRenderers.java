package {{package}}.samples.grid;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.badge.BadgeVariant;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.renderer.LocalDateRenderer;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;

@Sample(title = "Renderers and components", description = """
		A cell can show any component: an avatar next to the name, a status badge, or a \
		button. `LocalDateRenderer` formats dates without a component per row.""",
		related = GridColumns.class)
public class GridRenderers extends Composite<Div> {

	private final EventLog events = new EventLog();

	public GridRenderers() {
		Grid<Person> grid = new Grid<>();
		grid.addComponentColumn(this::nameWithAvatar).setHeader("Name").setAutoWidth(true);
		grid.addColumn(new LocalDateRenderer<>(Person::birthday, "d MMM yyyy")).setHeader("Birthday");
		grid.addComponentColumn(this::status).setHeader("Status");
		grid.addComponentColumn(this::editButton).setHeader("Actions").setFlexGrow(0).setAutoWidth(true);
		grid.setItems(DemoData.people());

		getContent().add(grid, this.events);
	}

	private HorizontalLayout nameWithAvatar(Person person) {
		HorizontalLayout cell = new HorizontalLayout(new Avatar(person.name()), new Span(person.name()));
		cell.setAlignItems(FlexComponent.Alignment.CENTER);
		return cell;
	}

	private Badge status(Person person) {
		Badge badge = new Badge(person.active() ? "Active" : "Away");
		badge.addThemeVariants(person.active() ? BadgeVariant.SUCCESS : BadgeVariant.WARNING);
		return badge;
	}

	private Button editButton(Person person) {
		Button edit = new Button(VaadinIcon.EDIT.create(), (event) -> this.events.add("Edit " + person.name()));
		edit.addThemeVariants(ButtonVariant.TERTIARY);
		edit.setAriaLabel("Edit " + person.name());
		return edit;
	}

}
