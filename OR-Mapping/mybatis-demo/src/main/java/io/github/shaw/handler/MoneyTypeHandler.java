package io.github.shaw.handler;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.TypeHandler;
import org.joda.money.CurrencyUnit;
import org.joda.money.Money;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale;

/**
 * Convert from a {@link Long} to a {@link Money} by calling {@link Money#of(CurrencyUnit, double)}.
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
public class MoneyTypeHandler extends BaseTypeHandler<Money> {
	@Override
	public void setNonNullParameter(PreparedStatement ps, int i, Money parameter, JdbcType jdbcType) throws SQLException {
		ps.setLong(i, parameter.getAmountMinorLong());
	}

	@Override
	public Money getNullableResult(ResultSet rs, String columnName) throws SQLException {
		return this.convert(rs.getLong(columnName));
	}

	@Override
	public Money getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
		return this.convert(rs.getLong(columnIndex));
	}

	@Override
	public Money getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
		return this.convert(cs.getLong(columnIndex));
	}

	private Money convert(Long value) {
		return Money.ofMinor(CurrencyUnit.of(Locale.CHINA), value);
	}
}
