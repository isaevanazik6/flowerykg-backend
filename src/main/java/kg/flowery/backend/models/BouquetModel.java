package kg.flowery.backend.models;

import java.math.BigDecimal;
import java.util.List;

public record BouquetModel(
        Long id,
        String name,
        String shortDescription,
        String description,
        BigDecimal price,
        BigDecimal oldPrice,
        Long categoryId,
        List<String> tags,
        List<String> colorPalette,
        String size,
        boolean isPopular,
        String image,
        List<String> gallery
) {
}
