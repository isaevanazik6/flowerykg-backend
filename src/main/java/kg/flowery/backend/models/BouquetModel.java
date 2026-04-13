package kg.flowery.backend.models;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "Bouquet response model")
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
        List<String> gallery,
        boolean hidden
) {
}