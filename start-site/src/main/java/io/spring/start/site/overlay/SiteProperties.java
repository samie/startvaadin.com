/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.overlay;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration properties of the Vaadin site. They share the {@code application} prefix
 * with the upstream {@code StartConfigurationProperties} but live in a class of their
 * own, so the upstream class stays untouched.
 *
 * @author Sami Ekblad
 */
@ConfigurationProperties(prefix = "application")
public class SiteProperties {

	/**
	 * Configuration for the usage statistics page.
	 */
	private final Statistics statistics = new Statistics();

	/**
	 * Public base URL of the deployed site, used to build absolute canonical, Open Graph
	 * and Twitter URLs for social sharing and SEO. A trailing slash is ignored.
	 */
	private String publicUrl = "https://pro.startvaadin.com";

	public Statistics getStatistics() {
		return this.statistics;
	}

	public String getPublicUrl() {
		return this.publicUrl;
	}

	public void setPublicUrl(String publicUrl) {
		this.publicUrl = publicUrl;
	}

	public static class Statistics {

		/**
		 * File used to persist usage counters so they survive restarts. If not set,
		 * counters are kept in memory only and reset on restart. Production deployments
		 * should point this at durable storage.
		 */
		private String file;

		/**
		 * How often (in seconds) the statistics page polls for fresh numbers.
		 */
		private int pollIntervalSeconds = 10;

		public String getFile() {
			return this.file;
		}

		public void setFile(String file) {
			this.file = file;
		}

		public int getPollIntervalSeconds() {
			return this.pollIntervalSeconds;
		}

		public void setPollIntervalSeconds(int pollIntervalSeconds) {
			this.pollIntervalSeconds = pollIntervalSeconds;
		}

	}

}
