package io.github.shaw;

import lombok.RequiredArgsConstructor;
import org.springframework.aop.framework.AopContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class FooServiceImpl implements FooService {
	private final JdbcTemplate jdbcTemplate;
	@Resource
	private FooService fooService;

	@Override
	@Transactional
	public void insertRecord() {
		this.jdbcTemplate.execute("INSERT INTO FOO(BAR) VALUES ('AAA')");
	}

	@Override
	@Transactional(rollbackFor = RollbackException.class)
	public void insertRecordThenRollback() {
		this.jdbcTemplate.execute("INSERT INTO FOO(BAR) VALUES ('BBB')");
		throw new RollbackException();
	}

	@Override
	public void invokeInsertRecordThenRollback() {
		// this.insertRecordThenRollback();

		// ((FooService) AopContext.currentProxy()).insertRecordThenRollback();
		// this.fooService.insertRecordThenRollback();
	}
}
