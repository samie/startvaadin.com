package {{package}}.samples.upload;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.server.streams.UploadHandler;

import {{package}}.EventLog;
import {{package}}.Sample;

@Sample(title = "File limits", description = """
		Limit the number of files, their size and their type. The browser rejects a file \
		that breaks a limit before it is sent, and the rejected listener tells the user why.""")
public class UploadFileLimits extends Composite<Div> {

	private final EventLog events = new EventLog();

	public UploadFileLimits() {
		Upload upload = new Upload();
		upload.setUploadHandler(UploadHandler.inMemory((metadata, bytes) -> {
		}));
		upload.setMaxFiles(2);
		upload.setMaxFileSize(1024 * 1024);
		upload.setAcceptedFileTypes("image/png", ".png", "image/jpeg", ".jpg");
		upload.addFileRejectedListener((event) -> this.events.add(event.getFileName() + ": " + event.getErrorMessage()));

		getContent().add(upload, this.events);
	}

}
