package io.github;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallbackWithoutResult;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.Optional;

/**
 * Spring Boot 应用程序启动类.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@SpringBootApplication
@Slf4j
@RequiredArgsConstructor
public class ProgrammaticTransactionDemoApplication implements CommandLineRunner {
	private final TransactionTemplate transactionTemplate;
	private final JdbcTemplate jdbcTemplate;

	public static void main(String[] args) {
		SpringApplication.run(ProgrammaticTransactionDemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		log.info("COUNT BEFORE TRANSACTION: {}", this.getCount());
		this.transactionTemplate.execute(new TransactionCallbackWithoutResult() {
			@Override
			protected void doInTransactionWithoutResult(TransactionStatus status) {
				ProgrammaticTransactionDemoApplication.this.jdbcTemplate.execute("INSERT INTO FOO(ID,BAR) VALUES(1,'aaa')");
				log.info("COUNT IN TRANSACTION: {}", ProgrammaticTransactionDemoApplication.this.getCount());
				status.setRollbackOnly();
			}
		});
		log.info("COUNT AFTER TRANSACTION: {}", this.getCount());
	}

	private long getCount() {
		return Optional.ofNullable(this.jdbcTemplate.queryForObject("SELECT COUNT(*) FROM FOO", Long.class))
				.orElse(0L);
	}
}
