package io.github.shaw.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;

/**
 * Application Context(Parent Context) {@code Aspect}.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Aspect
@Slf4j
public class FooAspect {
	@AfterReturning("bean(testBean)")
	public void printAfter() {
		log.info("After hello().");
	}
}
