package indira.yessimova.learn.db.repo;

import indira.yessimova.learn.db.entity.Sport;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface SportRepository extends R2dbcRepository<Sport, Long> {

    Mono<Sport> findByNameIgnoreCase(String name);

    Flux<Sport> findByNameContainingIgnoreCase(String namePart);
}
