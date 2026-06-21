package io.github.shaw.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.List;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Entity
@Table(name = "t_coffee_order")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
public class CoffeeOrder extends BaseEntity implements Serializable {
	private String customer;
	// @JoinTable(name = "T_ORDER_COFFEE")
	// @OrderBy("id")
	@ManyToMany
	@JoinTable(name = "t_order_coffee")
	private List<Coffee> items;
	@Enumerated(EnumType.ORDINAL)
	@Column(nullable = false)
	private OrderState state;
}
