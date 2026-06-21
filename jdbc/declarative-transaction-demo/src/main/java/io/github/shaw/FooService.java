package io.github.shaw;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
public interface FooService {
	void insertRecord();
	void insertRecordThenRollback();
	void invokeInsertRecordThenRollback();
}
