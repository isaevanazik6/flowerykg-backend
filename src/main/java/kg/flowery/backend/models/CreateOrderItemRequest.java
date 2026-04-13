package kg.flowery.backend.models;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Order item payload")
public record CreateOrderItemRequest(

        @Schema(description = "Bouquet identifier", example = "101")
        @NotNull
        Long bouquetId,

        @Schema(description = "Quantity of bouquets", example = "2")
        @NotNull
        @Min(1)
        Integer quantity

) {
}
