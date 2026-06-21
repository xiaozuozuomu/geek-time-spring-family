package io.github.shaw;

import com.alibaba.druid.filter.FilterChain;
import com.alibaba.druid.filter.FilterEventAdapter;
import com.alibaba.druid.proxy.jdbc.ConnectionProxy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StopWatch;

import java.util.Properties;

/**
 * <code>Durid</code> 数据库连接池连接日志过滤器.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Slf4j
public class ConnectionLogFilter extends FilterEventAdapter {
	private ThreadLocal<StopWatch> stopWatchThreadLocal = new ThreadLocal<>();
	@Override
	public void connection_connectBefore(FilterChain chain, Properties info) {
		StopWatch stopWatch = new StopWatch();
		stopWatch.start();
		this.stopWatchThreadLocal.set(stopWatch);
	}

	@Override
	public void connection_connectAfter(ConnectionProxy connection) {
		StopWatch stopWatch = this.stopWatchThreadLocal.get();
		long totalTimeMillis = stopWatch.getTotalTimeMillis();
		log.info("Finished Getting Database Connection in {}ms.", totalTimeMillis);
		this.stopWatchThreadLocal.remove();
	}
}
