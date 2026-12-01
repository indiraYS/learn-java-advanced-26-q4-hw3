package indira.yessimova.learn.model;

import java.util.List;

public record ProductsPageDto(
        List<ProductDto> products,
        Integer total,
        Integer skip,
        Integer limit
) {
}
