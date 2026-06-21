package io.github.shaw.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.Type;
import org.joda.money.Money;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Entity
@Table(name = "T_COFFEE")
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Coffee extends BaseEntity implements Serializable {
	@Column(nullable = false)
	private String name;
	@Type(type = "org.jadira.usertype.moneyandcurrency.joda.PersistentMoneyAmount",
			parameters = {@org.hibernate.annotations.Parameter(name = "currencyCode", value = "CNY")})
	private Money price;
}
