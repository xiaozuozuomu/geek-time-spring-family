package io.github.shaw;

import io.github.shaw.model.Coffee;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.Banner;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Indexed;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;
import java.net.URI;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@EnableAutoConfiguration
@Configuration
@ComponentScan(basePackages = {"io.github.shaw"})
@Slf4j
@Indexed
public class SimpleRestTemplateDemoApplication implements ApplicationRunner {
	@Autowired
	private RestTemplate restTemplate;

	public static void main(String[] args) {
		new SpringApplicationBuilder(SimpleRestTemplateDemoApplication.class)
				.bannerMode(Banner.Mode.OFF)
				.web(WebApplicationType.NONE)
				.run(args);
	}

	@ConditionalOnMissingBean
	@Lazy
	@Bean
	public RestTemplate restTemplate(RestTemplateBuilder restTemplateBuilder) {
		return restTemplateBuilder.build();
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		URI uri = UriComponentsBuilder
				.fromUriString("http://localhost:8080/coffe/{id}")
				.encode()
				.build(1);
		ResponseEntity<Coffee> responseEntity = this.restTemplate.getForEntity(uri, Coffee.class);
		log.info("Response Status Code: {},Response Headers: {}", responseEntity.getStatusCode(), responseEntity.getHeaders());
		log.info("Coffee: {}", responseEntity.getBody());

		String coffeeUri = "http://localhost:8080/coffee/";
		Coffee request = Coffee.builder()
				.name("Americano")
				.price(BigDecimal.valueOf(25.00))
				.build();
		final Coffee response = this.restTemplate.postForObject(coffeeUri, request, Coffee.class);
		log.info("New Coffee: {}.", response);

		String json = this.restTemplate.getForObject(coffeeUri, String.class);
		log.info("JSON String: {}.", json);
	}
}
