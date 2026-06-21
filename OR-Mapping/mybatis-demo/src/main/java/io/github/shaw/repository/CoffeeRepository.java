package io.github.shaw.repository;

import io.github.shaw.handler.MoneyTypeHandler;
import io.github.shaw.model.Coffee;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.type.JdbcType;
import org.joda.money.Money;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@Mapper
public interface CoffeeRepository {
	// #{coffee.name} 找不到
	@Insert("insert into t_coffee(name,price,create_time,update_time) " +
			"values(#{name},#{price},now(),now())")
	@Results({
			@Result(column = "price", jdbcType = JdbcType.BIGINT, javaType = Money.class, typeHandler = MoneyTypeHandler.class)
	})
	@Options(useGeneratedKeys = true, keyProperty = "id")
	long save(Coffee coffee);

	@Select("select * from t_coffee where id = #{id}")
	@Results(
			{
					@Result(id = true, column = "id", property = "id"),
					@Result(column = "create_time", property = "createTime"),
					@Result(column = "price", jdbcType = JdbcType.BIGINT, property = "price", javaType = Money.class, typeHandler = MoneyTypeHandler.class)
			}
			// map-underscore-to-camel-case = true 可以实现一样的效果
			// @Result(column = "update_time", property = "updateTime"),
	)
	Coffee findById(@Param("id") Long id);
}
