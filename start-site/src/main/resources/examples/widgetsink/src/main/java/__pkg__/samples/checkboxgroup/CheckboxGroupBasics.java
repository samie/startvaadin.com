package {{package}}.samples.checkboxgroup;

import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.EnumSet;
import java.util.Locale;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;

@Sample(title = "Basics", description = """
		A checkbox group picks any number of items from a short list. Its value is the \
		`Set` of selected items, and `setItemEnabledProvider` disables single items.""")
public class CheckboxGroupBasics extends Composite<Div> {

	public CheckboxGroupBasics() {
		CheckboxGroup<DayOfWeek> checkboxGroup = new CheckboxGroup<>();
		checkboxGroup.setLabel("Working days");
		checkboxGroup.setItems(DayOfWeek.values());
		checkboxGroup.setItemLabelGenerator((day) -> day.getDisplayName(TextStyle.SHORT, Locale.ENGLISH));
		checkboxGroup.setItemEnabledProvider((day) -> day != DayOfWeek.SUNDAY);
		checkboxGroup.setValue(EnumSet.range(DayOfWeek.MONDAY, DayOfWeek.FRIDAY));
		checkboxGroup.setHelperText("Sunday is always off");

		getContent().add(checkboxGroup);
	}

}
