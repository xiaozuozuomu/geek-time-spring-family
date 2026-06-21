package io.github.shaw.service;

import io.github.shaw.model.Coffee;
import io.github.shaw.model.CoffeeOrder;
import io.github.shaw.model.OrderState;
import io.github.shaw.repository.CoffeeOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Arrays;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
@CacheConfig(cacheNames = "coffeeOrder")
public class CoffeeOrderService {
	private final CoffeeOrderRepository coffeeOrderRepository;

	public CoffeeOrder createOrder(String customer, Coffee... coffees) {
		CoffeeOrder order = CoffeeOrder.builder()
				.customer(customer)
				.items(Arrays.asList(coffees))
				.state(OrderState.INIT)
				.build();
		order = this.coffeeOrderRepository.save(order);
		log.info("Init Order: {}", order);
		return order;
	}

	public boolean updateState(CoffeeOrder order, OrderState state) {
		if (state.compareTo(order.getState()) <= 0) {
			log.warn("Wrong State Order: {},{}", state, order.getState());
			return false;
		}
		order.setState(state);
		this.coffeeOrderRepository.save(order);
		log.info("Update Order: {}", order);
		return true;
	}

	@Cacheable
	public CoffeeOrder get(final Long id) {
		return this.coffeeOrderRepository.getById(id);
	}
}
