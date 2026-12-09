package {{package}}.samples.datetimepicker;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;
import {{package}}.samples.binder.BinderValidation;

@Sample(title = "Min and max", description = """
		Min and max limit both the date and the time. The field shows an error for a value \
		outside them.""", related = BinderValidation.class)
public class DateTimePickerMinMax extends Composite<Div> {

	public DateTimePickerMinMax() {
		DateTimePicker dateTimePicker = new DateTimePicker();
		LocalDateTime now = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
		dateTimePicker.setLabel("Reminder");
		dateTimePicker.setMin(now);
		dateTimePicker.setMax(now.plusWeeks(1));
		dateTimePicker.setHelperText("Within the next week");

		getContent().add(dateTimePicker);
	}

}
