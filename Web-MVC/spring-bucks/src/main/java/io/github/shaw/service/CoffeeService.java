package io.github.shaw.service;

import io.github.shaw.model.Coffee;
import io.github.shaw.repository.CoffeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.joda.money.Money;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

import static org.springframework.data.domain.ExampleMatcher.GenericPropertyMatchers.exact;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Service
@Slf4j
@CacheConfig(cacheNames = "coffee")
@RequiredArgsConstructor
public class CoffeeService {
	private final CoffeeRepository coffeeRepository;

	@Cacheable
	public List<Coffee> findAll() {
		return this.coffeeRepository.findAll();
	}

	@CacheEvict
	public void reloadCoffee() {

	}

	public Optional<Coffee> findOneCoffee(String name) {
		ExampleMatcher matcher = ExampleMatcher.matching()
				.withMatcher("name", exact().ignoreCase());
		Optional<Coffee> coffeeOptional = this.coffeeRepository.findOne(Example.of(Coffee.builder().name(name).build(), matcher));
		log.info("Coffee Found: {}", coffeeOptional);
		return coffeeOptional;
	}

	public List<Coffee> getCoffeeByName(List<String> names) {
		return coffeeRepository.findByNameInOrderById(names);
	}

	@Cacheable
	public Coffee getCoffee(final Long id) {
		return this.coffeeRepository.findById(id).orElse(null);
	}

	@Cacheable
	public Coffee getCoffee(final String name) {
		return this.coffeeRepository.findByName(name);
	}

	@CacheEvict
	public Coffee saveCoffee(String name, Money price) {
		return this.coffeeRepository.save(Coffee.builder().name(name).price(price).build());
	}
}
