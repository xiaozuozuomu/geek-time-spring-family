package io.github.shaw.configuration;

import io.github.shaw.aspect.FooAspect;
import io.github.shaw.context.TestBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration Of Aspect.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Configuration
public class AspectConfiguration {
	@Bean
	public TestBean testBeanX() {
		return new TestBean("foo");
	}

	@Bean
	public TestBean testBeanY() {
		return new TestBean("foo");
	}

	@Bean
	public FooAspect fooAspect() {
		return new FooAspect();
	}
}
