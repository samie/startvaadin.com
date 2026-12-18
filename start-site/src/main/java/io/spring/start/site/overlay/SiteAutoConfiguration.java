/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.overlay;

import io.spring.initializr.metadata.InitializrMetadataProvider;
import io.spring.start.site.stats.JvmMetrics;
import io.spring.start.site.stats.StatisticsService;
import io.spring.start.site.ui.ArrivalStatisticsInitListener;
import io.spring.start.site.ui.InitializrUiService;
import io.spring.start.site.ui.NotFoundStatusInitListener;
import io.spring.start.site.ui.Preferences;
import io.spring.start.site.ui.SocialMetaInitListener;
import io.spring.start.site.ui.examples.TemplateLinkController;
import io.spring.start.site.web.LegacyUiRedirectFilter;
import io.spring.start.site.web.RootForwardingFilter;
import tools.jackson.databind.json.JsonMapper;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;

/**
 * The beans of the Vaadin site. Registered as an auto-configuration (see
 * {@code META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports})
 * rather than in the upstream {@code StartApplication}, so that class stays untouched.
 *
 * @author Sami Ekblad
 */
@AutoConfiguration
@EnableConfigurationProperties(SiteProperties.class)
public class SiteAutoConfiguration {

	@Bean
	InitializrUiService initializrUiService(InitializrMetadataProvider metadataProvider,
			ApplicationContext applicationContext) {
		return new InitializrUiService(metadataProvider, applicationContext);
	}

	@Bean
	TemplateLinkController templateLinkController() {
		return new TemplateLinkController();
	}

	@Bean
	Preferences preferences(JsonMapper jsonMapper) {
		return new Preferences(jsonMapper);
	}

	@Bean
	StatisticsService statisticsService(JsonMapper jsonMapper, SiteProperties properties) {
		return new StatisticsService(jsonMapper, properties.getStatistics().getFile());
	}

	@Bean
	JvmMetrics jvmMetrics() {
		return new JvmMetrics();
	}

	@Bean
	FilterRegistrationBean<RootForwardingFilter> rootForwardingFilter() {
		FilterRegistrationBean<RootForwardingFilter> registration = new FilterRegistrationBean<>(
				new RootForwardingFilter());
		registration.addUrlPatterns("/*");
		registration.setOrder(Ordered.HIGHEST_PRECEDENCE);
		return registration;
	}

	@Bean
	FilterRegistrationBean<LegacyUiRedirectFilter> legacyUiRedirectFilter() {
		FilterRegistrationBean<LegacyUiRedirectFilter> registration = new FilterRegistrationBean<>(
				new LegacyUiRedirectFilter());
		registration.addUrlPatterns("/ui", "/ui/*");
		registration.setOrder(Ordered.HIGHEST_PRECEDENCE);
		return registration;
	}

	@Bean
	NotFoundStatusInitListener notFoundStatusInitListener() {
		return new NotFoundStatusInitListener();
	}

	@Bean
	SocialMetaInitListener socialMetaInitListener(SiteProperties properties) {
		return new SocialMetaInitListener(properties);
	}

	@Bean
	ArrivalStatisticsInitListener arrivalStatisticsInitListener(StatisticsService statisticsService) {
		return new ArrivalStatisticsInitListener(statisticsService);
	}

}
