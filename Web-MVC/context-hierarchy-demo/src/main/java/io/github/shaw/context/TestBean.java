package io.github.shaw.context;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Test Bean.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Slf4j
@RequiredArgsConstructor
public class TestBean {
	private final String context;

	public void hello() {
		log.info("hello: {}.", this.context);
	}
}
