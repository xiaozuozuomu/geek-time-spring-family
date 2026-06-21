package io.github.shaw.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.NamedThreadLocal;
import org.springframework.lang.NonNull;
import org.springframework.util.StopWatch;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Slf4j
public class HandlerPerformanceInterceptor implements HandlerInterceptor {
	private final NamedThreadLocal<StopWatch> stopWatchThreadLocal = new NamedThreadLocal<>("handler-performance-interceptor");

	@Override
	public boolean preHandle(@NonNull HttpServletRequest request,@NonNull HttpServletResponse response,@NonNull Object handler) {
		StopWatch stopwatch = new StopWatch();
		stopwatch.start();
		this.stopWatchThreadLocal.set(stopwatch);
		return true;
	}

	@Override
	public void postHandle(@NonNull HttpServletRequest request,@NonNull HttpServletResponse response,@NonNull Object handler, ModelAndView modelAndView) {
		this.stopWatchThreadLocal.get().stop();
		this.stopWatchThreadLocal.get().start();
	}

	@Override
	public void afterCompletion(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler, Exception ex) {
		final StopWatch stopwatch = this.stopWatchThreadLocal.get();
		stopwatch.stop();
		String method = handler.getClass().getSimpleName();
		if (handler instanceof HandlerMethod) {
			String beanName = ((HandlerMethod) handler).getBeanType().getName();
			String methodName = ((HandlerMethod) handler).getMethod().getName();
			method = beanName + "." + methodName;
		}
		log.info("{};{};{};{};{}ms;{}ms;{}ms", request.getRequestURI(), method,
				response.getStatus(), ex == null ? "-" : ex.getClass().getSimpleName(),
				stopwatch.getTotalTimeMillis(), stopwatch.getTotalTimeMillis() - stopwatch.getLastTaskTimeMillis(),
				stopwatch.getLastTaskTimeMillis());
		stopWatchThreadLocal.remove();
	}
}
