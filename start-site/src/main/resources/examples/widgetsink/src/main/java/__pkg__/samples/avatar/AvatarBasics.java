package {{package}}.samples.avatar;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.avatar.AvatarVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import {{package}}.Sample;
import {{package}}.samples.avatargroup.AvatarGroupOverflow;

@Sample(title = "Initials, colours and sizes", description = """
		An avatar shows a picture of the user, or their initials when there is none. The \
		colour index picks one of the theme's colours, and variants set the size.""",
		related = AvatarGroupOverflow.class)
public class AvatarBasics extends Composite<Div> {

	public AvatarBasics() {
		HorizontalLayout row = new HorizontalLayout();
		Avatar anonymous = new Avatar();
		Avatar ada = new Avatar("Ada Lovelace");
		ada.setColorIndex(1);
		Avatar alan = new Avatar("Alan Turing");
		alan.setColorIndex(3);
		Avatar small = new Avatar("Grace Hopper");
		small.setColorIndex(5);
		small.addThemeVariants(AvatarVariant.SMALL);
		Avatar large = new Avatar("Margaret Hamilton");
		large.setColorIndex(2);
		large.addThemeVariants(AvatarVariant.LARGE);

		row.setAlignItems(FlexComponent.Alignment.CENTER);
		row.add(anonymous, ada, alan, small, large);

		getContent().add(row);
	}

}
