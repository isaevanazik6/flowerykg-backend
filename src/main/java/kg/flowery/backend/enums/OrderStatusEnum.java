package kg.flowery.backend.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        enumAsRef = true,
        description = "Available order statuses: NEW, CONFIRMED, DELIVERED, CANCELLED"
)
public enum OrderStatusEnum {
    NEW,
    CONFIRMED,
    DELIVERED,
    CANCELLED
}
