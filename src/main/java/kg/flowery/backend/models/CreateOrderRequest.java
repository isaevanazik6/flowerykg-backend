package kg.flowery.backend.models;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Customer order creation request")
public record CreateOrderRequest(

        @Schema(description = "Customer full name", example = "Jibek")
        @NotBlank
        @Size(max = 100)
        String customerName,

        @Schema(description = "Customer phone number", example = "+996700123456")
        @NotBlank
        @Size(max = 30)
        String customerPhone,

        @Schema(description = "Main phone number to contact", example = "+996700123456")
        @NotBlank
        @Size(max = 30)
        String mainPhone,

        @Schema(description = "Requested delivery date and time", example = "2026-04-20T18:30:00")
        @NotNull
        LocalDateTime deliveryDateTime,

        @Schema(description = "Delivery address", example = "Bishkek, Chuy Avenue 120, apartment 15")
        @NotBlank
        @Size(max = 255)
        String deliveryAddress,

        @Schema(description = "Additional order comment", example = "Please call before delivery")
        @Size(max = 500)
        String comment,

        @ArraySchema(
                schema = @Schema(implementation = CreateOrderItemRequest.class),
                arraySchema = @Schema(description = "Ordered bouquet items")
        )
        @NotEmpty
        @Valid
        List<CreateOrderItemRequest> items

) {
}