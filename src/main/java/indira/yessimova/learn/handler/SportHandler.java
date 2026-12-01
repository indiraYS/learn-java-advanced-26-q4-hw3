package indira.yessimova.learn.handler;

import indira.yessimova.learn.exception.SportAlreadyExistsException;
import indira.yessimova.learn.model.SportDto;
import indira.yessimova.learn.service.SportService;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.Map;

@Component
public class SportHandler {

    private final SportService sportService;

    public SportHandler(SportService sportService) {
        this.sportService = sportService;
    }

    /**
     * POST /api/v1/sport/{sportname}
     * Creates a new sport with the given title.
     * Returns 201 Created on success, 400 Bad Request for a blank title,
     * and 409 Conflict if a sport with the same title already exists.
     */
    public Mono<ServerResponse> createSport(ServerRequest request) {
        String sportName = request.pathVariable("sportname");

        if (!StringUtils.hasText(sportName)) {
            return ServerResponse.badRequest()
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(Map.of("error", "Sport title must not be blank"));
        }

        return sportService.createSport(sportName)
                .flatMap(created -> ServerResponse
                        .created(URI.create("/api/v1/sport/" + created.name()))
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(created))
                .onErrorResume(SportAlreadyExistsException.class, ex -> ServerResponse
                        .status(409)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(Map.of("error", ex.getMessage())));
    }

    /**
     * GET /api/v1/sport?q=...
     * Searches sports by (partial, case-insensitive) title. Returns all
     * sports when the "q" parameter is omitted or blank.
     */
    public Mono<ServerResponse> searchSports(ServerRequest request) {
        String query = request.queryParam("q").orElse(null);

        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(sportService.searchSports(query), SportDto.class);
    }
}
