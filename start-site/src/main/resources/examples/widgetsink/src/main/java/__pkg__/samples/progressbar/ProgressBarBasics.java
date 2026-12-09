package {{package}}.samples.progressbar;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.NativeLabel;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.component.progressbar.ProgressBarVariant;

import {{package}}.Sample;

@Sample(title = "Determinate and indeterminate", description = """
		A progress bar shows how far a task has got. When the end isn't known, an \
		indeterminate bar shows that work is going on. Tie a visible label to it.""")
public class ProgressBarBasics extends Composite<Div> {

	public ProgressBarBasics() {
		VerticalLayout layout = new VerticalLayout();
		layout.setPadding(false);
		layout.add(bar("Uploading (60 %)", 0.6, null), bar("Backup complete", 1, ProgressBarVariant.SUCCESS),
				bar("Disk almost full (92 %)", 0.92, ProgressBarVariant.ERROR), bar("Connecting…", -1, null));

		getContent().add(layout);
	}

	private VerticalLayout bar(String label, double value, ProgressBarVariant variant) {
		ProgressBar bar = new ProgressBar();
		if (value < 0) {
			bar.setIndeterminate(true);
		}
		else {
			bar.setValue(value);
		}
		if (variant != null) {
			bar.addThemeVariants(variant);
		}
		NativeLabel text = new NativeLabel(label);
		text.setId("progress-" + label.hashCode());
		bar.getElement().setAttribute("aria-labelledby", text.getId().orElseThrow());
		VerticalLayout row = new VerticalLayout(text, bar);
		row.setPadding(false);
		row.setSpacing(false);
		return row;
	}

}
