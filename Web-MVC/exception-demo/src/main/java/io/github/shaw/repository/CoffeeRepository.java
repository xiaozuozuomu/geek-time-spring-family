package io.github.shaw.repository;

import io.github.shaw.model.Coffee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
public interface CoffeeRepository extends JpaRepository<Coffee, Long> {
	List<Coffee> findByNameInOrderById(List<String> list);

	Coffee findByName(String name);
}
