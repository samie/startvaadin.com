package {{package}};

import java.util.HashSet;
import java.util.Set;

import com.vaadin.browserless.BrowserlessApplicationContext;
import com.vaadin.browserless.BrowserlessUIContext;
import com.vaadin.browserless.SpringBrowserlessApplicationContext;
import com.vaadin.flow.component.checkbox.Switch;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Code;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.ListItem;
import com.vaadin.flow.component.html.Pre;
import com.vaadin.flow.component.tabs.TabSheet;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.Platform;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class WidgetSinkTest {

	@Autowired
	private ApplicationContext applicationContext;

	private BrowserlessApplicationContext app;

	private BrowserlessUIContext window;

	@BeforeEach
	void openWindow() {
		this.app = SpringBrowserlessApplicationContext.create(this.applicationContext, HomeView.class);
		this.window = this.app.newUser().newWindow();
	}

	@AfterEach
	void close() {
		this.app.close();
	}

	private String heading() {
		return this.window.find(H1.class).single().getElement().getTextRecursively();
	}

	@Test
	void everySampleOpensUnderItsOwnTitle() {
		Set<String> paths = new HashSet<>();
		for (Catalog.Entry entry : Catalog.samples()) {
			String path = "components/" + entry.topic().id() + "/" + entry.id();
			assertTrue(paths.add(path), "two samples share " + path);
			this.window.navigate(path, SampleView.class);
			assertEquals(entry.topic().title() + ": " + entry.title(), heading());
		}
	}

	@Test
	void everySampleHasADescriptionAndKnownRelatedSamples() {
		for (Catalog.Entry entry : Catalog.samples()) {
			assertFalse(entry.info().description().isBlank(), entry.type().getSimpleName());
			Catalog.related(entry).forEach((related) -> assertTrue(Catalog.samples().contains(related)));
		}
	}

	@Test
	void sourceTabShowsTheSampleCode() {
		this.window.navigate("components/button/variants", SampleView.class);
		this.window.find(TabSheet.class).single().setSelectedIndex(1);

		String code = this.window.find(Pre.class).single().getElement().getTextRecursively();
		assertTrue(code.startsWith("public class ButtonVariants"), code);
		assertTrue(code.contains("new Button(\"Save\""), code);
		assertFalse(code.contains("@Sample"), "the catalog's annotation is not part of the code to copy");
	}

	@Test
	void showImportsShowsTheWholeFile() {
		this.window.navigate("components/button/variants", SampleView.class);
		this.window.find(TabSheet.class).single().setSelectedIndex(1);
		this.window.test(this.window.find(Switch.class).withLabel("Show imports").single()).click();

		String code = this.window.find(Pre.class).single().getElement().getTextRecursively();
		assertTrue(code.startsWith("package "), code);
		assertTrue(code.contains("import com.vaadin.flow.component.button.Button;"), code);
	}

	@Test
	void relatedLinkLeadsToTheOtherSampleWhichLinksBack() {
		this.window.navigate("components/text-field/value-change-mode", SampleView.class);
		this.window.test(this.window.find(RouterLink.class).withText("Grid: Sorting and filtering").single()).click();

		assertEquals("Grid: Sorting and filtering", heading());
		assertTrue(this.window.find(RouterLink.class).withText("Text Field: Value change modes").exists());
	}

	@Test
	void nextSampleFollowsTheCatalogOrder() {
		this.window.navigate("components/button/shortcuts", SampleView.class);
		this.window.findButton().withAriaLabel("Next sample").click();

		assertEquals("Menu Bar: Basics", heading());
	}

	@Test
	@SuppressWarnings("unchecked")
	void searchingOpensTheChosenSample() {
		ComboBox<Catalog.Entry> search = this.window.find(ComboBox.class).withAriaLabel("Search samples").single();
		this.window.test(search).selectItem("Grid: Lazy data");

		assertEquals("Grid: Lazy data", heading());
	}

	@Test
	void aSampleShowsWhatItsListenersHeardInItsEventLog() {
		this.window.navigate("components/button/variants", SampleView.class);
		this.window.findButton().withText("Save").click();

		assertTrue(this.window.find(ListItem.class)
			.withCondition((item) -> item.getElement().getTextRecursively().endsWith("Saved"))
			.exists());
		assertFalse(this.window.findNotification().exists(), "samples log events instead of showing toasts");
	}

	@Test
	void searchFindsSamplesByJavaClassName() {
		assertTrue(Catalog.samples().stream()
			.filter((entry) -> entry.matches("IntegerRangeSlider"))
			.allMatch((entry) -> entry.topic() == Topic.SLIDER));
		assertTrue(Catalog.samples().stream().anyMatch((entry) -> entry.matches("integerrangeslider")));
	}

	@Test
	void aSamplePageNamesItsJavaClassAndTag() {
		this.window.navigate("components/grid/renderers", SampleView.class);

		assertTrue(this.window.find(Code.class).withText("com.vaadin.flow.component.grid.Grid").exists());
		assertTrue(this.window.find(Code.class).withText("<vaadin-grid>").exists());
	}

	@Test
	void theLogoShowsTheVaadinVersionTheAppRunsOn() {
		String version = Platform.getVaadinVersion().orElseThrow();
		RouterLink logo = this.window.find(RouterLink.class)
			.withCondition((link) -> link.getElement().getTextRecursively().startsWith("Widget Sink"))
			.single();

		assertEquals("Widget Sink" + version, logo.getElement().getTextRecursively());
	}

	@Test
	@SuppressWarnings("unchecked")
	void listModeShowsEveryComponent() {
		this.window.navigate("?view=list", HomeView.class);

		Grid<Topic> list = this.window.find(Grid.class).single();
		assertEquals(Topic.values().length, this.window.test(list).size());
	}

}
