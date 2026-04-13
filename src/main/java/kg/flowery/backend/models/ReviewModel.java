package kg.flowery.backend.models;

public record ReviewModel(
        Long id,
        String authorName,
        String text,
        String avatar,
        String source,
        String sourceLink
) {
}
