package kg.flowery.backend.models;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import kg.flowery.backend.enums.OrderStatusEnum;

@Schema(description = "Order status update request")
public record UpdateOrderStatusRequest(

        @Schema(
                description = "New order status. Allowed values: NEW, CONFIRMED, DELIVERED, CANCELLED",
                example = "CONFIRMED"
        )
        @NotNull
        OrderStatusEnum status

) {
}