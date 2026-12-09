package {{package}}.samples.upload;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.server.streams.UploadHandler;

import {{package}}.Sample;
import {{package}}.samples.html.HtmlDownload;

@Sample(title = "Basics", description = """
		Drop files on the upload or pick them with the button. An in-memory upload handler \
		gets each file's metadata and bytes on the server, on the UI thread, so it can \
		update the UI directly; a large file would go to `UploadHandler.toTempFile` instead.""", related = HtmlDownload.class)
public class UploadBasics extends Composite<Div> {

	public UploadBasics() {
		VerticalLayout layout = new VerticalLayout();
		Span received = new Span("No files yet");
		Upload upload = new Upload(UploadHandler.inMemory((metadata, bytes) -> received
			.setText("Received " + metadata.fileName() + ", " + bytes.length + " bytes")));

		layout.setPadding(false);
		layout.add(upload, received);

		getContent().add(layout);
	}

}
