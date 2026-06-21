package io.github.shaw;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.JdbcTemplateAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

/**
 * Spring Boot 应用程序启动类.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@SpringBootApplication(
		exclude = {
				DataSourceAutoConfiguration.class,
				DataSourceTransactionManagerAutoConfiguration.class,
				JdbcTemplateAutoConfiguration.class
		}
)
@Slf4j
public class MultiDataSourceApplication {
	public static void main(String[] args) {
		SpringApplication.run(MultiDataSourceApplication.class, args);
	}

	@Bean
	@ConfigurationProperties("foo.datasource")
	public DataSourceProperties fooDataSourceProperties() {
		return new DataSourceProperties();
	}

	@Bean
	public DataSource fooDataSource() {
		DataSourceProperties fooDataSourceProperties = this.fooDataSourceProperties();
		log.info("foo datasource: {}", fooDataSourceProperties.getUrl());
		return fooDataSourceProperties.initializeDataSourceBuilder().build();
	}

	@Bean
	@Autowired
	@Qualifier("fooDataSource")
	public PlatformTransactionManager fooTransactionManager(DataSource fooDataSource) {
		return new DataSourceTransactionManager(fooDataSource);
	}

	@Bean
	@ConfigurationProperties("bar.datasource")
	public DataSourceProperties barDataSourceProperties() {
		return new DataSourceProperties();
	}

	@Bean
	public DataSource barDataSource() {
		DataSourceProperties barDataSourceProperties = this.barDataSourceProperties();
		log.info("bar datasource: {}", barDataSourceProperties.getUrl());
		return barDataSourceProperties.initializeDataSourceBuilder().build();
	}

	@Bean
	@Autowired
	@Qualifier("barDataSource")
	public PlatformTransactionManager barTransactionManager(DataSource barDataSource) {
		return new DataSourceTransactionManager(barDataSource);
	}
}
