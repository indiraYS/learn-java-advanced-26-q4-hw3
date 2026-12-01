package indira.yessimova.learn.service;

import indira.yessimova.learn.db.entity.Sport;
import indira.yessimova.learn.db.repo.SportRepository;
import indira.yessimova.learn.exception.SportAlreadyExistsException;
import indira.yessimova.learn.model.SportDto;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class SportService {

    private final SportRepository sportRepository;

    public SportService(SportRepository sportRepository) {
        this.sportRepository = sportRepository;
    }

    /**
     * Creates a new sport with the given title.
     * <p>
     * Checks for an existing sport first for a fast, friendly error, and also
     * relies on the unique constraint on the {@code title} column as a safety
     * net against concurrent inserts of the same title (race condition).
     */
    public Mono<SportDto> createSport(String sportName) {
        return sportRepository.findByNameIgnoreCase(sportName)
                .flatMap(existing -> Mono.<Sport>error(new SportAlreadyExistsException(sportName)))
                .switchIfEmpty(Mono.defer(() -> sportRepository.save(new Sport(sportName))))
                .onErrorMap(DataIntegrityViolationException.class,
                        ex -> new SportAlreadyExistsException(sportName))
                .map(SportDto::from);
    }

    /**
     * Searches sports by (partial, case-insensitive) title. When the query is
     * blank or not provided, returns all sports.
     */
    public Flux<SportDto> searchSports(String query) {
        Flux<Sport> sports = StringUtils.hasText(query)
                ? sportRepository.findByNameContainingIgnoreCase(query)
                : sportRepository.findAll();
        return sports.map(SportDto::from);
    }
}
