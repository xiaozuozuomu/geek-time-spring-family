package io.github.shaw.exception.handler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.support.DefaultHandlerExceptionResolver;

import javax.validation.ValidationException;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 * @see DefaultHandlerExceptionResolver
 */
@RestControllerAdvice
public class GlobalControllerExceptionHandler {
	@ExceptionHandler(ValidationException.class)
	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	public String handleValidationException(ValidationException ex) {
		return ex.getMessage();
	}
}
