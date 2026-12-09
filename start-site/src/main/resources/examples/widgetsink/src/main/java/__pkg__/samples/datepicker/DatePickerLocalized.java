package {{package}}.samples.datepicker;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;

@Sample(title = "Localized", description = """
		The locale sets the date format. `DatePickerI18n` translates the month and weekday \
		names and the buttons; here the calendar is Finnish, starting on Monday.""")
public class DatePickerLocalized extends Composite<Div> {

	public DatePickerLocalized() {
		DatePicker datePicker = new DatePicker();
		datePicker.setLabel("Päivämäärä");
		datePicker.setLocale(Locale.of("fi", "FI"));
		datePicker.setI18n(new DatePicker.DatePickerI18n()
			.setMonthNames(List.of("tammikuu", "helmikuu", "maaliskuu", "huhtikuu", "toukokuu", "kesäkuu",
					"heinäkuu", "elokuu", "syyskuu", "lokakuu", "marraskuu", "joulukuu"))
			.setWeekdays(List.of("sunnuntai", "maanantai", "tiistai", "keskiviikko", "torstai", "perjantai",
					"lauantai"))
			.setWeekdaysShort(List.of("su", "ma", "ti", "ke", "to", "pe", "la"))
			.setFirstDayOfWeek(1)
			.setToday("Tänään")
			.setCancel("Peruuta"));
		datePicker.setValue(LocalDate.now());

		getContent().add(datePicker);
	}

}
