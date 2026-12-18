/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package io.spring.start.site.ui;

import java.util.Optional;

import com.vaadin.flow.router.RouteConfiguration;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

/**
 * Tests for {@link NotFoundStatusInitListener}.
 *
 * @author Sami Ekblad
 */
class NotFoundStatusInitListenerTests {

	private final RouteConfiguration routes = mock(RouteConfiguration.class);

	NotFoundStatusInitListenerTests() {
		given(this.routes.getRoute(anyString())).willReturn(Optional.empty());
		given(this.routes.getRoute("")).willReturn(Optional.of(MainView.class));
		given(this.routes.getRoute("statistics")).willReturn(Optional.of(StatisticsView.class));
	}

	@Test
	void rootAndViewsAreRoutes() {
		assertThat(NotFoundStatusInitListener.isRoute(this.routes, null)).isTrue();
		assertThat(NotFoundStatusInitListener.isRoute(this.routes, "/")).isTrue();
		assertThat(NotFoundStatusInitListener.isRoute(this.routes, "/statistics")).isTrue();
		assertThat(NotFoundStatusInitListener.isRoute(this.routes, "/statistics/")).isTrue();
	}

	@Test
	void unknownPathIsNotARoute() {
		assertThat(NotFoundStatusInitListener.isRoute(this.routes, "/nope")).isFalse();
	}

}
