package io.github.shaw.controller;

import io.github.shaw.controller.request.CoffeeOrderRequest;
import io.github.shaw.model.Coffee;
import io.github.shaw.model.CoffeeOrder;
import io.github.shaw.service.CoffeeOrderService;
import io.github.shaw.service.CoffeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * {@code Controller} of CoffeeOrder.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@RestController
@RequestMapping(path = "/coffee-order")
@Slf4j
@RequiredArgsConstructor
public class CoffeeOrderController {
	private final HttpSession session;
	private final HttpServletRequest request;
	private final HttpServletResponse response;
	private final CoffeeService coffeeService;
	private final CoffeeOrderService coffeeOrderService;

	@PostMapping(path = "/", consumes = {MediaType.APPLICATION_JSON_VALUE},
			produces = {MediaType.APPLICATION_JSON_VALUE})
	@ResponseStatus(code = HttpStatus.CREATED)
	public CoffeeOrder create(@Validated @RequestBody CoffeeOrderRequest coffeeOrderRequest) {
		log.info("Received new order: {}.", coffeeOrderRequest);
		List<String> items = coffeeOrderRequest.getItems();
		Coffee[] coffees = this.coffeeService.getCoffeeByName(items).toArray(new Coffee[]{});
		return this.coffeeOrderService.createOrder(coffeeOrderRequest.getCustomer(), coffees);
	}

	@GetMapping(path = "/{id}")
	public CoffeeOrder getOrder(@PathVariable Long id) {
		return this.coffeeOrderService.get(id);
	}
}
