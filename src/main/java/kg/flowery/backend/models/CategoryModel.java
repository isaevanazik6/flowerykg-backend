package kg.flowery.backend.models;

public record CategoryModel(
        Long id,
        String name,
        String description,
        Integer sortOrder,
        boolean isVisibleOnHome
) {
}
