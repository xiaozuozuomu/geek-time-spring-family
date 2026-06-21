package io.github.shaw.controller.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.joda.money.Money;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * Coffee DTO Object.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Getter
@Setter
@ToString
public class NewCoffeeRequest {
	@NotEmpty
	private String name;

	@NotNull
	private Money price;
}
