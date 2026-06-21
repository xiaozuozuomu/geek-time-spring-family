package io.github.shaw.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Component
@Aspect
@Slf4j
public class PerformanceAspect {
	@Around("repositoryOps()")
	public Object logPerformance(ProceedingJoinPoint pjp) throws Throwable {
		long startTime = System.currentTimeMillis();
		String name = "-";
		String result = "Y";
		try {
			name = pjp.getSignature().toShortString();
			return pjp.proceed();
		} catch (Throwable t) {
			result = "N";
			throw t;
		} finally {
			long endTime = System.currentTimeMillis();
			log.info("{};{};{}ms", name, result, endTime - startTime);
		}
	}

	@Pointcut("execution(* io.github.shaw.repository..*(..))")
	private void repositoryOps() {
	}
}
