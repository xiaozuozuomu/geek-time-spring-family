package io.github.shaw.controller.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Getter
@Setter
@ToString
public class CoffeeOrderRequest {
	@NotEmpty
	private String customer;

	@NotEmpty
	private List<String> items;
}
