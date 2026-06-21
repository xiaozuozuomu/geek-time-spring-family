package io.github.shaw.controller;

import com.google.common.collect.Lists;
import io.github.shaw.controller.request.NewCoffeeRequest;
import io.github.shaw.exception.FormValidationException;
import io.github.shaw.model.Coffee;
import io.github.shaw.service.CoffeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.joda.money.CurrencyUnit;
import org.joda.money.Money;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import javax.validation.ValidationException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * {@code Controller} of Coffee.
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Controller
@RequestMapping("/coffee")
@RequiredArgsConstructor
@Slf4j
public class CoffeeController {
	private final HttpSession session;
	private final HttpServletRequest request;
	private final HttpServletResponse response;
	private final CoffeeService coffeeService;

	@PostMapping(path = "/", consumes = {MediaType.APPLICATION_FORM_URLENCODED_VALUE})
	@ResponseBody
	@ResponseStatus(code = HttpStatus.CREATED)
	public Coffee addCoffee(@Valid NewCoffeeRequest newCoffeeRequest, BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			log.warn("Binding Errors: {}", bindingResult);
			throw new FormValidationException(bindingResult);
		}
		return this.coffeeService.saveCoffee(newCoffeeRequest.getName(), newCoffeeRequest.getPrice());
	}

	@PostMapping(path = "/", consumes = {MediaType.APPLICATION_JSON_VALUE})
	@ResponseBody
	@ResponseStatus(code = HttpStatus.CREATED)
	public Coffee addJsonCoffee(@Valid @RequestBody NewCoffeeRequest newCoffeeRequest, BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			log.warn("Binding Errors: {}", bindingResult);
			throw new ValidationException(bindingResult.toString());
		}
		return this.coffeeService.saveCoffee(newCoffeeRequest.getName(), newCoffeeRequest.getPrice());
	}

	// @PostMapping(path = "/", consumes = {MediaType.APPLICATION_FORM_URLENCODED_VALUE})
	// @ResponseBody
	// @ResponseStatus(code = HttpStatus.CREATED)
	// public Coffee addCoffeeWithoutBindingResult(@Valid NewCoffeeRequest newCoffeeRequest) {
	// 	return this.coffeeService.saveCoffee(newCoffeeRequest.getName(), newCoffeeRequest.getPrice());
	// }

	@PostMapping(path = "/", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
	@ResponseBody
	@ResponseStatus(code = HttpStatus.CREATED)
	public List<Coffee> batchAddCoffee(@RequestParam("file") MultipartFile file) {
		List<Coffee> coffees = Collections.emptyList();
		if (file.isEmpty()) {
			return coffees;
		}
		try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
			String line;
			long lineCount = bufferedReader.lines().count();
			if (lineCount > Integer.MAX_VALUE) {
				return Collections.emptyList();
			}
			coffees = Lists.newArrayListWithCapacity((int) lineCount);
			while ((line = bufferedReader.readLine()) != null) {
				String[] array = StringUtils.split(line, ",");
				if (ArrayUtils.isEmpty(array) || array.length != 2) {
					continue;
				}
				String name = array[0];
				Money price = Money.of(CurrencyUnit.of(Locale.getDefault()), NumberUtils.createBigDecimal(array[1]));
				coffees.add(this.coffeeService.saveCoffee(name, price));
			}
		} catch (IOException e) {
			log.error(e.getMessage(), e);
		}
		return coffees;
	}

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
