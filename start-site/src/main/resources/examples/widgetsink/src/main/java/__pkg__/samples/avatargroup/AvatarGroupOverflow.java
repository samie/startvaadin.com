package {{package}}.samples.avatargroup;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.avatar.AvatarGroup;
import com.vaadin.flow.component.avatar.AvatarGroup.AvatarGroupItem;
import com.vaadin.flow.component.html.Div;

import {{package}}.Sample;
import {{package}}.samples.DemoData;

@Sample(title = "Overflow", description = """
		An avatar group shows who is here, overlapping to save room. Past the maximum the \
		rest collapse into a +N avatar that lists them.""")
public class AvatarGroupOverflow extends Composite<Div> {

	public AvatarGroupOverflow() {
		AvatarGroup avatarGroup = new AvatarGroup();
		for (int index = 0; index < 9; index++) {
			AvatarGroupItem item = new AvatarGroupItem(DemoData.people().get(index).name());
			item.setColorIndex(index);
			avatarGroup.add(item);
		}
		avatarGroup.setMaxItemsVisible(5);

		getContent().add(avatarGroup);
	}

}
