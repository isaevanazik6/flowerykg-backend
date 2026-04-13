package kg.flowery.backend.enums;


import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        enumAsRef = true,
        description = "Bouquet size. Allowed values: SMALL, MEDIUM, LARGE"
)
public enum BouquetSize {
    SMALL,
    MEDIUM,
    LARGE
}
