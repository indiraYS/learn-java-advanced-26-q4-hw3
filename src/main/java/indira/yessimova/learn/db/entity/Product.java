package indira.yessimova.learn.db.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.PersistenceCreator;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Table;

/**
 *  id BIGINT PRIMARY KEY,
 *     title VARCHAR(255) NOT NULL,
 *     description VARCHAR(255) NOT NULL,
 *     category VARCHAR(255) NOT NULL,
 *     discountPercentage numeric(19,2) NOT NULL,
 *     rating  numeric(19,2) NOT NULL,
 *     brand VARCHAR(255) NOT NULL
 * @param id
 * @param title
 * @param description
 * @param category
 * @param discountPercentage
 * @param rating
 * @param brand
 * @param isNew
 */
@Table("product")
public record Product(@Id Long id,
                      String title,
                      String description,
                      String category,
                      Double discountPercentage,
                      Double rating,
                      String brand,
                      @Transient boolean isNew)
        implements Persistable<Long> {

    @PersistenceCreator
    public Product {
    }

    public Product(Long id, String title, String description, String category, Double discountPercentage, Double rating,
                   String brand) {
        this(id, title, description, category, discountPercentage, rating,
                brand, true);
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public boolean isNew() {
        return isNew;
    }
}
