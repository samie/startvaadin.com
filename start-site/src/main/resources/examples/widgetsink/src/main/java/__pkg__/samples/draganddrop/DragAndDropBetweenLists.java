package {{package}}.samples.draganddrop;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.badge.Badge;
import com.vaadin.flow.component.dnd.DragSource;
import com.vaadin.flow.component.dnd.DropTarget;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;

import {{package}}.Sample;

@Sample(title = "Between boxes", description = """
		`DragSource.create` makes any component draggable and `DropTarget.create` makes a \
		place to drop it. The drop listener gets the dragged component on the server.""")
public class DragAndDropBetweenLists extends Composite<Div> {

	public DragAndDropBetweenLists() {
		getContent().addClassName("card-grid");
		Div todo = box("To do", "Write tests", "Update docs", "Review PR");
		Div done = box("Done", "Plan sprint");
		getContent().add(todo, done);
	}

	private Div box(String title, String... tasks) {
		Div box = new Div(new Span(title));
		box.addClassName("drop-zone");
		for (String task : tasks) {
			box.add(draggable(task));
		}
		DropTarget.create(box).addDropListener((event) -> event.getDragSourceComponent().ifPresent(box::add));
		return box;
	}

	private Component draggable(String task) {
		Badge badge = new Badge(task);
		DragSource.create(badge);
		return badge;
	}

}
