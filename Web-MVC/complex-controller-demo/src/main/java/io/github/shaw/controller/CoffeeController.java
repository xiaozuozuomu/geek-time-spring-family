package io.github.shaw.controller;

import io.github.shaw.model.Coffee;
import io.github.shaw.service.CoffeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * {@code Controller} of Coffee.
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Controller
@RequestMapping("/coffee")
@RequiredArgsConstructor
public class CoffeeController {
	private final HttpSession session;
	private final HttpServletRequest request;
	private final HttpServletResponse response;
	private final CoffeeService coffeeService;

	@GetMapping(path = "/", params = "!name")
	@ResponseBody
	public List<Coffee> coffees() {
		return this.coffeeService.findAll();
	}

	@RequestMapping(path = "/{id}", method = RequestMethod.GET, produces = {MediaType.APPLICATION_JSON_VALUE})
	@ResponseBody
	public Coffee getById(@PathVariable Long id) {
		return this.coffeeService.getCoffee(id);
	}

	@GetMapping(path = "/", params = "name")
	@ResponseBody
	public Coffee getByName(@RequestParam String name) {
		return this.coffeeService.getCoffee(name);
	}
}
