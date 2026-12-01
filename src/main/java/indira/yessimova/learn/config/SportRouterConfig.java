package indira.yessimova.learn.config;

import indira.yessimova.learn.handler.SportHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class SportRouterConfig {

    @Bean
    public RouterFunction<ServerResponse> sportRoutes(SportHandler sportHandler) {
        return route(POST("/api/v1/sport/{sportname}"), sportHandler::createSport)
                .andRoute(GET("/api/v1/sport"), sportHandler::searchSports);
    }
}
