package io.github.shaw;

import io.github.shaw.model.Coffee;
import io.github.shaw.model.CoffeeOrder;
import io.github.shaw.model.OrderState;
import io.github.shaw.repository.CoffeeRepository;
import io.github.shaw.service.CoffeeOrderService;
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

import java.util.Optional;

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
public class SpringBucksApplication implements CommandLineRunner {
	@Autowired
	private CoffeeService coffeeService;
	@Autowired
	private CoffeeOrderService orderService;
	@Autowired
	private CoffeeRepository coffeeRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringBucksApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		this.coffeeService.reloadCoffee();
		log.info("All Coffee: {}", this.coffeeRepository.findAll());

		Optional<Coffee> latte = this.coffeeService.findOneCoffee("Latte");
		if (latte.isPresent()) {
			CoffeeOrder order = this.orderService.createOrder("Li Lei", latte.get());
			log.info("Update INIT to PAID: {}", this.orderService.updateState(order, OrderState.PAID));
			log.info("Update PAID to INIT: {}", this.orderService.updateState(order, OrderState.INIT));
		}
	}
}
