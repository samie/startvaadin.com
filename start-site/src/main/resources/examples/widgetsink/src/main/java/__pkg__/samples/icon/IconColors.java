package {{package}}.samples.icon;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;

import {{package}}.Sample;

@Sample(title = "Size and colour", description = """
		An icon takes the text colour and `--vaadin-icon-size`. Set them in your style \
		sheet, here with class names and Aura's palette colours, so dark mode keeps working.""")
public class IconColors extends Composite<Div> {

	public IconColors() {
		getContent().addClassName("icon-row");
		getContent().add(icon(VaadinIcon.HEART, "icon-red"), icon(VaadinIcon.STAR, "icon-yellow"),
				icon(VaadinIcon.CHECK_CIRCLE, "icon-green"), icon(VaadinIcon.INFO_CIRCLE, "icon-blue"),
				icon(VaadinIcon.MAGIC, "icon-purple"));
	}

	private Icon icon(VaadinIcon vaadinIcon, String className) {
		Icon icon = vaadinIcon.create();
		icon.addClassNames("icon-large", className);
		return icon;
	}

}
