package io.github.shaw.datasource;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.annotation.Resource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Spring Boot 应用程序启动类.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@SpringBootApplication
@Slf4j
public class DataSourceApplication implements CommandLineRunner {
	@Resource
	private DataSource dataSource;

	@Resource
	private JdbcTemplate jdbcTemplate;

	public static void main(String[] args) {
		SpringApplication.run(DataSourceApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		this.showConnection();
		this.showData();
	}

	private void showConnection() throws SQLException {
		log.info(this.dataSource.toString());
		final Connection connection = this.dataSource.getConnection();
		log.info(connection.toString());
		connection.close();
	}

	private void showData() {
		this.jdbcTemplate.queryForList("SELECT * FROM FOO")
				.forEach(row -> log.info(row.toString()));
	}
}
