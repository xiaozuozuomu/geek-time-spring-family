package io.github.shaw.support;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.joda.money.CurrencyUnit;
import org.joda.money.Money;
import org.springframework.boot.autoconfigure.web.servlet.WebMvcAutoConfiguration;
import org.springframework.format.Formatter;
import org.springframework.lang.NonNull;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Locale;

/**
 * {@link Formatter} of {@link Money}.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @see Formatter
 * @see WebMvcAutoConfiguration.WebMvcAutoConfigurationAdapter#addFormatters(org.springframework.format.FormatterRegistry)
 * @since 1.0
 */
public class MoneyFormatter implements Formatter<Money> {
	@Override
	@NonNull
	public Money parse(@NonNull String text, @NonNull Locale locale) throws ParseException {
		if (NumberUtils.isParsable(text)) {
			return Money.of(CurrencyUnit.of(Locale.getDefault()), NumberUtils.createBigDecimal(text));
		} else if (StringUtils.isNotBlank(text)) {
			String[] array = StringUtils.split(text, ",");
			if (ArrayUtils.isEmpty(array) || array.length != 2 || !NumberUtils.isParsable(array[1])) {
				throw new ParseException(text, 0);
			}
			String currencyCode = array[0];
			BigDecimal price = NumberUtils.createBigDecimal(array[1]);
			return Money.of(CurrencyUnit.of(currencyCode), price);
		}
		throw new ParseException(text, 0);
	}

	@Override
	@NonNull
	public String print(@NonNull Money money, @NonNull Locale locale) {
		return money.getCurrencyUnit().getCode() + " " + money.getAmount();
	}
}
