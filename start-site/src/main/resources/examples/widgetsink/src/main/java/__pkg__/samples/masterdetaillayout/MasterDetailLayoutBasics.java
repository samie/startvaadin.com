package {{package}}.samples.masterdetaillayout;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.masterdetaillayout.MasterDetailLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import {{package}}.Sample;
import {{package}}.samples.DemoData;
import {{package}}.samples.Person;

@Sample(title = "Basics", description = """
		A master-detail layout shows a list and the selected item's details next to it. \
		When there is no room for both, the details open over the list. Select a person.""")
public class MasterDetailLayoutBasics extends Composite<Div> {

	public MasterDetailLayoutBasics() {
		MasterDetailLayout masterDetailLayout = new MasterDetailLayout();
		Grid<Person> people = new Grid<>();
		people.addColumn(Person::name).setHeader("Name");
		people.setItems(DemoData.people());
		people.asSingleSelect().addValueChangeListener((event) -> masterDetailLayout.setDetail(event.getValue() == null ? null
				: details(event.getValue(), () -> people.asSingleSelect().clear())));

		masterDetailLayout.setMaster(people);
		masterDetailLayout.setDetailPlaceholder(new Div("Select a person"));
		masterDetailLayout.setMasterSize("16rem");
		masterDetailLayout.setDetailSize("16rem");
		masterDetailLayout.setHeight("20rem");

		getContent().add(masterDetailLayout);
	}

	private VerticalLayout details(Person person, Runnable close) {
		return new VerticalLayout(new H3(person.name()), new Paragraph(person.email()),
				new Paragraph("Lives in " + person.country()), new Button("Close", (event) -> close.run()));
	}

}
