package io.github.shaw;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AdviceMode;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.Optional;

/**
 * Spring Boot 应用程序启动类.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@SpringBootApplication
@EnableTransactionManagement(proxyTargetClass = true, mode = AdviceMode.PROXY)
@Slf4j
@EnableAspectJAutoProxy(proxyTargetClass = true)
@RequiredArgsConstructor
public class DeclarativeTransactionDemo implements CommandLineRunner {
	private final FooService fooService;
	private final JdbcTemplate jdbcTemplate;

	public static void main(String[] args) {
		SpringApplication.run(DeclarativeTransactionDemo.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		this.fooService.insertRecord();
		log.info("AAA: {}", this.countAAA());
		try {
			this.fooService.insertRecordThenRollback();
		} catch (Exception e) {
			log.info("BBB:{}", this.countBBB());
		}

		try {
			this.fooService.invokeInsertRecordThenRollback();
		} catch (Exception e) {
			log.info("BBB:{}", this.countBBB());
		}
	}

	private Long countAAA() {
		return Optional.ofNullable(this.jdbcTemplate.queryForObject("SELECT COUNT(*) FROM FOO WHERE BAR = 'AAA'", Long.class))
				.orElse(0L);
	}

	private Long countBBB() {
		return Optional.ofNullable(this.jdbcTemplate.queryForObject("SELECT COUNT(*) FROM FOO WHERE BAR = 'BBB'", Long.class))
				.orElse(0L);
	}
}
