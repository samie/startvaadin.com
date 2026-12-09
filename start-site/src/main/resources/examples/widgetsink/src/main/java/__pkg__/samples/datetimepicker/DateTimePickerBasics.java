package {{package}}.samples.datetimepicker;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;
import {{package}}.samples.timepicker.TimePickerStep;

@Sample(title = "Basics", description = """
		A date time picker is a date picker and a time picker in one field, with a \
		`LocalDateTime` value. The step applies to the time part.""", related = TimePickerStep.class)
public class DateTimePickerBasics extends Composite<Div> {

	public DateTimePickerBasics() {
		DateTimePicker dateTimePicker = new DateTimePicker();
		dateTimePicker.setLabel("Departure");
		dateTimePicker.setStep(Duration.ofMinutes(30));
		dateTimePicker.setValue(LocalDateTime.now().truncatedTo(ChronoUnit.HOURS).plusDays(1));

		getContent().add(dateTimePicker);
	}

}
