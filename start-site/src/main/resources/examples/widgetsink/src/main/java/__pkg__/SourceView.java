package {{package}};

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Switch;
import com.vaadin.flow.component.dependency.JavaScript;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Pre;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;

/**
 * A class's own source code, highlighted, ready to copy. By default it starts at the
 * class declaration, without the package, the imports and the catalog's {@link Sample}
 * annotation. In development the source is read from src/main/java, so edits show at
 * once; in the packaged app from the copy that start.vaadin put in
 * src/main/resources/sources. source-copy.js does the copying in the browser.
 */
@JavaScript("context://source-copy.js")
public class SourceView extends Div {

	private static final Pattern TOKENS = Pattern.compile("(?<comment>//[^\\n]*|/\\*(?s:.*?)\\*/)"
			+ "|(?<string>\"\"\"(?s:.*?)\"\"\"|\"(?:\\\\.|[^\"\\\\\\n])*\"|'(?:\\\\.|[^'\\\\])*')"
			+ "|(?<annotation>@\\w+)|(?<number>\\b\\d[\\d_]*(?:\\.\\d+)?[lLfFdD]?\\b)"
			+ "|(?<keyword>\\b(?:abstract|boolean|break|case|catch|char|class|continue|default|do|double|else|enum"
			+ "|extends|false|final|finally|float|for|if|implements|import|instanceof|int|interface|long|new|null"
			+ "|package|private|protected|public|record|return|short|static|super|switch|this|throw|throws|true"
			+ "|try|var|void|while|yield)\\b)");

	public SourceView(Class<?> type) {
		String source = read(type);
		Pre code = new Pre();
		code.addClassName("source");
		highlight(code, classOnly(source));

		Switch imports = new Switch("Show imports");
		imports.addValueChangeListener((event) -> highlight(code, event.getValue() ? source : classOnly(source)));

		Button copy = new Button("Copy", VaadinIcon.COPY_O.create());
		copy.addThemeVariants(ButtonVariant.TERTIARY);
		copy.addClassName("copy-source");
		copy.addClickListener((event) -> copy.setText("Copied"));

		Div toolbar = new Div(imports, copy);
		toolbar.addClassName("source-toolbar");
		addClassName("source-view");
		add(toolbar, code);
	}

	static String read(Class<?> type) {
		String file = type.getName().replace('.', '/') + ".java";
		try {
			Path project = Path.of("src/main/java", file);
			if (Files.isReadable(project)) {
				return Files.readString(project);
			}
			try (InputStream copy = type.getResourceAsStream("/sources/" + file)) {
				return (copy != null) ? new String(copy.readAllBytes(), StandardCharsets.UTF_8)
						: "// No source found for " + file;
			}
		}
		catch (IOException ex) {
			throw new UncheckedIOException(ex);
		}
	}

	/** The class as a user would paste it: from its declaration on. */
	static String classOnly(String source) {
		Matcher declaration = Pattern.compile("^public (?:final )?(?:class|record|enum|interface) ", Pattern.MULTILINE)
			.matcher(source);
		return (declaration.find() ? source.substring(declaration.start()) : source).strip();
	}

	private static void highlight(Pre code, String source) {
		code.removeAll();
		Matcher token = TOKENS.matcher(source);
		int last = 0;
		while (token.find()) {
			if (token.start() > last) {
				code.add(new Text(source.substring(last, token.start())));
			}
			Span span = new Span(token.group());
			span.addClassName("tok-" + kind(token));
			code.add(span);
			last = token.end();
		}
		code.add(new Text(source.substring(last)));
	}

	private static String kind(Matcher token) {
		for (String kind : new String[] { "comment", "string", "annotation", "number" }) {
			if (token.group(kind) != null) {
				return kind;
			}
		}
		return "keyword";
	}

}
