package io.github.shaw;

import io.github.shaw.service.CoffeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@SpringBootApplication
@EnableCaching(proxyTargetClass = true)
@EnableJpaRepositories
@EnableAspectJAutoProxy(proxyTargetClass = true)
@EnableTransactionManagement(proxyTargetClass = true)
@Slf4j
public class SpringBucksApplication /*implements CommandLineRunner*/ {
	@Autowired
	private CoffeeService coffeeService;

	public static void main(String[] args) {
		SpringApplication.run(SpringBucksApplication.class, args);
	}
	//
	// @Override
	// public void run(String... args) throws Exception {
	// 	log.info("Count: {}", this.coffeeService.findAll().size());
	// 	for (int i = 0; i < 10; i++) {
	// 		log.info("Reload form cache.");
	// 		this.coffeeService.findAll();
	// 	}
	// 	this.coffeeService.reloadCoffee();
	// 	log.info("Reading after refresh.");
	// 	this.coffeeService.findAll().forEach(c -> log.info("Coffee: {}", c.getName()));
	// }
}
