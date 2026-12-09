package {{package}}.samples.timepicker;

import java.time.Duration;
import java.time.LocalTime;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.timepicker.TimePicker;

import {{package}}.Sample;

@Sample(title = "Step", description = """
		The step sets the times the dropdown offers, from every 15 minutes to every second. \
		A step under a minute shows seconds in the field.""")
public class TimePickerStep extends Composite<Div> {

	public TimePickerStep() {
		HorizontalLayout row = new HorizontalLayout();
		TimePicker meeting = new TimePicker("Meeting", LocalTime.of(9, 0));
		meeting.setStep(Duration.ofMinutes(15));

		TimePicker lap = new TimePicker("Lap time");
		lap.setStep(Duration.ofSeconds(1));
		lap.setValue(LocalTime.of(0, 1, 23));

		row.setWrap(true);
		row.add(meeting, lap);

		getContent().add(row);
	}

}
