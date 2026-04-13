package kg.flowery.backend.models;

import io.swagger.v3.oas.annotations.media.Schema;
import kg.flowery.backend.enums.OrderStatusEnum;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Customer order response")
public record OrderResponse(

        @Schema(description = "Order identifier", example = "1")
        Long id,

        @Schema(description = "Customer full name", example = "Jibek")
        String customerName,

        @Schema(description = "Customer phone number", example = "+996700123456")
        String customerPhone,

        @Schema(description = "Customer phone number", example = "+996700123456")
        String mainPhone,

        @Schema(description = "Requested delivery date and time", example = "2026-04-20T18:30:00")
        LocalDateTime deliveryDateTime,

        @Schema(description = "Delivery address", example = "Bishkek, Chuy Avenue 120, apartment 15")
        String deliveryAddress,

        @Schema(description = "Additional order comment", example = "Please call before delivery")
        String comment,

        @Schema(description = "Current order status", example = "NEW")
        OrderStatusEnum status,

        @Schema(description = "Total order amount", example = "8800.00")
        BigDecimal totalAmount,

        @Schema(description = "Order creation timestamp", example = "2026-04-14T18:40:00")
        LocalDateTime createdAt,

        @Schema(description = "Order items")
        List<OrderItemResponse> items

) {
}