package io.github.shaw;

import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSourceUtils;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * {@code Repository} Of Foo.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Repository
@Slf4j
public class FooRepository {
	@Resource
	private JdbcTemplate jdbcTemplate;

	@Resource
	private SimpleJdbcInsert simpleJdbcInsert;

	@Resource
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	public void insertData() {
		List.of("b", "c").forEach(bar -> this.jdbcTemplate.update("INSERT INTO FOO (BAR) VALUES(?);", bar));

		Map<String, String> row = Map.of("BAR", "D");
		Number id = this.simpleJdbcInsert.executeAndReturnKey(row);
		log.info("id of d: {}", id.longValue());
	}

	public void listData() {
		log.info("Count: {}", this.jdbcTemplate.queryForObject("SELECT COUNT(*) FROM FOO", Long.class));

		List<String> bars = this.jdbcTemplate.queryForList("SELECT BAR FROM FOO", String.class);
		bars.forEach(bar -> log.info("Bar: {}", bar));

		List<Foo> foos = this.jdbcTemplate.query("SELECT * FROM FOO", (ResultSet rs, int rowNum) -> {
			return Foo.builder()
					.id(rs.getLong("id"))
					.bar(rs.getString("bar"))
					.build();
		});
		foos.forEach(foo -> log.info("Foo: {}", foo));
	}

	public void batchInsert() {
		this.jdbcTemplate.batchUpdate("INSERT INTO FOO(BAR) VALUES(?)", new BatchPreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement ps, int i) throws SQLException {
				ps.setString(1, "b-" + i);
			}

			@Override
			public int getBatchSize() {
				return 2;
			}
		});
		List<Foo> list = Lists.newArrayListWithCapacity(2);
		list.add(Foo.builder().id(100L).bar("b-100").build());
		list.add(Foo.builder().id(101L).bar("b-101").build());
		this.namedParameterJdbcTemplate.batchUpdate("INSERT INTO FOO(ID,BAR) VALUES(:id,:bar)",
				SqlParameterSourceUtils.createBatch(list));
	}
}
