package indira.yessimova.learn.db.repo;

import indira.yessimova.learn.db.entity.Product;
import org.springframework.data.r2dbc.repository.R2dbcRepository;

public interface ProductRepository extends R2dbcRepository<Product, Long> {
}
