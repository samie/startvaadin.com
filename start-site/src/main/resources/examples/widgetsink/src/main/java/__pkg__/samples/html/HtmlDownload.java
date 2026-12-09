package {{package}}.samples.html;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.server.streams.DownloadHandler;
import com.vaadin.flow.server.streams.DownloadResponse;

import {{package}}.Sample;

@Sample(title = "Links and downloads", description = """
		An `Anchor` is a link. Given a `DownloadHandler` instead of a URL, it serves a file \
		that the server makes at the moment of the click.""")
public class HtmlDownload extends Composite<Div> {

	public HtmlDownload() {
		Anchor docs = new Anchor("https://vaadin.com/docs", "Vaadin documentation");
		docs.setTarget("_blank");

		Anchor download = new Anchor(DownloadHandler.fromInputStream((event) -> {
			byte[] csv = ("name,downloaded\nreport," + LocalDateTime.now() + "\n").getBytes(StandardCharsets.UTF_8);
			return new DownloadResponse(new ByteArrayInputStream(csv), "report.csv", "text/csv", csv.length);
		}), "");
		download.add(VaadinIcon.DOWNLOAD.create(), new Text(" Download report.csv"));

		getContent().addClassName("links");
		getContent().add(docs, download);
	}

}
