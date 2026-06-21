package io.github.shaw;

import io.github.shaw.configuration.AspectConfiguration;
import io.github.shaw.context.TestBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Demo Of Application Context Hierarchy.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@ComponentScan("io.github.shaw")
@Configuration
@EnableAutoConfiguration
@Slf4j
@EnableAspectJAutoProxy
public class ContextHierarchyDemoApplication implements ApplicationRunner {
	public static void main(String[] args) {
		SpringApplication.run(ContextHierarchyDemoApplication.class, args);
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		ApplicationContext fooContext = new AnnotationConfigApplicationContext(AspectConfiguration.class);
		ApplicationContext barContext = new ClassPathXmlApplicationContext(new String[]{"application-context.xml"}, fooContext);

		TestBean bean = fooContext.getBean("testBeanX", TestBean.class);
		bean.hello();

		log.info("==========");

		bean = barContext.getBean("testBeanX", TestBean.class);
		bean.hello();

		bean = barContext.getBean("testBeanY", TestBean.class);
		bean.hello();
	}
}
