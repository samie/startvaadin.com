package {{package}}.samples.datepicker;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;
import {{package}}.samples.datetimepicker.DateTimePickerMinMax;

@Sample(title = "Min, max and disabled dates", description = """
		Min and max limit the range. Disabled weekdays and dates can't be picked, here \
		weekends and the next public holiday.""", related = DateTimePickerMinMax.class)
public class DatePickerMinMax extends Composite<Div> {

	public DatePickerMinMax() {
		DatePicker datePicker = new DatePicker();
		LocalDate today = LocalDate.now();
		datePicker.setLabel("Appointment");
		datePicker.setMin(today);
		datePicker.setMax(today.plusDays(60));
		datePicker.setDisabledWeekdays(List.of(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY));
		datePicker.setDisabledDates(List.of(today.plusDays(10)));
		datePicker.setHelperText("A weekday in the next 60 days");

		getContent().add(datePicker);
	}

}
