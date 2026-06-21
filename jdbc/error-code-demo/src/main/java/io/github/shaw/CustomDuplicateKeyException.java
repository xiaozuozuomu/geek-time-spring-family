package io.github.shaw;

import org.springframework.dao.DuplicateKeyException;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
public class CustomDuplicateKeyException extends DuplicateKeyException {
	public CustomDuplicateKeyException(String msg) {
		super(msg);
	}

	public CustomDuplicateKeyException(String msg, Throwable cause) {
		super(msg, cause);
	}
}
