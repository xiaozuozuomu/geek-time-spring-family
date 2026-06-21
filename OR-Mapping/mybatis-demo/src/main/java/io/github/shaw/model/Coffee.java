package io.github.shaw.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.joda.money.Money;

import java.io.Serializable;
import java.util.Date;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class Coffee implements Serializable {
	private Long id;
	private String name;
	private Money price;
	private Date updateTime;
	private Date createTime;
}
