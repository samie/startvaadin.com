package {{package}}.samples.datepicker;

import java.time.LocalDate;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import {{package}}.Sample;
import {{package}}.samples.datetimepicker.DateTimePickerBasics;

@Sample(title = "Basics", description = """
		A date picker accepts a typed date or one picked from the calendar. Its value is a \
		`LocalDate`, with no time zone.""", related = DateTimePickerBasics.class)
public class DatePickerBasics extends Composite<Div> {

	public DatePickerBasics() {
		HorizontalLayout row = new HorizontalLayout();
		DatePicker start = new DatePicker("Start date");
		start.setValue(LocalDate.now());

		DatePicker birthday = new DatePicker("Birthday");
		birthday.setInitialPosition(LocalDate.of(1990, 1, 1));
		birthday.setHelperText("The calendar opens at 1990");

		row.setWrap(true);
		row.add(start, birthday);

		getContent().add(row);
	}

}
