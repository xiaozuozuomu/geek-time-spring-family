package io.github.shaw;

import lombok.Builder;
import lombok.Data;

/**
 * Entity Of Foo.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Data
@Builder
public class Foo {
	private Long id;
	private String bar;
}
