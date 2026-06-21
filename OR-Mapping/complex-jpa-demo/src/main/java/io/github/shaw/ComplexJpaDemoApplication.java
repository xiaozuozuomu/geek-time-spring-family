package io.github.shaw;

import io.github.shaw.model.Coffee;
import io.github.shaw.model.CoffeeOrder;
import io.github.shaw.model.OrderState;
import io.github.shaw.repository.CoffeeOrderRepository;
import io.github.shaw.repository.CoffeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.joda.money.CurrencyUnit;
import org.joda.money.Money;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Spring Boot 应用程序启动类.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@SpringBootApplication
@EnableJpaRepositories
@EnableTransactionManagement(proxyTargetClass = true)
@EnableAspectJAutoProxy(proxyTargetClass = true)
@Slf4j
public class ComplexJpaDemoApplication implements CommandLineRunner {
	@Resource
	private CoffeeRepository coffeeRepository;
	@Resource
	private CoffeeOrderRepository coffeeOrderRepository;

	public static void main(String[] args) {
		SpringApplication.run(ComplexJpaDemoApplication.class, args);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void run(String... args) throws Exception {
		this.initOrders();
		this.findOrders();
	}

	private void initOrders() {
		Coffee espresso = Coffee.builder()
				.name("espresso")
				.price(Money.of(CurrencyUnit.of(Locale.CHINA), 20.0))
				.build();
		this.coffeeRepository.save(espresso);
		log.info("Coffee: {}", espresso);

		Coffee latte = Coffee.builder()
				.name("latte")
				.price(Money.of(CurrencyUnit.of(Locale.CHINA), 30.0))
				.build();
		this.coffeeRepository.save(latte);
		log.info("Coffee: {}", latte);

		CoffeeOrder order = CoffeeOrder.builder()
				.customer("Li lei")
				.items(List.of(espresso))
				.state(OrderState.INIT)
				.build();
		this.coffeeOrderRepository.save(order);
		log.info("Order: {}", order);

		order = CoffeeOrder.builder()
				.customer("Li lei")
				.items(List.of(espresso, latte))
				.state(OrderState.INIT)
				.build();
		this.coffeeOrderRepository.save(order);
		log.info("Order: {}", order);
	}

	private void findOrders() {
		this.coffeeRepository.findAll(Sort.by(Sort.Direction.DESC, "id"))
				.forEach(coffee -> log.info("Loading: {}", coffee));

		List<CoffeeOrder> list = this.coffeeOrderRepository.findTop3ByOrderByUpdateTimeDescIdAsc();
		log.info("findTop3ByOrderByUpdateTimeDescIdAsc: {}", this.getJoinId(list));

		list = this.coffeeOrderRepository.findByCustomerOrderById("Li lei");
		log.info("findByCustomerOrderById: {}", this.getJoinId(list));

		for (CoffeeOrder order : list) {
			log.info("Order: {}", order.getId());
			order.getItems().forEach(item -> log.info("Item: {}", item));
		}

		list = this.coffeeOrderRepository.findByItems_Name("latte");
		log.info("findByItems_Name: {}", getJoinId(list));
	}

	private String getJoinId(List<CoffeeOrder> coffeeOrders) {
		return coffeeOrders.stream().map(CoffeeOrder::getId)
				.map(String::valueOf)
				.collect(Collectors.joining(","));
	}
}
