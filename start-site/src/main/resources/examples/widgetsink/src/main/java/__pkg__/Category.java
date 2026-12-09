package {{package}};

import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;

/** The groups of the catalog, each with its own icon and colour from Aura's palette. */
public enum Category {

	ACTIONS("Actions", VaadinIcon.CURSOR, "blue"), TEXT_INPUT("Text input", VaadinIcon.INPUT, "purple"),
	SELECTION("Selection", VaadinIcon.CHECK_SQUARE_O, "green"), DATE_TIME("Date and time", VaadinIcon.CALENDAR, "orange"),
	DATA("Data", VaadinIcon.TABLE, "red"), FORMS("Forms", VaadinIcon.FORM, "blue"),
	LAYOUTS("Layouts", VaadinIcon.GRID_BIG, "purple"), NAVIGATION("Navigation", VaadinIcon.COMPASS, "green"),
	OVERLAYS("Overlays and feedback", VaadinIcon.MODAL, "orange"), CONTENT("Content", VaadinIcon.PICTURE, "red"),
	MESSAGES("Messages", VaadinIcon.CHAT, "blue"), COMMON("Common features", VaadinIcon.COG, "purple");

	private final String title;

	private final VaadinIcon icon;

	private final String color;

	Category(String title, VaadinIcon icon, String color) {
		this.title = title;
		this.icon = icon;
		this.color = color;
	}

	public String title() {
		return this.title;
	}

	/** The Aura class name that tints a component with this category's colour. */
	public String accent() {
		return "aura-accent-" + this.color;
	}

	/** The category's icon on a tile in its colour. */
	public Icon tile() {
		Icon icon = this.icon.create();
		icon.addClassNames("category-tile", "aura-surface", accent());
		return icon;
	}

	/** The category's icon in its colour, without a tile. */
	public Icon icon() {
		Icon icon = this.icon.create();
		icon.addClassNames("category-icon", accent());
		return icon;
	}

}
