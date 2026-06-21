package io.github.shaw;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.annotation.Resource;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@SpringBootTest
class ErrorCodeDemoApplicationTests {
	@Resource
	private JdbcTemplate jdbcTemplate;

	@Test
	void testCustomDuplicateKeyException() {
		this.jdbcTemplate.execute("INSERT INTO FOO(ID,BAR) VALUES(1,'a')");
		Assertions.assertThrows(DuplicateKeyException.class, () -> this.jdbcTemplate.execute("INSERT INTO FOO(ID,BAR) VALUES(1,'b')"));
	}
}
