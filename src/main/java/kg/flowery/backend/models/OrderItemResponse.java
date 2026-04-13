package kg.flowery.backend.models;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Order item response")
public record OrderItemResponse(

        @Schema(description = "Order item identifier", example = "1")
        Long id,

        @Schema(description = "Bouquet identifier", example = "101")
        Long bouquetId,

        @Schema(description = "Bouquet name snapshot", example = "Peony Cloud")
        String bouquetName,

        @Schema(description = "Bouquet price snapshot", example = "3200.00")
        BigDecimal price,

        @Schema(description = "Ordered quantity", example = "2")
        Integer quantity

) {
}