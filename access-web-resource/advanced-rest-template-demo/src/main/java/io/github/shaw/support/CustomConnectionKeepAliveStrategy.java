package io.github.shaw.support;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.http.HttpResponse;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.protocol.HTTP;
import org.apache.http.protocol.HttpContext;

import java.time.Duration;
import java.util.Arrays;

/**
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since
 */
public class CustomConnectionKeepAliveStrategy implements ConnectionKeepAliveStrategy {
	private final long DEFAULT_SECONDS = Duration.ofSeconds(30).toSeconds();
	@Override
	public long getKeepAliveDuration(HttpResponse response, HttpContext httpContext) {
		return Arrays.stream(response.getHeaders(HTTP.CONN_KEEP_ALIVE))
				.filter(h -> StringUtils.equalsIgnoreCase(h.getName(), "timeout")
						&& StringUtils.isNumeric(h.getValue()))
				.findFirst()
				.map(h -> NumberUtils.toLong(h.getValue(), DEFAULT_SECONDS))
				.orElse(DEFAULT_SECONDS) * 1000;
	}
}
