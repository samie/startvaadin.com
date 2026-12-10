/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.extension.properties;

import io.spring.initializr.generator.project.MutableProjectDescription;

/**
 * A project description that also carries the server port chosen in the UI, written to
 * the generated application properties as {@code server.port}.
 *
 * @author Sami Ekblad
 */
public class ServerPortProjectDescription extends MutableProjectDescription {

	private Integer serverPort;

	public ServerPortProjectDescription() {
	}

	protected ServerPortProjectDescription(ServerPortProjectDescription source) {
		super(source);
		this.serverPort = source.serverPort;
	}

	@Override
	public ServerPortProjectDescription createCopy() {
		return new ServerPortProjectDescription(this);
	}

	public Integer getServerPort() {
		return this.serverPort;
	}

	public void setServerPort(Integer serverPort) {
		this.serverPort = serverPort;
	}

}
