package io.github.shaw;

import io.github.shaw.model.Coffee;
import io.github.shaw.repository.CoffeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.joda.money.CurrencyUnit;
import org.joda.money.Money;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Locale;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@MapperScan(basePackages = "io.github.shaw.repository")
@SpringBootApplication
@EnableTransactionManagement(proxyTargetClass = true)
@EnableAspectJAutoProxy(proxyTargetClass = true)
@Slf4j
public class MybatisDemoApplication implements CommandLineRunner {
	@Resource
	private CoffeeRepository coffeeRepository;
	public static void main(String[] args) {
		SpringApplication.run(MybatisDemoApplication.class, args);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void run(String... args) throws Exception {
		Coffee espresso = Coffee.builder()
				.name("espresso")
				.price(Money.of(CurrencyUnit.of(Locale.CHINA), 20.0))
				.build();
		long id = this.coffeeRepository.save(espresso);
		log.info("Save {} Coffee: {}", id, espresso);

		Coffee latte = Coffee.builder()
				.name("latte")
				.price(Money.of(CurrencyUnit.of(Locale.CHINA), 30.0))
				.build();
		id = this.coffeeRepository.save(latte);
		log.info("Save {} Coffee: {}", id, latte);

		latte = this.coffeeRepository.findById(id);
		log.info("Find Coffee: {}", latte);
	}
}
