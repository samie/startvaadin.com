package {{package}}.samples.datepicker;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;

@Sample(title = "Week numbers", description = """
		Week numbers help where people plan by week. They show when the week starts on \
		Monday, so set the first day of the week too.""")
public class DatePickerWeekNumbers extends Composite<Div> {

	public DatePickerWeekNumbers() {
		DatePicker datePicker = new DatePicker();
		datePicker.setLabel("Sprint start");
		datePicker.setI18n(new DatePicker.DatePickerI18n().setFirstDayOfWeek(1));
		datePicker.setWeekNumbersVisible(true);
		datePicker.setHelperText("Open the calendar to see the week numbers");

		getContent().add(datePicker);
	}

}
