package io.github.shaw;

import io.github.shaw.controller.HandlerPerformanceInterceptor;
import io.github.shaw.service.CoffeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;
import java.util.TimeZone;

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
public class SpringBucksApplication /*implements CommandLineRunner*/ implements WebMvcConfigurer {
	@Autowired
	private CoffeeService coffeeService;

	public static void main(String[] args) {
		SpringApplication.run(SpringBucksApplication.class, args);
	}

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(new HandlerPerformanceInterceptor())
				.addPathPatterns(List.of("/coffee/**", "/order/**"));
	}

	@Bean
	public Jackson2ObjectMapperBuilderCustomizer jacksonBuilderCustomizer() {
		return builder -> {
			builder.indentOutput(true);
			builder.timeZone(TimeZone.getTimeZone("Asia/Shanghai"));
		};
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
