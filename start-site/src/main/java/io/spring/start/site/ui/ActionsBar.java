/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.ui;

import java.io.ByteArrayInputStream;
import java.util.function.BooleanSupplier;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.menubar.MenuBarVariant;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.server.streams.DownloadHandler;
import com.vaadin.flow.server.streams.DownloadResponse;

/**
 * The project-wide action bar under both columns: Download builds and downloads the
 * project zip, Explore opens the tree-view dialog, and More hosts Share and Bookmark.
 *
 * @author Vaadin UI Migration
 */
public class ActionsBar extends HorizontalLayout {

	private final InitializrUiService service;

	private final InitializrFormModel model;

	private final Button generate;

	private final Button explore;

	private final MenuBar more;

	private Runnable onShare = () -> Notification.show("Share — wired in step 5");

	private Runnable onBookmark = () -> Notification.show("Bookmark — wired in step 6");

	private Runnable afterGenerate = () -> {
	};

	private BooleanSupplier formValid = () -> true;

	public ActionsBar(InitializrUiService service, InitializrFormModel model) {
		this.service = service;
		this.model = model;
		setSpacing(true);
		setAlignItems(FlexComponent.Alignment.CENTER);
		this.generate = new Button("Download", (event) -> generate());
		this.generate.addThemeVariants(ButtonVariant.PRIMARY);
		this.explore = new Button("Explore", (event) -> explore());
		this.more = new MenuBar();
		this.more.addThemeVariants(MenuBarVariant.TERTIARY);
		var menu = this.more.addItem("More");
		menu.getSubMenu().addItem("Share", (event) -> this.onShare.run());
		menu.getSubMenu().addItem("Bookmark", (event) -> this.onBookmark.run());
		add(this.generate, this.explore, this.more);
	}

	public Button getGenerateButton() {
		return this.generate;
	}

	public Button getExploreButton() {
		return this.explore;
	}

	public void onShare(Runnable callback) {
		this.onShare = (callback != null) ? callback : () -> {
		};
	}

	public void onBookmark(Runnable callback) {
		this.onBookmark = (callback != null) ? callback : () -> {
		};
	}

	/**
	 * Register a callback to run after a successful Download (e.g. to record history).
	 * @param callback fires once the zip bytes are queued for download.
	 */
	public void afterGenerate(Runnable callback) {
		this.afterGenerate = (callback != null) ? callback : () -> {
		};
	}

	/**
	 * Check the form before Download and Explore run.
	 * @param check returns {@code false}, and shows the field errors, when the form has
	 * invalid values
	 */
	public void validateWith(BooleanSupplier check) {
		this.formValid = (check != null) ? check : () -> true;
	}

	/** Build the zip in-JVM and trigger a browser download via a transient Anchor. */
	public void generate() {
		if (!this.formValid.getAsBoolean()) {
			return;
		}
		try {
			byte[] bytes = this.service.generateZip(this.model);
			String filename = filenameFor(this.model);
			DownloadHandler handler = DownloadHandler
				.fromInputStream((event) -> new DownloadResponse(new ByteArrayInputStream(bytes), filename,
						"application/zip", bytes.length));
			Anchor download = new Anchor(handler, "");
			download.getElement().setAttribute("download", true);
			download.getStyle().set("display", "none");
			UI.getCurrent().add(download);
			download.getElement().executeJs("this.click(); setTimeout(() => this.remove(), 1000);");
			Notification success = Notification.show("Downloading " + filename + "…");
			success.addThemeVariants(com.vaadin.flow.component.notification.NotificationVariant.SUCCESS);
			this.afterGenerate.run();
		}
		catch (RuntimeException ex) {
			Notification.show("Download failed: " + ex.getMessage())
				.addThemeVariants(com.vaadin.flow.component.notification.NotificationVariant.ERROR);
		}
	}

	public void explore() {
		if (!this.formValid.getAsBoolean()) {
			return;
		}
		try {
			var files = this.service.explore(this.model);
			new ExploreDialog(files).open();
		}
		catch (RuntimeException ex) {
			Notification.show("Explore failed: " + ex.getMessage())
				.addThemeVariants(com.vaadin.flow.component.notification.NotificationVariant.ERROR);
		}
	}

	private static String filenameFor(InitializrFormModel model) {
		String artifact = (model.getArtifactId() != null && !model.getArtifactId().isBlank()) ? model.getArtifactId()
				: "demo";
		return artifact + ".zip";
	}

}
