package indira.yessimova.learn.model;

import indira.yessimova.learn.db.entity.Sport;

public record SportDto(Long id, String name) {

    public static SportDto from(Sport sport) {
        return new SportDto(sport.id(), sport.name());
    }
}
