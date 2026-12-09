package {{package}}.samples.timepicker;

import java.time.Duration;
import java.time.LocalTime;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.timepicker.TimePicker;

import {{package}}.Sample;
import {{package}}.samples.datepicker.DatePickerMinMax;

@Sample(title = "Min and max", description = """
		Min and max limit the times to opening hours. A time outside them shows an error.""",
		related = DatePickerMinMax.class)
public class TimePickerMinMax extends Composite<Div> {

	public TimePickerMinMax() {
		TimePicker timePicker = new TimePicker();
		timePicker.setLabel("Pick-up time");
		timePicker.setStep(Duration.ofMinutes(30));
		timePicker.setMin(LocalTime.of(8, 0));
		timePicker.setMax(LocalTime.of(17, 0));
		timePicker.setHelperText("Open 8:00 to 17:00");

		getContent().add(timePicker);
	}

}
