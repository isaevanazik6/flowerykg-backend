package kg.flowery.backend.models;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Bouquet visibility update request")
public record UpdateBouquetVisibilityRequest(

        @Schema(description = "Whether bouquet is hidden from the public catalog", example = "true")
        @NotNull
        Boolean hidden
) {
}