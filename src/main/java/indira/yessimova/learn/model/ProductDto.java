package indira.yessimova.learn.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ProductDto(
        Long id,
        String title,
        String description,
        String category,
        Double price,
        Double discountPercentage,
        Double rating,
        Integer stock,
        List<String> tags,
        String brand,
        String sku,
        Double weight,
        DimensionsDto dimensions,
        String warrantyInformation,
        String shippingInformation,
        String availabilityStatus
) {
}
