package io.github.shaw.repository;

import io.github.shaw.model.CoffeeOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
public interface CoffeeOrderRepository extends JpaRepository<CoffeeOrder, Long> {
	List<CoffeeOrder> findByCustomerOrderById(String customer);

	List<CoffeeOrder> findByItems_Name(String name);
}
