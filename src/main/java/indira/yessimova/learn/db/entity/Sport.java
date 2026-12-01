package indira.yessimova.learn.db.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("sports")
public record Sport(@Id Long id, String name) {

    public Sport(String name) {
        this(null, name);
    }
}
