package io.github.shaw.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;

/**
 * .
 *
 * @author <a href="mailto:missyou5957@gmail.com">shaw</a>
 * @since 1.0
 */
@NoRepositoryBean
public interface BaseRepository<T, Long> extends JpaRepository<T, Long> {
	List<T> findTop3ByOrderByUpdateTimeDescIdAsc();
}
