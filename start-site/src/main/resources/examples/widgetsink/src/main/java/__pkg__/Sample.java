package {{package}};

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.vaadin.flow.component.Component;

/**
 * Describes a sample class for the catalog: its title, a description in Markdown, and
 * the samples it relates to. Related samples are class literals, so a broken link fails
 * to compile, and each link shows on both samples.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Sample {

	String title();

	String description();

	Class<? extends Component>[] related() default {};

}
