package {{package}}.samples.binder;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

import {{package}}.EventLog;
import {{package}}.Sample;
import {{package}}.samples.masterdetaillayout.MasterDetailLayoutBasics;

@Sample(title = "Edit a selected row", description = """
		`setBean` shows the selected item in the form, and every change goes straight back \
		into it. The form is read-only until an item is selected.""",
		related = MasterDetailLayoutBasics.class)
public class BinderReadAndWrite extends Composite<Div> {

	private final EventLog events = new EventLog();

	public static class Task {

		private String title;

		private String status;

		public Task(String title, String status) {
			this.title = title;
			this.status = status;
		}

		public String getTitle() {
			return this.title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public String getStatus() {
			return this.status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

	}

	public BinderReadAndWrite() {
		VerticalLayout layout = new VerticalLayout();
		Grid<Task> tasks = new Grid<>();
		tasks.addColumn(Task::getTitle).setHeader("Task");
		tasks.addColumn(Task::getStatus).setHeader("Status");
		tasks.setItems(new Task("Write the docs", "Doing"), new Task("Fix the build", "Done"),
				new Task("Plan the release", "To do"));
		tasks.setAllRowsVisible(true);

		TextField title = new TextField("Title");
		ComboBox<String> status = new ComboBox<>("Status", "To do", "Doing", "Done");
		Binder<Task> binder = new Binder<>();
		binder.bind(title, Task::getTitle, Task::setTitle);
		binder.bind(status, Task::getStatus, Task::setStatus);
		binder.setReadOnly(true);
		binder.addValueChangeListener((event) -> tasks.getDataProvider().refreshAll());

		tasks.asSingleSelect().addValueChangeListener((event) -> {
			binder.setBean(event.getValue());
			binder.setReadOnly(event.getValue() == null);
		});

		Button done = new Button("Mark done", (event) -> {
			if (binder.getBean() != null) {
				status.setValue("Done");
				this.events.add(binder.getBean().getTitle() + " is done");
			}
		});
		done.addThemeVariants(ButtonVariant.PRIMARY);

		layout.setPadding(false);
		layout.add(tasks, new FormLayout(title, status), new HorizontalLayout(done));

		getContent().add(layout, this.events);
	}

}
