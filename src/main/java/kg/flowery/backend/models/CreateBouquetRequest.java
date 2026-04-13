package kg.flowery.backend.models;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import kg.flowery.backend.enums.BouquetSize;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "Bouquet creation request")
public record CreateBouquetRequest(

        @Schema(description = "Bouquet name", example = "Sunny Tulips")
        @NotBlank
        @Size(max = 150)
        String name,

        @Schema(description = "Short bouquet description", example = "Bright spring bouquet with yellow tulips")
        @NotBlank
        @Size(max = 255)
        String shortDescription,

        @Schema(description = "Full bouquet description", example = "Fresh yellow tulips wrapped in kraft paper. Suitable for birthdays and cheerful everyday gifts.")
        @NotBlank
        @Size(max = 2000)
        String description,

        @Schema(description = "Current bouquet price", example = "2400.00")
        @NotNull
        @DecimalMin("0.0")
        BigDecimal price,

        @Schema(description = "Previous bouquet price", example = "2700.00")
        @DecimalMin("0.0")
        BigDecimal oldPrice,

        @Schema(description = "Category identifier", example = "2")
        @NotNull
        Long categoryId,

        @ArraySchema(
                arraySchema = @Schema(description = "Bouquet tags"),
                schema = @Schema(example = "spring")
        )
        @NotNull
        List<@NotBlank @Size(max = 100) String> tags,

        @ArraySchema(
                arraySchema = @Schema(description = "Bouquet color palette"),
                schema = @Schema(example = "#F4D03F")
        )
        @NotNull
        List<@NotBlank @Size(max = 100) String> colorPalette,

        @Schema(
                description = "Bouquet size. Allowed values: SMALL, MEDIUM, LARGE",
                example = "MEDIUM"
        )
        @NotNull
        BouquetSize size,

        @Schema(description = "Whether bouquet is marked as popular", example = "true")
        boolean isPopular,

        @Schema(description = "Main bouquet image URL", example = "/images/bouquets/201.jpg")
        @NotBlank
        @Size(max = 500)
        String image,

        @ArraySchema(
                arraySchema = @Schema(description = "Bouquet gallery image URLs"),
                schema = @Schema(example = "/images/bouquets/201-2.jpg")
        )
        @NotNull
        List<@NotBlank @Size(max = 500) String> gallery
) {
}